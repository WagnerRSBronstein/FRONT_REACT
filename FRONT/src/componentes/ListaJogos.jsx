import { useEffect, useState } from 'react'
import styles from './ListaJogos.module.css'

function ListaJogos({ atualizarLista, onEditar, onExcluir }) {
    const [jogos, setJogos] = useState([])
    const [carregando, setCarregando] = useState(true)
    const [erro, setErro] = useState('')

    async function buscarJogos() {
        try {
            setCarregando(true)
            setErro('')

            const resposta = await fetch('http://localhost:8080/jogos')

            if (!resposta.ok) {
                throw new Error('Não foi possível buscar os jogos')
            }

            const dados = await resposta.json()
            setJogos(dados)
        } catch (erro) {
            console.error(erro)
            setErro('Não foi possível carregar os jogos')
        } finally {
            setCarregando(false)
        }
    }

    useEffect(() => {
        buscarJogos()
    }, [atualizarLista])

    if (carregando) {
        return <p>Carregando jogos...</p>
    }

    if (erro) {
        return <p>{erro}</p>
    }

    function formatarData(data) {
        if (!data) {
            return 'Data não informada'
        }

        const [ano, mes, dia] = data.split('-')

        return `${dia}/${mes}/${ano}`
    }

    return (
        <section className={styles.lista}> <h2>Jogos cadastrados</h2> {jogos.length === 0 ? (<p>Nenhum jogo cadastrado.</p>) : (<div className={styles.cards}> {jogos.map((jogo) => (<article className={styles.card} key={jogo.id}>
            <h3>{jogo.nome}</h3>

            <p> <strong>Gênero:</strong> {jogo.genero} </p>

            <p> <strong>Empresa:</strong> {jogo.empresa} </p>

            <p> <strong>Plataforma:</strong> {jogo.plataforma} </p>

            <p> <strong>Data de lançamento:</strong>{' '} {formatarData(jogo.dataLancamento)} </p>

            <p> <strong>Descrição:</strong> {jogo.descricao} </p>

            <p> <strong>Nota Metacritic:</strong>{' '} {jogo.notaMetacritic ?? 'Não informada'} </p>

            <div className={styles.acoes}> <button className={styles.botaoEditar} onClick={() => onEditar(jogo)} > Editar </button> <button className={styles.botaoExcluir} onClick={() => onExcluir(jogo.id)} > Excluir </button> </div>
        </article>))} </div>)} </section>
    )
}

export default ListaJogos