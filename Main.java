import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            // Aqui chamamos o ClienteService que você criou no arquivo anterior
            Clienteservice service = new Clienteservice();

            int opcao = 0;

            while (opcao != 3) {
                System.out.println("\n=== CRM JAVA ===");
                System.out.println("1 - Cadastrar cliente");
                System.out.println("2 - Listar clientes");
                System.out.println("3 - Sair");
                System.out.print("Escolha uma opção: ");

                // Tratamento simples para evitar erros se o usuário digitar letras
                if (scanner.hasNextInt()) {
                    opcao = scanner.nextInt();
                    scanner.nextLine(); // Limpa o buffer
                } else {
                    System.out.println("Por favor, digite um número.");
                    scanner.nextLine(); // Limpa a entrada inválida
                    continue;
                }

                switch (opcao) {
                    case 1:
                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Telefone: ");
                        String telefone = scanner.nextLine();

                        // Importante: a ordem dos parâmetros deve ser a mesma do Construtor em Cliente
                        Cliente cliente = new Cliente(nome, telefone, email);
                        service.adicionarCliente(cliente);
                        break;

                    case 2:
                        service.listarClientes();
                        break;

                    case 3:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            }

            scanner.close();
        }
    }
}