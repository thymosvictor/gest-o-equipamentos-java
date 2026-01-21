package br.com.gestaoequipamentos.models;

public class Equipamento {

    private Long id;
    private String nome;
    private String descricao;
    private String tipo;
    private String localizacao;
    private boolean ativo;

    public Equipamento(String nome, String descricao, String tipo, String localizacao, boolean ativo) {
        this.nome = nome;
        this.descricao = descricao;
        this.tipo = tipo;
        this.localizacao = localizacao;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    @Override
    public String toString() {
        return "Id: " + id +
                "\nNome: " + nome +
                "\nDescrição: " + descricao +
                "\nTipo: " + tipo +
                "\nLocalização: " + localizacao +
                "\nStatus: " + (ativo ? "Sim" : "Não");
    }
}



