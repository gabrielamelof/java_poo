package POO;

public class Main {
    public static void main(String[] args) {

        //Criação dos novos produtos
        Produto produto1 = new Produto("Óculos", 80.50);
        Produto produto2 = new Produto("Garrafa", 20);
        Produto produto3 = new Produto("Teclado", 10.65);

        //Exibição dos novos produtos
        produto1.ExibirInfo();
        produto2.ExibirInfo();
        produto3.ExibirInfo();

        // Criando um novo cliente
        Cliente cliente1 = new Cliente("Gabriela", "gabi@gmail.com", "11111111");

        //Mostrando as informações do cliente criado
        cliente1.MostrarDados();

        //Mostra o resumo do pedido antes da aplicação de desconto
        Carrinho carrinho = new Carrinho();
        carrinho.AdicionarItem(produto1, 5);

        System.out.println("Resumo da compra antes da aplicação do desconto:");
        carrinho.MostrarResumo();

        produto1.AplicarDesconto(5);
        produto2.AplicarDesconto(10);
        produto3.AplicarDesconto(15);

        System.out.println("Resumo da compra após aplicação do desconto");
        carrinho.MostrarResumo();



    }
}
