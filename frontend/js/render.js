function renderAtletas(atletas) {
  const grid = document.getElementById('atletas-grid');
  const count = document.getElementById('count');

  count.textContent = `${atletas.length} atleta${atletas.length !== 1 ? 's' : ''}`;

  if (atletas.length === 0) {
    grid.innerHTML = `
      <div class="empty">
        <span class="empty-icon">🥋</span>
        Nenhum atleta cadastrado ainda.
      </div>`;
    return;
  }

  grid.innerHTML = atletas.map(renderAtletaCard).join('');
}

function renderAtletaCard(atleta) {
  return `
    <div class="atleta-card" id="card-${atleta.id}">
      <div class="atleta-header">
        <div class="atleta-info">
          <div class="faixa-tag faixa-${atleta.faixa?.toLowerCase()}"></div>
          <div>
            <div class="atleta-nome">${atleta.nome}</div>
            <div class="atleta-meta">${atleta.faixa?.toUpperCase()} · ${atleta.peso}kg · ${atleta.idade} anos</div>
          </div>
        </div>
        <div class="atleta-actions">
          <button class="btn btn-treino" onclick="toggleTreinoForm(${atleta.id})">+ Treino</button>
          <button class="btn btn-danger" onclick="removerAtleta(${atleta.id})">Remover</button>
        </div>
      </div>

      <div class="treinos-section">
        <div class="treinos-label">Treinos (${atleta.treinos?.length || 0})</div>
        <div class="treinos-list">
          ${renderTreinos(atleta.treinos)}
        </div>
        ${renderTreinoForm(atleta.id)}
      </div>
    </div>`;
}

function renderTreinos(treinos) {
  if (!treinos || treinos.length === 0) {
    return `<span style="font-family:'DM Mono',monospace;font-size:12px;color:var(--muted)">Nenhum treino registrado</span>`;
  }
  return treinos.map(t => `
    <div class="treino-chip">
      <span class="tipo">${t.tipo}</span> · ${t.data} · ${t.duracaoMinutos}min
    </div>
  `).join('');
}

function renderTreinoForm(atletaId) {
  return `
    <div class="treino-form" id="treino-form-${atletaId}">
      <div style="display:flex;flex-direction:column;gap:4px;flex:1;min-width:120px">
        <label>Data</label>
        <input type="text" id="data-${atletaId}" placeholder="17/04/2026">
      </div>
      <div style="display:flex;flex-direction:column;gap:4px;flex:1;min-width:120px">
        <label>Tipo</label>
        <select id="tipo-${atletaId}">
          <option value="sparring">Sparring</option>
          <option value="tecnico">Técnico</option>
          <option value="fisico">Físico</option>
        </select>
      </div>
      <div style="display:flex;flex-direction:column;gap:4px;flex:1;min-width:100px">
        <label>Duração (min)</label>
        <input type="number" id="duracao-${atletaId}" placeholder="90" min="1">
      </div>
      <button class="btn btn-treino" style="align-self:flex-end" onclick="registrarTreino(${atletaId})">Salvar</button>
    </div>`;
}

function toggleTreinoForm(id) {
  const form = document.getElementById(`treino-form-${id}`);
  form.classList.toggle('active');
}

function showToast(msg, type) {
  const toast = document.getElementById('toast');
  toast.textContent = msg;
  toast.className = `toast ${type} show`;
  setTimeout(() => toast.className = 'toast', 3000);
}
