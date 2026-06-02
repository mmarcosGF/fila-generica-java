public class Clientes {
    private String nome;
    private String cpf;

    public Clientes(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    @Override
     public String toString(){
        return "Cliente{Nome: '" + nome + "', CPF: '" + cpf + "'}";
     }
    
}

