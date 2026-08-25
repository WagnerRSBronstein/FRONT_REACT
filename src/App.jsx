import { useState } from 'react'
import FormularioJogo from './componentes/FormularioJogo'
import ListaJogos from './componentes/ListaJogos'

function App() {
  const [atualizarLista, setAtualizarLista] = useState(false)
  const [jogoParaEditar, setJogoParaEditar] = useState(null)

  function atualizarJogos() {
    setAtualizarLista(!atualizarLista)
  }

  function editarJogo(jogo) {
    setJogoParaEditar(jogo)
  }

  async function excluirJogo(id) {
    const confirmou = window.confirm(
      'Tem certeza que deseja excluir este jogo?'
    )

    if (!confirmou) {
      return
    }

    try {
      const resposta = await fetch(
        `http://localhost:8080/jogos/id/${id}`,
        {
          method: 'DELETE'
        }
      )

      if (!resposta.ok) {
        throw new Error('Erro ao excluir jogo')
      }

      alert('Jogo excluído com sucesso!')
      atualizarJogos()
    } catch (erro) {
      console.error(erro)
      alert('Não foi possível excluir o jogo')
    }
  }

  function jogoAtualizado() {
    setJogoParaEditar(null)
    atualizarJogos()
  }

  return (
    <main> <h1>Catálogo de Jogos Digitais</h1> <FormularioJogo onJogoCadastrado={atualizarJogos} jogoParaEditar={jogoParaEditar} onJogoAtualizado={jogoAtualizado} /> <ListaJogos atualizarLista={atualizarLista} onEditar={editarJogo} onExcluir={excluirJogo} /> </main>
  )
}

export default App