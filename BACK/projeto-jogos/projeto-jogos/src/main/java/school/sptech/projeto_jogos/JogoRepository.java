package school.sptech.projeto_jogos;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

@Repository
public class JogoRepository {

    private final JdbcTemplate jdbcTemplate;

    public JogoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean cadastrar(Jogo jogo) {
        if (!dadosValidos(jogo)) {
            return false;
        }

        if (existePorNome(jogo.getNome())) {
            return false;
        }

        String sql = """ 
                INSERT INTO jogos ( nome, genero, empresa, plataforma, data_lancamento, descricao, nota_metacritic ) VALUES (?, ?, ?, ?, ?, ?, ?) """;

        int linhasAfetadas = jdbcTemplate.update(
                sql,
                jogo.getNome().trim(),
                jogo.getGenero().trim(),
                jogo.getEmpresa().trim(),
                jogo.getPlataforma().trim(),
                jogo.getDataLancamento(),
                jogo.getDescricao().trim(),
                jogo.getNotaMetacritic()
        );

        return linhasAfetadas > 0;
    }

    public List<Jogo> listarTodos() {
        String sql = """ 
                SELECT id, nome, genero, empresa, plataforma, data_lancamento, descricao, nota_metacritic FROM jogos ORDER BY id DESC """;

        return jdbcTemplate.query(
                sql,
                (resultado, numeroLinha) -> montarJogo(resultado)
        );
    }

    public List<Jogo> buscarPorNome(String nome) {
        String sql = """ 
                SELECT id, nome, genero, empresa, plataforma, data_lancamento, descricao, nota_metacritic FROM jogos WHERE LOWER(nome) LIKE LOWER(?) ORDER BY id DESC """;

        return jdbcTemplate.query(
                sql,
                (resultado, numeroLinha) -> montarJogo(resultado),
                "%" + nome.trim() + "%"
        );
    }

    public Jogo atualizar(Integer id, Jogo jogo) {
        if (id == null || id <= 0) {
            return null;
        }

        if (!dadosValidos(jogo)) {
            return null;
        }

        if (!existePorId(id)) {
            return null;
        }

        if (existePorNomeEIdDiferente(jogo.getNome(), id)) {
            return null;
        }

        String sql = """ 
                UPDATE jogos SET nome = ?, genero = ?, empresa = ?, plataforma = ?, data_lancamento = ?, descricao = ?, nota_metacritic = ? WHERE id = ? """;

        int linhasAfetadas = jdbcTemplate.update(
                sql,
                jogo.getNome().trim(),
                jogo.getGenero().trim(),
                jogo.getEmpresa().trim(),
                jogo.getPlataforma().trim(),
                jogo.getDataLancamento(),
                jogo.getDescricao().trim(),
                jogo.getNotaMetacritic(),
                id
        );

        if (linhasAfetadas == 0) {
            return null;
        }

        jogo.setId(id);

        return jogo;
    }

    public boolean deletar(Integer id) {
        if (id == null || id <= 0) {
            return false;
        }

        String sql = "DELETE FROM jogos WHERE id = ?";

        int linhasAfetadas = jdbcTemplate.update(sql, id);

        return linhasAfetadas > 0;
    }

    private boolean dadosValidos(Jogo jogo) {
        if (jogo == null) {
            return false;
        }

        if (jogo.getNome() == null ||
                jogo.getNome().isBlank() ||
                jogo.getNome().trim().length() > 500) {
            return false;
        }

        if (jogo.getGenero() == null ||
                jogo.getGenero().isBlank() ||
                jogo.getGenero().trim().length() > 500) {
            return false;
        }

        if (jogo.getEmpresa() == null ||
                jogo.getEmpresa().isBlank() ||
                jogo.getEmpresa().trim().length() > 500) {
            return false;
        }

        if (jogo.getPlataforma() == null ||
                jogo.getPlataforma().isBlank() ||
                jogo.getPlataforma().trim().length() > 500) {
            return false;
        }

        if (jogo.getDataLancamento() == null) {
            return false;
        }

        if (jogo.getDataLancamento().isAfter(LocalDate.now())) {
            return false;
        }

        if (jogo.getDescricao() == null ||
                jogo.getDescricao().isBlank() ||
                jogo.getDescricao().trim().length() > 500) {
            return false;
        }

        if (jogo.getNotaMetacritic() == null) {
            return false;
        }

        return jogo.getNotaMetacritic() >= 0 &&
                jogo.getNotaMetacritic() <= 100;
    }

    private boolean existePorId(Integer id) {
        String sql = "SELECT COUNT(*) FROM jogos WHERE id = ?";

        Integer quantidade = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                id
        );

        return quantidade != null && quantidade > 0;
    }

    private boolean existePorNome(String nome) {
        String sql = """ 
                SELECT COUNT(*) FROM jogos WHERE LOWER(nome) = LOWER(?) """;

        Integer quantidade = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                nome.trim()
        );

        return quantidade != null && quantidade > 0;
    }

    private boolean existePorNomeEIdDiferente( String nome, Integer id ) {
        String sql = """ 
                SELECT COUNT(*) FROM jogos WHERE LOWER(nome) = LOWER(?) AND id <> ? """;

        Integer quantidade = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                nome.trim(),
                id
        );

        return quantidade != null && quantidade > 0;
    }

    private Jogo montarJogo(ResultSet resultado) throws SQLException {
        Jogo jogo = new Jogo();

        jogo.setId(resultado.getInt("id"));
        jogo.setNome(resultado.getString("nome"));
        jogo.setGenero(resultado.getString("genero"));
        jogo.setEmpresa(resultado.getString("empresa"));
        jogo.setPlataforma(resultado.getString("plataforma"));

        if (resultado.getDate("data_lancamento") != null) {
            jogo.setDataLancamento(
                    resultado.getDate("data_lancamento").toLocalDate()
            );
        }

        jogo.setDescricao(resultado.getString("descricao"));
        jogo.setNotaMetacritic(
                resultado.getInt("nota_metacritic")
        );

        return jogo;
    }
}