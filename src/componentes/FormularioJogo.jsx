import { useEffect, useState } from 'react'
import styles from './FormularioJogo.module.css'

const jogoVazio = {
    nome: '',
    genero: '',
    empresa: '',
    plataforma: '',
    dataLancamento: '',
    descricao: '',
    notaMetacritic: ''
}

function FormularioJogo({ onJogoCadastrado, jogoParaEditar, onJogoAtualizado }) {
    const [jogo, setJogo] = useState(jogoVazio)
    const [carregando, setCarregando] = useState(false)

    useEffect(() => {
        if (jogoParaEditar) {
            setJogo(jogoParaEditar)
        } else {
            setJogo(jogoVazio)
        }
    }, [jogoParaEditar])

    function atualizarCampo(event) {
        const { name, value } = event.target

        setJogo({
            ...jogo,
            [name]: value
        })
    }

    async function cadastrarOuAtualizar(event) {
        event.preventDefault()
        if (
            jogo.notaMetacritic === '' ||
            Number(jogo.notaMetacritic) < 0 ||
            Number(jogo.notaMetacritic) > 100
        ) {
            alert('Informe uma nota entre 0 e 100')
            return
        }

        setCarregando(true)

        try {
            const estaEditando = jogoParaEditar !== null

            const url = estaEditando
                ? `http://localhost:8080/jogos/id/${jogo.id}`
                : 'http://localhost:8080/jogos'

            const resposta = await fetch(url, {
                method: estaEditando ? 'PUT' : 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({
                    ...jogo,
                    notaMetacritic: Number(jogo.notaMetacritic)
                })
            })

            if (!resposta.ok) {
                throw new Error('Erro ao salvar jogo')
            }

            if (estaEditando) {
                alert('Jogo atualizado com sucesso!')
                onJogoAtualizado()
            } else {
                alert('Jogo cadastrado com sucesso!')
                onJogoCadastrado()
            }

            setJogo(jogoVazio)
        } catch (erro) {
            console.error(erro)
            alert('Não foi possível salvar o jogo')
        } finally {
            setCarregando(false)
        }
    }

    return (
        <section className={styles.formulario}> <h2> {jogoParaEditar ? 'Editar jogo' : 'Cadastrar jogo'} </h2> <form onSubmit={cadastrarOuAtualizar}> <input name="nome" placeholder="Nome do jogo" value={jogo.nome} onChange={atualizarCampo} required /> <input name="genero" placeholder="Gênero" value={jogo.genero} onChange={atualizarCampo} required /> <input name="empresa" placeholder="Empresa desenvolvedora" value={jogo.empresa} onChange={atualizarCampo} required /> <input name="plataforma" placeholder="Plataforma" value={jogo.plataforma} onChange={atualizarCampo} required /> <input type="date" name="dataLancamento" value={jogo.dataLancamento} onChange={atualizarCampo} required /> <textarea name="descricao" placeholder="Descrição" value={jogo.descricao} onChange={atualizarCampo} /> <input type="number" name="notaMetacritic" placeholder="Nota do Metacritic" min="0" max="100" value={jogo.notaMetacritic} onChange={atualizarCampo} /> <button type="submit" disabled={carregando}>
            {carregando
                ? 'Salvando...'
                : jogoParaEditar
                    ? 'Salvar alterações'
                    : 'Cadastrar jogo'}
        </button> {jogoParaEditar && (<button type="button" className={styles.botaoCancelar} onClick={onJogoAtualizado} > Cancelar edição </button>)} </form> </section>
    )
}

export default FormularioJogo