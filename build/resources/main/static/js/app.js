const API = '/api/v1';
let currentSection = 'universidades';
let editingId = null;

// ── NAVIGATION ──────────────────────────────────────────
function loadSection(section) {
  currentSection = section;
  document.querySelectorAll('.nav-item').forEach(n => n.classList.remove('active'));
  document.getElementById('nav-' + section)?.classList.add('active');
  renderSection();
}

async function renderSection() {
  const main = document.getElementById('main-content');
  main.innerHTML = '<div class="loading"><div class="spinner"></div>Cargando...</div>';
  try {
    const data = await apiFetch(`${API}/${currentSection}`);
    const config = sections[currentSection];
    main.innerHTML = `
      <div class="page-header">
        <div>
          <div class="page-title">${config.title}</div>
          <div class="page-subtitle">${data.length} registro(s) encontrado(s)</div>
        </div>
        <button class="btn btn-primary" onclick="openCreate()">+ Nuevo</button>
      </div>
      <div class="table-wrap">
        <table>
          <thead><tr>${config.columns.map(c => `<th>${c.label}</th>`).join('')}<th>Acciones</th></tr></thead>
          <tbody id="table-body"></tbody>
        </table>
      </div>`;
    renderRows(data);
  } catch (e) {
    main.innerHTML = `<div class="loading" style="color:var(--danger)">❌ Error al cargar datos.<br><small>${e.message}</small></div>`;
  }
}

function renderRows(data) {
  const config = sections[currentSection];
  const tbody = document.getElementById('table-body');
  if (!data.length) {
    tbody.innerHTML = `<tr class="empty-row"><td colspan="${config.columns.length + 1}">No hay registros aún.</td></tr>`;
    return;
  }
  tbody.innerHTML = data.map(row => `
    <tr>
      ${config.columns.map(c => `<td>${c.render ? c.render(row[c.key], row) : (row[c.key] ?? '—')}</td>`).join('')}
      <td>
        <button class="btn btn-ghost btn-sm" onclick="openEdit(${row.id})">✏️ Editar</button>
        <button class="btn btn-danger btn-sm" onclick="confirmDelete(${row.id})" style="margin-left:6px">🗑️ Eliminar</button>
      </td>
    </tr>`).join('');
}

// ── API ─────────────────────────────────────────────────
async function apiFetch(url, options = {}) {
  const res = await fetch(url, {
    headers: { 'Content-Type': 'application/json' },
    ...options
  });
  if (!res.ok) {
    const err = await res.json().catch(() => ({ error: res.statusText }));
    throw new Error(JSON.stringify(err));
  }
  return options.method === 'DELETE' ? null : res.json();
}

// ── MODAL ────────────────────────────────────────────────
function openCreate() {
  editingId = null;
  document.getElementById('modal-title').textContent = `Nuevo: ${sections[currentSection].title}`;
  document.getElementById('modal-body').innerHTML = sections[currentSection].form();
  document.getElementById('modal-overlay').classList.add('open');
  // Ejecutar scripts embebidos en el form (para cargar selects dinámicos)
  document.getElementById('modal-body').querySelectorAll('script').forEach(s => {
    const script = document.createElement('script');
    script.textContent = s.textContent;
    document.body.appendChild(script).remove();
  });
}

async function openEdit(id) {
  editingId = id;
  try {
    const data = await apiFetch(`${API}/${currentSection}/${id}`);
    document.getElementById('modal-title').textContent = `Editar: ${sections[currentSection].title}`;
    document.getElementById('modal-body').innerHTML = sections[currentSection].form(data);
    document.getElementById('modal-overlay').classList.add('open');
    // Ejecutar scripts embebidos en el form (para cargar selects dinámicos con selección actual)
    document.getElementById('modal-body').querySelectorAll('script').forEach(s => {
      const script = document.createElement('script');
      script.textContent = s.textContent;
      document.body.appendChild(script).remove();
    });
  } catch (e) { toast('Error al cargar el registro', 'error'); }
}

function closeModal() {
  document.getElementById('modal-overlay').classList.remove('open');
  editingId = null;
}

async function submitForm() {
  if (!validateForm()) return;
  const payload = sections[currentSection].getPayload();
  const url = editingId ? `${API}/${currentSection}/${editingId}` : `${API}/${currentSection}`;
  const method = editingId ? 'PUT' : 'POST';
  try {
    await apiFetch(url, { method, body: JSON.stringify(payload) });
    toast(editingId ? 'Registro actualizado ✓' : 'Registro creado ✓', 'success');
    closeModal();
    renderSection();
  } catch (e) {
    try {
      const err = JSON.parse(e.message);
      if (typeof err === 'object' && !Array.isArray(err)) {
        Object.entries(err).forEach(([field, msg]) => showFieldError(field, msg));
      } else {
        toast('Error al guardar', 'error');
      }
    } catch {
      toast('Error al guardar', 'error');
    }
  }
}

async function confirmDelete(id) {
  if (!confirm('¿Estás segura de que querés eliminar este registro?')) return;
  try {
    await apiFetch(`${API}/${currentSection}/${id}`, { method: 'DELETE' });
    toast('Registro eliminado', 'success');
    renderSection();
  } catch (e) { toast('Error al eliminar', 'error'); }
}

// ── VALIDATION ───────────────────────────────────────────
function validateForm() {
  let valid = true;

  // Limpiar errores previos
  document.querySelectorAll('.form-control').forEach(el => el.classList.remove('error'));
  document.querySelectorAll('.form-error').forEach(el => el.classList.remove('show'));

  // Campos obligatorios
  document.querySelectorAll('[data-required]').forEach(el => {
    if (!el.value.trim()) {
      showFieldError(el.name || el.id, 'Este campo es obligatorio');
      valid = false;
    }
  });

  // Patrón (regex)
  document.querySelectorAll('[data-pattern]').forEach(el => {
    if (el.value.trim() && !new RegExp(el.dataset.pattern).test(el.value)) {
      showFieldError(el.name || el.id, el.dataset.patternMsg || 'Formato inválido');
      valid = false;
    }
  });

  // Mínimo
  document.querySelectorAll('[data-min]').forEach(el => {
    if (el.value !== '' && Number(el.value) < Number(el.dataset.min)) {
      showFieldError(el.name || el.id, `El valor mínimo es ${el.dataset.min}`);
      valid = false;
    }
  });

  // Máximo
  document.querySelectorAll('[data-max]').forEach(el => {
    if (el.value !== '' && Number(el.value) > Number(el.dataset.max)) {
      showFieldError(el.name || el.id, `El valor máximo es ${el.dataset.max}`);
      valid = false;
    }
  });

  return valid;
}

function showFieldError(fieldName, msg) {
  const el = document.querySelector(`[name="${fieldName}"], #${fieldName}`);
  if (el) el.classList.add('error');
  const errEl = document.getElementById('err-' + fieldName);
  if (errEl) { errEl.textContent = msg; errEl.classList.add('show'); }
}

function clearFieldError(fieldName) {
  const el = document.querySelector(`[name="${fieldName}"], #${fieldName}`);
  if (el) el.classList.remove('error');
  const errEl = document.getElementById('err-' + fieldName);
  if (errEl) errEl.classList.remove('show');
}

// ── TOAST ─────────────────────────────────────────────────
function toast(msg, type = 'success') {
  const tc = document.getElementById('toast-container');
  const t = document.createElement('div');
  t.className = `toast ${type}`;
  t.innerHTML = (type === 'success' ? '✓ ' : '✕ ') + msg;
  tc.appendChild(t);
  setTimeout(() => t.remove(), 3500);
}

// ── HELPERS ──────────────────────────────────────────────
const field = (name, label, required, extra = '', val = '') =>
  `<div class="form-group">
    <label class="form-label">${label}${required ? '<span class="required">*</span>' : ''}</label>
    <input class="form-control" name="${name}" id="${name}"
      ${required ? 'data-required' : ''} ${extra}
      value="${escHtml(String(val))}"
      placeholder="${label}">
    <div class="form-error" id="err-${name}"></div>
  </div>`;

const textarea = (name, label, required, val = '') =>
  `<div class="form-group">
    <label class="form-label">${label}${required ? '<span class="required">*</span>' : ''}</label>
    <textarea class="form-control" name="${name}" id="${name}"
      ${required ? 'data-required' : ''}
      placeholder="${label}">${escHtml(String(val))}</textarea>
    <div class="form-error" id="err-${name}"></div>
  </div>`;

const number = (name, label, required, min = 0, max = null, val = '') =>
  `<div class="form-group">
    <label class="form-label">${label}${required ? '<span class="required">*</span>' : ''}</label>
    <input type="number" class="form-control" name="${name}" id="${name}"
      ${required ? 'data-required' : ''}
      data-min="${min}" ${max != null ? `data-max="${max}"` : ''}
      value="${val !== '' && val != null ? val : ''}"
      placeholder="${label}">
    <div class="form-error" id="err-${name}"></div>
  </div>`;

// Escapa caracteres HTML para evitar XSS en los values del form
function escHtml(str) {
  if (!str || str === 'undefined' || str === 'null') return '';
  return str.replace(/&/g, '&amp;').replace(/"/g, '&quot;').replace(/'/g, '&#39;').replace(/</g, '&lt;').replace(/>/g, '&gt;');
}

const v = (data, key) => (data && data[key] != null) ? data[key] : '';

// ── SECTION CONFIGS ──────────────────────────────────────
const sections = {

  universidades: {
    title: 'Universidades',
    columns: [
      { key: 'id', label: 'ID' },
      { key: 'cunaDelConocimiento', label: 'Nombre' },
      { key: 'diferentesCarreras', label: 'Carreras', render: v => v ? v.substring(0, 50) + (v.length > 50 ? '...' : '') : '—' },
      {
        key: 'esPublica', label: 'Tipo', render: (_, r) =>
          r.esPublica ? '<span class="badge badge-green">Pública</span>' :
            r.esPrivada ? '<span class="badge badge-blue">Privada</span>' : '—'
      }
    ],
    form: (d) => `
      ${field('cunaDelConocimiento', 'Nombre de la Universidad', true, '', v(d, 'cunaDelConocimiento'))}
      ${textarea('diferentesCarreras', 'Carreras que ofrece', false, v(d, 'diferentesCarreras'))}
      <div class="form-group">
        <label class="form-label">Tipo de gestión</label>
        <div class="checkbox-group">
          <label class="checkbox-label">
            <input type="checkbox" id="esPublica" ${v(d, 'esPublica') === true ? 'checked' : ''}> Pública
          </label>
          <label class="checkbox-label">
            <input type="checkbox" id="esPrivada" ${v(d, 'esPrivada') === true ? 'checked' : ''}> Privada
          </label>
        </div>
      </div>`,
    getPayload: () => ({
      cunaDelConocimiento: document.getElementById('cunaDelConocimiento').value.trim(),
      diferentesCarreras: document.getElementById('diferentesCarreras').value.trim() || null,
      esPublica: document.getElementById('esPublica').checked,
      esPrivada: document.getElementById('esPrivada').checked
    })
  },

  estudiantes: {
    title: 'Estudiantes',
    columns: [
      { key: 'id', label: 'ID' },
      { key: 'nombre', label: 'Nombre' },
      { key: 'apellido', label: 'Apellido' },
      { key: 'dni', label: 'DNI' },
      { key: 'universidad', label: 'Universidad', render: (u) => u ? `<span class="badge badge-blue">${escHtml(u.cunaDelConocimiento)}</span>` : '—' }
    ],
    form: (d) => `
      <div class="form-row">
        ${field('nombre', 'Nombre', true, '', v(d, 'nombre'))}
        ${field('apellido', 'Apellido', true, '', v(d, 'apellido'))}
      </div>
      <div class="form-row">
        <div class="form-group">
          <label class="form-label">DNI<span class="required">*</span></label>
          <input class="form-control" name="dni" id="dni"
            data-required data-pattern="^\\d+$" data-pattern-msg="El DNI solo puede contener números"
            placeholder="Ej: 40123456" value="${escHtml(String(v(d, 'dni')))}">
          <div class="form-error" id="err-dni"></div>
        </div>
        ${number('aspiranteAGrado', 'Aspirante a Grado (1-3)', false, 1, 3, v(d, 'aspiranteAGrado'))}
      </div>
      <div class="form-group">
        <label class="form-label">Universidad<span class="required">*</span></label>
        <select class="form-control" id="universidadId" name="universidadId" data-required>
          <option value="">Seleccionar...</option>
        </select>
        <div class="form-error" id="err-universidadId"></div>
      </div>
      <script>
        (function() {
          const currentUnivId = ${d && d.universidad ? d.universidad.id : 'null'};
          fetch('/api/v1/universidades').then(r => r.json()).then(us => {
            const sel = document.getElementById('universidadId');
            us.forEach(u => {
              const opt = new Option(u.cunaDelConocimiento, u.id);
              if (currentUnivId == u.id) opt.selected = true;
              sel.add(opt);
            });
          });
        })();
      <\/script>`,
    getPayload: () => ({
      nombre: document.getElementById('nombre').value.trim(),
      apellido: document.getElementById('apellido').value.trim(),
      dni: document.getElementById('dni').value.trim(),
      aspiranteAGrado: document.getElementById('aspiranteAGrado').value || null,
      universidad: { id: parseInt(document.getElementById('universidadId').value) }
    })
  },

  docentes: {
    title: 'Personal Docente',
    columns: [
      { key: 'id', label: 'ID' },
      { key: 'conocimiento', label: 'Conocimiento', render: v => v ? v.substring(0, 60) + (v.length > 60 ? '...' : '') : '—' },
      { key: 'experiencia', label: 'Experiencia', render: v => v ? v.substring(0, 50) + (v.length > 50 ? '...' : '') : '—' },
      { key: 'trayectoria', label: 'Trayectoria (años)', render: v => v != null ? `<span class="badge badge-blue">${v} años</span>` : '—' }
    ],
    form: (d) => `
      ${textarea('conocimiento', 'Conocimiento', true, v(d, 'conocimiento'))}
      ${textarea('experiencia', 'Experiencia', false, v(d, 'experiencia'))}
      ${number('trayectoria', 'Años de trayectoria', false, 0, 60, v(d, 'trayectoria'))}`,
    getPayload: () => ({
      conocimiento: document.getElementById('conocimiento').value.trim(),
      experiencia: document.getElementById('experiencia').value.trim() || null,
      trayectoria: document.getElementById('trayectoria').value || null
    })
  },

  proyectos: {
    title: 'Proyectos de Grado',
    columns: [
      { key: 'id', label: 'ID' },
      { key: 'titulo', label: 'Título' },
      { key: 'alcance', label: 'Alcance' },
      { key: 'costo', label: 'Costo', render: v => v != null ? `$${Number(v).toLocaleString()}` : '—' },
      { key: 'viabilidad', label: 'Viabilidad', render: v => v != null ? `<span class="badge badge-green">${v}/10</span>` : '—' }
    ],
    form: (d) => `
      ${field('titulo', 'Título del Proyecto', true, '', v(d, 'titulo'))}
      ${field('alcance', 'Alcance', false, '', v(d, 'alcance'))}
      <div class="form-row">
        ${number('costo', 'Costo estimado ($)', false, 0, null, v(d, 'costo'))}
        ${number('tiempoDeRealizacion', 'Duración (meses)', false, 1, null, v(d, 'tiempoDeRealizacion'))}
      </div>
      ${number('viabilidad', 'Viabilidad (0-10)', false, 0, 10, v(d, 'viabilidad'))}
      ${textarea('objetivo', 'Objetivo', false, v(d, 'objetivo'))}
      ${textarea('planDelProyecto', 'Plan del Proyecto', false, v(d, 'planDelProyecto'))}`,
    getPayload: () => ({
      titulo: document.getElementById('titulo').value.trim(),
      alcance: document.getElementById('alcance').value.trim() || null,
      costo: document.getElementById('costo').value || null,
      tiempoDeRealizacion: document.getElementById('tiempoDeRealizacion').value || null,
      viabilidad: document.getElementById('viabilidad').value || null,
      objetivo: document.getElementById('objetivo').value.trim() || null,
      planDelProyecto: document.getElementById('planDelProyecto').value.trim() || null
    })
  },

  soluciones: {
    title: 'Soluciones',
    columns: [
      { key: 'id', label: 'ID' },
      { key: 'alternativas', label: 'Alternativas', render: v => v ? v.substring(0, 100) + (v.length > 100 ? '...' : '') : '—' }
    ],
    form: (d) => `${textarea('alternativas', 'Descripción de alternativas', true, v(d, 'alternativas'))}`,
    getPayload: () => ({
      alternativas: document.getElementById('alternativas').value.trim()
    })
  },

  resultados: {
    title: 'Resultados',
    columns: [
      { key: 'id', label: 'ID' },
      { key: 'implementacionFinalizada', label: 'Implementación', render: v => v ? v.substring(0, 60) + (v.length > 60 ? '...' : '') : '—' },
      { key: 'efectosPositivosYNegativos', label: 'Efectos', render: v => v != null ? `<span class="badge badge-blue">${v}/10</span>` : '—' },
      { key: 'medidasDeSatisfaccion', label: 'Satisfacción', render: v => v != null ? `<span class="badge badge-green">${v}/10</span>` : '—' }
    ],
    form: (d) => `
      ${textarea('implementacionFinalizada', 'Descripción de implementación', false, v(d, 'implementacionFinalizada'))}
      <div class="form-row">
        ${number('efectosPositivosYNegativos', 'Efectos (0-10)', false, 0, 10, v(d, 'efectosPositivosYNegativos'))}
        ${number('medidasDeSatisfaccion', 'Satisfacción (0-10)', false, 0, 10, v(d, 'medidasDeSatisfaccion'))}
      </div>`,
    getPayload: () => ({
      implementacionFinalizada: document.getElementById('implementacionFinalizada').value.trim() || null,
      efectosPositivosYNegativos: document.getElementById('efectosPositivosYNegativos').value || null,
      medidasDeSatisfaccion: document.getElementById('medidasDeSatisfaccion').value || null
    })
  },

  ejecuciones: {
    title: 'Ejecuciones de Proyecto',
    columns: [
      { key: 'id', label: 'ID' },
      { key: 'proyectoDeGradoTerminado', label: 'Estado' },
      { key: 'recursosDisponibles', label: 'Recursos' },
      { key: 'proyecto', label: 'Proyecto', render: p => p ? `<span class="badge badge-blue">${escHtml(p.titulo)}</span>` : '—' }
    ],
    form: (d) => `
      ${field('proyectoDeGradoTerminado', 'Estado de finalización', false, '', v(d, 'proyectoDeGradoTerminado'))}
      ${number('recursosDisponibles', 'Recursos disponibles', false, 0, null, v(d, 'recursosDisponibles'))}
      <div class="form-group">
        <label class="form-label">Proyecto de Grado</label>
        <select class="form-control" id="proyectoId">
          <option value="">Sin asignar</option>
        </select>
      </div>
      <div class="form-group">
        <label class="form-label">Resultado</label>
        <select class="form-control" id="resultadoId">
          <option value="">Sin asignar</option>
        </select>
      </div>
      <script>
        (function() {
          const currentProyId = ${d && d.proyecto ? d.proyecto.id : 'null'};
          const currentResId  = ${d && d.resultado ? d.resultado.id : 'null'};
          fetch('/api/v1/proyectos').then(r => r.json()).then(ps => {
            const sel = document.getElementById('proyectoId');
            ps.forEach(p => {
              const opt = new Option(p.titulo, p.id);
              if (currentProyId == p.id) opt.selected = true;
              sel.add(opt);
            });
          });
          fetch('/api/v1/resultados').then(r => r.json()).then(rs => {
            const sel = document.getElementById('resultadoId');
            rs.forEach(r => {
              const opt = new Option('Resultado #' + r.id, r.id);
              if (currentResId == r.id) opt.selected = true;
              sel.add(opt);
            });
          });
        })();
      <\/script>`,
    getPayload: () => {
      const p = {
        proyectoDeGradoTerminado: document.getElementById('proyectoDeGradoTerminado').value.trim() || null,
        recursosDisponibles: document.getElementById('recursosDisponibles').value || null
      };
      const pid = document.getElementById('proyectoId').value;
      const rid = document.getElementById('resultadoId').value;
      if (pid) p.proyecto = { id: parseInt(pid) };
      if (rid) p.resultado = { id: parseInt(rid) };
      return p;
    }
  }
};

// ── CLOSE MODAL ON OVERLAY CLICK ──────────────────────────
document.getElementById('modal-overlay').addEventListener('click', e => {
  if (e.target === e.currentTarget) closeModal();
});

// ── INIT ─────────────────────────────────────────────────
loadSection('universidades');
