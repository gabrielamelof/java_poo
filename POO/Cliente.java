package POO;

public class Cliente {
    String nome_cliente, email, telefone;

    //Construtor para a criação de novos clientes
    public Cliente(String nome_cliente, String email, String telefone){
        this.nome_cliente = nome_cliente;
        this.email = email;
        this.telefone = telefone;
    }

    //Para a exibição das informações de um produto
    public void MostrarDados(){
        System.out.println("================== Informações do Cliente ===================");
        System.out.println("Nome: " + nome_cliente);
        System.out.println("E-mail: " + email);
        System.out.println("Telefone: " + telefone);
    }


}
