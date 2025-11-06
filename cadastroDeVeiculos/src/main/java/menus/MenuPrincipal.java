package menus;

import bo.VeiculoBO;
import java.util.List;
import java.util.Scanner;
import models.Veiculo;

public class MenuPrincipal {

    private VeiculoBO bo;
    private Scanner sc;

    public MenuPrincipal() {
        this.bo = new VeiculoBO();
        this.sc = new Scanner(System.in);
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("1 - Salvar Veiculo");
            System.out.println("2 - Editar Veiculo");
            System.out.println("3 - Excluir Veiculo");
            System.out.println("4 - Listar Todos os Veiculos");
            System.out.println("5 - Buscar Veiculo por ID");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // limpa o buffer

            switch (opcao) {
                case 1 -> salvarVeiculo();
                case 2 -> editarVeiculo();
                case 3 -> excluirVeiculo();
                case 4 -> listarTodos();
                case 5 -> buscarPorId();
                case 0 -> {
                    System.out.println("Encerrando o programa...");
                    System.exit(0);
                }
                default -> System.out.println("Opcao invalida! Tente novamente.");
            }
        }
    }

    // ------------------------ OPÇÃO 1 ------------------------
    private void salvarVeiculo() {
        try {
            Veiculo veiculo = new Veiculo();

            System.out.print("Nome: ");
            veiculo.setNome(sc.nextLine());

            System.out.print("Modelo: ");
            veiculo.setModelo(sc.nextLine());

            System.out.print("Marca: ");
            veiculo.setMarca(sc.nextLine());

            System.out.print("Ano: ");
            veiculo.setAno(sc.nextInt());
            sc.nextLine();

            System.out.print("Placa: ");
            veiculo.setPlaca(sc.nextLine());

            bo.salvar(veiculo);
            System.out.println("Veiculo cadastrado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ------------------------ OPÇÃO 2 ------------------------
    private void editarVeiculo() {
        try {
            System.out.print("Digite o ID do veiculo que deseja editar: ");
            int id = sc.nextInt();
            sc.nextLine();

            Veiculo veiculo = bo.listarPorId(id);
            if (veiculo == null || veiculo.getId() == 0) {
                System.out.println("Veiculo nao encontrado!");
                return;
            }

            System.out.println("\n== Dados atuais ==");
            System.out.println("Nome: " + veiculo.getNome());
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Marca: " + veiculo.getMarca());
            System.out.println("Ano: " + veiculo.getAno());
            System.out.println("Placa: " + veiculo.getPlaca());

            System.out.println("\n== Digite os novos dados ==");
            System.out.print("Novo nome: ");
            veiculo.setNome(sc.nextLine());
            System.out.print("Novo modelo: ");
            veiculo.setModelo(sc.nextLine());
            System.out.print("Nova marca: ");
            veiculo.setMarca(sc.nextLine());
            System.out.print("Novo ano: ");
            veiculo.setAno(sc.nextInt());
            sc.nextLine();
            System.out.print("Nova placa: ");
            veiculo.setPlaca(sc.nextLine());

            bo.editar(veiculo);
            System.out.println("Veiculo atualizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ------------------------ OPÇÃO 3 ------------------------
    private void excluirVeiculo() {
        try {
            System.out.print("Digite o ID do veiculo que deseja excluir: ");
            int id = sc.nextInt();
            sc.nextLine();

            Veiculo veiculo = bo.listarPorId(id);
            if (veiculo == null || veiculo.getId() == 0) {
                System.out.println("Veiculo nao encontrado!");
                return;
            }

            int resultado = bo.excluir(id);
            if (resultado > 0) {
                System.out.println("Veiculo excluído com sucesso!");
            } else {
                System.out.println("Falha ao excluir o veiculo.");
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    // ------------------------ OPÇÃO 4 ------------------------
    private void listarTodos() {
        List<Veiculo> lista = bo.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum veiculo cadastrado.");
        } else {
            System.out.println("\n===== LISTA DE VEICULOS =====");
            for (Veiculo veiculo : lista) {
                System.out.println(veiculo.getId() + " | " + veiculo.getNome() + " | " + veiculo.getModelo() +
                        " | " + veiculo.getMarca() + " | " + veiculo.getAno() + " | " + veiculo.getPlaca());
            }
        }
    }

    // ------------------------ OPÇÃO 5 ------------------------
    private void buscarPorId() {
        System.out.print("Digite o ID do veiculo: ");
        int id = sc.nextInt();
        sc.nextLine();

        Veiculo veiculo = bo.listarPorId(id);
        if (veiculo == null || veiculo.getId() == 0) {
            System.out.println("Veiculo nao encontrado!");
        } else {
            System.out.println("\n===== DETALHES DO VEICULO =====");
            System.out.println("ID: " + veiculo.getId());
            System.out.println("Nome: " + veiculo.getNome());
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Marca: " + veiculo.getMarca());
            System.out.println("Ano: " + veiculo.getAno());
            System.out.println("Placa: " + veiculo.getPlaca());
        }
    }
}
