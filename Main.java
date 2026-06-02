public class Main {
    public static void main(String[] args) {

        // ==========================================
        // TESTE 1: Fila de Clientes
        // ==========================================
        System.out.println("=== TESTANDO FILA DE CLIENTES ===");
        Fila<Clientes> filaClientes = new Fila<>();
        
        
        filaClientes.adicionar(new Clientes("Ana Silva", "111.222.333-44"));
        filaClientes.adicionar(new Clientes("Bruno Costa", "555.666.777-88"));
        filaClientes.adicionar(new Clientes("Carlos Souza", "999.000.111-22"));

        
        IO.println("--- Lista Inicial ---");
        filaClientes.listar();

        
        IO.println("\nPrimeiro da fila: " + filaClientes.primeiro());

        
        IO.println("Atendendo (removendo): " + filaClientes.proximo());

        
        IO.println("\n--- Lista Após Atendimento ---");
        filaClientes.listar();

        
        IO.println("Quantidade restante: " + filaClientes.quantidade());
        IO.println("\n" + "=".repeat(40) + "\n");


        
        System.out.println("=== TESTANDO FILA DE CHAMADOS ===");
        Fila<Chamado> filaChamados = new Fila<>();
        
        filaChamados.adicionar(new Chamado(101, "Erro no login do sistema"));
        filaChamados.adicionar(new Chamado(102, "Impressora não reconhecida"));

        System.out.println("--- Lista Inicial ---");
        filaChamados.listar();

        System.out.println("\nPrimeiro da fila: " + filaChamados.primeiro());
        System.out.println("Resolvendo (removendo): " + filaChamados.proximo());

        System.out.println("\n--- Lista Após Resolução ---");
        filaChamados.listar();

        System.out.println("Quantidade restante: " + filaChamados.quantidade());
        System.out.println("\n" + "=".repeat(40) + "\n");


     
        System.out.println("=== TESTANDO FILA DE PEDIDOS ===");
        Fila<Pedido> filaPedidos = new Fila<>();
        
        filaPedidos.adicionar(new Pedido(5001, 150.50));
        filaPedidos.adicionar(new Pedido(5002, 89.90));

        System.out.println("--- Lista Inicial ---");
        filaPedidos.listar();

        System.out.println("\nPrimeiro da fila: " + filaPedidos.primeiro());
        System.out.println("Enviando (removendo): " + filaPedidos.proximo());

        System.out.println("\n--- Lista Após Envio ---");
        filaPedidos.listar();

        System.out.println("Quantidade restante: " + filaPedidos.quantidade());
    }
}