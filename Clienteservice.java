import java.util.ArrayList;
import java.util.List;

public class Clienteservice {

    private final List<Cliente> clientes = new ArrayList<>();

    // CREATE
    public void adicionarCliente(Cliente cliente) {
        if (cliente != null) {
            clientes.add(cliente);
            System.out.println("Cliente " + cliente.getNome() + " cadastrado!");
        } else {
            System.out.println("Erro: Cliente nulo.");
        }
    }

    // READ - listar
    public void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Lista vazia.");
            return;
        }

        clientes.forEach(Cliente::exibirDados);
    }

    // READ - buscar
    public Cliente buscarPorNome(String nome) {
        for (Cliente c : clientes) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }

        System.out.println("Cliente não encontrado: " + nome);
        return null;
    }

    // DELETE
    public boolean removerClientePorEmail(String email) {

        boolean removido = clientes.removeIf(
            c -> c.getEmail().equalsIgnoreCase(email)
        );

        if (removido) {
            System.out.println("Cliente removido com sucesso.");
        } else {
            System.out.println("Cliente não encontrado.");
        }

        return removido;
    }
}
