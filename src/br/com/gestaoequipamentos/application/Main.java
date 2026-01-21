package br.com.gestaoequipamentos.application;

import java.util.List;
import java.util.Scanner;

import br.com.gestaoequipamentos.models.Equipamento;
import br.com.gestaoequipamentos.service.EquipamentoService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EquipamentoService equipamentoService = new EquipamentoService();
        boolean rodando = true;

        while (rodando) {
            // Menu
            System.out.println("\n=== GESTÃO DE EQUIPAMENTOS ===");
            System.out.println("1 - Cadastrar equipamento");
            System.out.println("2 - Listar equipamentos");
            System.out.println("3 - Buscar equipamento por ID");
            System.out.println("4 - Atualizar equipamento");
            System.out.println("5 - Remover equipamento");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    // CREATE
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    System.out.print("Tipo: ");
                    String tipo = sc.nextLine();

                    System.out.print("Localização: ");
                    String localizacao = sc.nextLine();

                    System.out.print("Ativo? (sim/nao): ");
                    String ativoStr = sc.nextLine().trim().toLowerCase();
                    boolean ativo = ativoStr.equals("sim");

                    Equipamento equipamento = new Equipamento(nome, descricao, tipo, localizacao, ativo);
                    equipamentoService.cadastrarEquipamento(equipamento);
                    System.out.println("Equipamento cadastrado com sucesso! ID: " + equipamento.getId());
                    break;

                case 2:
                    // READ - listar
                    List<Equipamento> lista = equipamentoService.listar();
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum equipamento cadastrado.");
                    } else {
                        for (Equipamento eq : lista) {
                            System.out.println("\n" + eq);
                        }
                    }
                    break;

                case 3:
                    // READ - buscar por ID
                    System.out.print("Digite o ID do equipamento: ");
                    Long idBuscar = sc.nextLong();
                    sc.nextLine(); // limpar buffer

                    Equipamento encontrado = equipamentoService.buscarEquipamentoPorId(idBuscar);
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("Equipamento não encontrado.");
                    }
                    break;

                case 4:
                    // UPDATE
                    System.out.print("Digite o ID do equipamento para atualizar: ");
                    Long idAtualizar = sc.nextLong();
                    sc.nextLine(); // limpar buffer

                    Equipamento existente = equipamentoService.buscarEquipamentoPorId(idAtualizar);
                    if (existente != null) {
                        System.out.print("Novo nome (" + existente.getNome() + "): ");
                        String novoNome = sc.nextLine();

                        System.out.print("Nova descrição (" + existente.getDescricao() + "): ");
                        String novaDescricao = sc.nextLine();

                        System.out.print("Novo tipo (" + existente.getTipo() + "): ");
                        String novoTipo = sc.nextLine();

                        System.out.print("Nova localização (" + existente.getLocalizacao() + "): ");
                        String novaLocalizacao = sc.nextLine();

                        System.out.print("Ativo? (sim/nao) (" + (existente.isAtivo() ? "sim" : "nao") + "): ");
                        String novoAtivoStr = sc.nextLine().trim().toLowerCase();
                        boolean novoAtivo = novoAtivoStr.equals("sim");

                        Equipamento dadosAtualizados = new Equipamento(
                                novoNome.isEmpty() ? existente.getNome() : novoNome,
                                novaDescricao.isEmpty() ? existente.getDescricao() : novaDescricao,
                                novoTipo.isEmpty() ? existente.getTipo() : novoTipo,
                                novaLocalizacao.isEmpty() ? existente.getLocalizacao() : novaLocalizacao,
                                novoAtivo
                        );

                        boolean atualizado = equipamentoService.atualizar(idAtualizar, dadosAtualizados);
                        if (atualizado) {
                            System.out.println("Equipamento atualizado com sucesso!");
                        } else {
                            System.out.println("Falha na atualização.");
                        }

                    } else {
                        System.out.println("Equipamento não encontrado.");
                    }
                    break;

                case 5:
                    // DELETE
                    System.out.print("Digite o ID do equipamento para remover: ");
                    Long idRemover = sc.nextLong();
                    sc.nextLine(); // limpar buffer

                    boolean removido = equipamentoService.remover(idRemover);
                    if (removido) {
                        System.out.println("Equipamento removido com sucesso!");
                    } else {
                        System.out.println("Equipamento não encontrado.");
                    }
                    break;

                case 0:
                    rodando = false;
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}

