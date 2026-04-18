async function carregarAtletas() {
  try {
    const atletas = await getAtletas();
    renderAtletas(atletas);
  } catch (e) {
    showToast('Erro ao conectar na API', 'error');
  }
}

async function cadastrarAtleta() {
  const nome = document.getElementById('nome').value.trim();
  const faixa = document.getElementById('faixa').value;
  const peso = parseFloat(document.getElementById('peso').value);
  const idade = parseInt(document.getElementById('idade').value);

  if (!nome || !faixa || !peso || !idade) {
    showToast('Preencha todos os campos', 'error');
    return;
  }

  try {
    const res = await postAtleta({ nome, faixa, peso, idade });
    if (res.ok) {
      document.getElementById('nome').value = '';
      document.getElementById('faixa').value = '';
      document.getElementById('peso').value = '';
      document.getElementById('idade').value = '';
      showToast('Atleta cadastrado!', 'success');
      carregarAtletas();
    }
  } catch (e) {
    showToast('Erro ao cadastrar', 'error');
  }
}

async function removerAtleta(id) {
  try {
    await deleteAtleta(id);
    showToast('Atleta removido', 'success');
    carregarAtletas();
  } catch (e) {
    showToast('Erro ao remover', 'error');
  }
}

async function registrarTreino(id) {
  const data = document.getElementById(`data-${id}`).value.trim();
  const tipo = document.getElementById(`tipo-${id}`).value;
  const duracaoMinutos = parseInt(document.getElementById(`duracao-${id}`).value);

  if (!data || !duracaoMinutos) {
    showToast('Preencha data e duração', 'error');
    return;
  }

  try {
    const res = await postTreino(id, { data, tipo, duracaoMinutos });
    if (res.ok) {
      showToast('Treino registrado!', 'success');
      carregarAtletas();
    }
  } catch (e) {
    showToast('Erro ao registrar treino', 'error');
  }
}

carregarAtletas();
