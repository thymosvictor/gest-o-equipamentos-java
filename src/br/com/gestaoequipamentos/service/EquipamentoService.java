package br.com.gestaoequipamentos.service;

import java.util.ArrayList;
import java.util.List;

import br.com.gestaoequipamentos.models.Equipamento;

public class EquipamentoService {

    private List<Equipamento> equipamentos = new ArrayList<>();
    private Long proximoId = 1L;

    // CREATE
    public Equipamento cadastrarEquipamento(Equipamento equipamento) {
        equipamento.setId(proximoId++);      // gera ID
        equipamentos.add(equipamento);       // adiciona na lista
        return equipamento;
    }

    //READ// listar todos
    public List<Equipamento> listar() {
        return equipamentos;
    }

    //READ// buscar por id

    public Equipamento buscarEquipamentoPorId(Long id) {
        for (Equipamento e : equipamentos) {
            if(e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    //UPDATE//

    public boolean atualizar(Long id, Equipamento dadosAtualizados) {
        Equipamento existente = buscarEquipamentoPorId(id);

        if (existente != null) {
            existente.setNome(dadosAtualizados.getNome());
            existente.setDescricao(dadosAtualizados.getDescricao());
            existente.setTipo(dadosAtualizados.getTipo());
            existente.setLocalizacao(dadosAtualizados.getLocalizacao());
            existente.setAtivo(dadosAtualizados.isAtivo());
            return true;
        }
        return false;
    }

    //DELETE//

    public boolean remover(Long id) {
        Equipamento equipamento = buscarEquipamentoPorId(id);
        if (equipamento != null) {
            equipamentos.remove(equipamento);
            return true;
        }
        return false;
    }
}



