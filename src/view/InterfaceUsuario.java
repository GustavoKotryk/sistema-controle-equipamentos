package view;

import service.EstoqueService;
import model.*;
import java.util.*;

public class InterfaceUsuario {
    private Scanner scanner;
    private EstoqueService estoqueService;

    public InterfaceUsuario() {
        this.scanner = new Scanner(System.in);
        this.estoqueService = new EstoqueService();
    }

    public void iniciar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("Encerrando sistema");
        scanner.close();
    }

    private void exibirMenu() {
        System.out.println("\n===============================");
        System.out.println("  Sistema de Controle WEG 20");
        System.out.println("===============================");
        System.out.println("\n1 - Cadastrar Equipamento");
        System.out.println("2 - Listar Todos os Equipamentos");
        System.out.println("3 - Listar Equipamentos por Tipo");
        System.out.println("4 - Pesquisar Equipamento por Código");
        System.out.println("5 - Remover Equipamento por Código");
        System.out.println("6 - Movimentar Estoque");
        System.out.println("7 - Relatórios de Estoque");
        System.out.println("8 - Busca Avançada por Nome");
        System.out.println("9 - Busca Avançada por Preço");
        System.out.println("0 - Sair");
        System.out.print("\nDigite a opção desejada ");
    }

    private int lerOpcao() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }

    private void processarOpcao(int opcao) {
        scanner.nextLine();

        switch (opcao) {
            case 1:
                cadastrarEquipamento();
                break;
            case 2:
                listarTodosEquipamentos();
                break;
            case 3:
                listarPorTipo();
                break;
            case 4:
                pesquisarPorCodigo();
                break;
            case 5:
                removerPorCodigo();
                break;
            case 6:
                movimentarEstoque();
                break;
            case 7:
                exibirRelatorios();
                break;
            case 8:
                buscarPorNome();
                break;
            case 9:
                buscarPorPreco();
                break;
            case 0:
                System.out.println("Saindo do sistema");
                break;
            default:
                System.out.println("Opção inválida Tente novamente");
        }
    }

    private void cadastrarEquipamento() {
        try {
            System.out.print("Digite o código ");
            String codigo = scanner.nextLine();
            System.out.print("Digite o nome ");
            String nome = scanner.nextLine();
            System.out.print("Digite a quantidade ");
            int quantidade = scanner.nextInt();
            System.out.print("Digite o preço ");
            double preco = scanner.nextDouble();

            System.out.println("Selecione o tipo de equipamento");
            System.out.println("1 - Motor Elétrico");
            System.out.println("2 - Painel de Controle");
            System.out.print("Opção ");
            int tipo = scanner.nextInt();
            scanner.nextLine();

            boolean sucesso;
            if (tipo == 1) {
                System.out.print("Digite a potência (CV) ");
                double potencia = scanner.nextDouble();
                sucesso = estoqueService.cadastrarEquipamento(codigo, nome, quantidade, preco, "motor", potencia, null);
            } else if (tipo == 2) {
                System.out.print("Digite a tensão ");
                String tensao = scanner.nextLine();
                sucesso = estoqueService.cadastrarEquipamento(codigo, nome, quantidade, preco, "painel", 0, tensao);
            } else {
                System.out.println("Tipo de equipamento inválido");
                return;
            }

            if (sucesso) {
                System.out.println("Equipamento cadastrado com sucesso");
            } else {
                System.out.println("Erro Código de equipamento já existe");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida Tente novamente");
            scanner.nextLine();
        }
    }

    private void listarTodosEquipamentos() {
        List<Equipamento> equipamentos = estoqueService.listarTodos();
        if (equipamentos.isEmpty()) {
            System.out.println("Nenhum equipamento cadastrado");
            return;
        }
        System.out.println("\n--- Todos os Equipamentos ---");
        for (Equipamento equip : equipamentos) {
            System.out.println(equip);
        }
    }

    private void listarPorTipo() {
        try {
            System.out.println("Selecione o tipo para listar");
            System.out.println("1 - Motor Elétrico");
            System.out.println("2 - Painel de Controle");
            System.out.print("Opção ");
            int tipo = scanner.nextInt();
            scanner.nextLine();

            List<Equipamento> equipamentos;
            if (tipo == 1) {
                equipamentos = estoqueService.listarPorTipo("motor");
            } else if (tipo == 2) {
                equipamentos = estoqueService.listarPorTipo("painel");
            } else {
                System.out.println("Tipo inválido");
                return;
            }

            if (equipamentos.isEmpty()) {
                System.out.println("Nenhum equipamento deste tipo cadastrado");
                return;
            }
            System.out.println("\n--- Equipamentos do Tipo Selecionado ---");
            for (Equipamento equip : equipamentos) {
                System.out.println(equip);
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida Tente novamente");
            scanner.nextLine();
        }
    }

    private void pesquisarPorCodigo() {
        System.out.print("Digite o código do equipamento ");
        String codigo = scanner.nextLine();
        Equipamento equip = estoqueService.buscarPorCodigo(codigo);
        if (equip != null) {
            System.out.println("\n--- Equipamento Encontrado ---");
            System.out.println(equip);
        } else {
            System.out.println("Equipamento não encontrado");
        }
    }

    private void removerPorCodigo() {
        System.out.print("Digite o código do equipamento para remover ");
        String codigo = scanner.nextLine();
        if (estoqueService.removerEquipamento(codigo)) {
            System.out.println("Equipamento removido com sucesso");
        } else {
            System.out.println("Erro Equipamento não encontrado");
        }
    }

    private void movimentarEstoque() {
        try {
            System.out.print("Digite o código do equipamento ");
            String codigo = scanner.nextLine();
            Equipamento equip = estoqueService.buscarPorCodigo(codigo);
            if (equip == null) {
                System.out.println("Equipamento não encontrado");
                return;
            }

            System.out.println("Equipamento selecionado " + equip.getNome() + " (Quantidade atual " + equip.getQuantidade() + ")");
            System.out.println("Escolha a operação");
            System.out.println("1 - Adicionar unidades");
            System.out.println("2 - Retirar unidades");
            System.out.print("Opção ");
            int tipoMovimentacao = scanner.nextInt();
            System.out.print("Digite a quantidade a movimentar ");
            int quantidade = scanner.nextInt();
            scanner.nextLine();

            boolean sucesso = estoqueService.movimentarEstoque(codigo, quantidade, tipoMovimentacao == 1);
            if (sucesso) {
                System.out.println("Estoque movimentado com sucesso");
            } else {
                System.out.println("Erro na movimentação Verifique a quantidade disponível");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida Tente novamente");
            scanner.nextLine();
        }
    }

    private void exibirRelatorios() {
        System.out.println("\n--- Relatórios de Estoque ---");
        System.out.println("Quantidade total de equipamentos " + estoqueService.getQuantidadeTotal());

        Equipamento maiorPreco = estoqueService.getEquipamentoMaiorPreco();
        if (maiorPreco != null) {
            System.out.println("Equipamento com maior preço " + maiorPreco.getNome() + " (R$" + maiorPreco.getPreco() + ")");
        } else {
            System.out.println("Não há equipamentos para gerar relatórios");
        }

        Equipamento maiorQtd = estoqueService.getEquipamentoMaiorQuantidade();
        if (maiorQtd != null) {
            System.out.println("Equipamento com maior quantidade " + maiorQtd.getNome() + " (" + maiorQtd.getQuantidade() + ")");
        } else {
            System.out.println("Não há equipamentos para gerar relatórios");
        }

        List<Equipamento> estoqueBaixo = estoqueService.getEstoqueBaixo(5);
        if (!estoqueBaixo.isEmpty()) {
            System.out.println("\n--- Equipamentos com Estoque Baixo (< 5) ---");
            for (Equipamento equip : estoqueBaixo) {
                System.out.println(equip);
            }
        } else {
            System.out.println("Nenhum equipamento com estoque baixo");
        }
    }

    private void buscarPorNome() {
        System.out.print("Digite parte do nome do equipamento ");
        String nomeParcial = scanner.nextLine();
        List<Equipamento> encontrados = estoqueService.buscarPorNome(nomeParcial);
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum equipamento encontrado com esse nome");
        } else {
            System.out.println("\n--- Equipamentos encontrados ---");
            for (Equipamento equip : encontrados) {
                System.out.println(equip);
            }
        }
    }

    private void buscarPorPreco() {
        try {
            System.out.print("Digite o preço mínimo ");
            double precoMinimo = scanner.nextDouble();
            scanner.nextLine();

            List<Equipamento> encontrados = estoqueService.buscarPorPrecoAcimaDe(precoMinimo);
            if (encontrados.isEmpty()) {
                System.out.println("Nenhum equipamento encontrado com preço acima de R$" + precoMinimo);
            } else {
                System.out.println("\n--- Equipamentos com preço acima de R$" + precoMinimo + " ---");
                for (Equipamento equip : encontrados) {
                    System.out.println(equip);
                }
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida Tente novamente");
            scanner.nextLine();
        }
    }
}