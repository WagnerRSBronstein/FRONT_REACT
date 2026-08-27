package school.sptech.projeto_jogos;

import java.time.LocalDate;

public class Jogo {
    private Integer id;
    private String nome;
    private String genero;
    private String empresa;
    private String plataforma;
    private LocalDate dataLancamento;
    private String descricao;
    private Integer notaMetacritic;

    public Jogo(Integer id, String nome, String genero) {
        this.id = id;
        this.nome = nome;
        this.genero = genero;
    }

    public Jogo() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public LocalDate getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getNotaMetacritic() {
        return notaMetacritic;
    }

    public void setNotaMetacritic(Integer notaMetacritic) {
        this.notaMetacritic = notaMetacritic;
    }
}
