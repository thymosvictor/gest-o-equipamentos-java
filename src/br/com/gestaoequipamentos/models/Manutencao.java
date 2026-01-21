package br.com.gestaoequipamentos.models;

public class Manutencao {
    private Long  id;
    private Long idEquipamento;
    private String tipo;
    private String descricao;
    private String responsavel;
    private String prioridade;
    private boolean concluida;

    public Manutencao(Long idEquipamento, String tipo, String descricao, String responsavel, String prioridade, boolean concluida) {
        this.idEquipamento = idEquipamento;
        this.tipo = tipo;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.prioridade = prioridade;
        this.concluida = false;
    }

    public void concluirManutencao() {
        if (!concluida) {
            this.concluida = true;
        }
    }

    public boolean isConcluida() {
        return concluida;
    }

    public String getStatusManutencao() {
        return concluida ? "Concluida" : "Em andamento";
    }

    //Getters//

    public Long getId() {
        return id;
    }

    public Long getIdEquipamento() {
        return idEquipamento;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public String getPrioridade() {
        return prioridade;
    }


    //SETTERS//

    public void setId(Long id) {
        this.id = id;
    }

    public void setIdEquipamento(Long idEquipamento) {
        this.idEquipamento = idEquipamento;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}
