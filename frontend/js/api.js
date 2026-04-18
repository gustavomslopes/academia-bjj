const API = 'http://localhost:8080';

async function getAtletas() {
  const res = await fetch(`${API}/atletas`);
  return res.json();
}

async function postAtleta(atleta) {
  const res = await fetch(`${API}/atletas`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(atleta)
  });
  return res;
}

async function deleteAtleta(id) {
  return fetch(`${API}/atletas/${id}`, { method: 'DELETE' });
}

async function postTreino(atletaId, treino) {
  const res = await fetch(`${API}/atletas/${atletaId}/treinos`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(treino)
  });
  return res;
}
