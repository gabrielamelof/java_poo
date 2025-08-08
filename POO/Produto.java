package POO;

public class Produto {
    String nome_produto;
    double preco;

    // Construtor que cria umn novo produto com nome e preço
    public Produto(String nome_produto, double preco){
        this.nome_produto = nome_produto;
        this.preco = preco;
    }

    // Exibição de informações dos produtos
    public void ExibirInfo(){
        System.out.println("============= Informações do Produto ====================");
        System.out.println("Produto: " + nome_produto);
        System.out.println("Preço: " + preco);
    }

    public void AplicarDesconto(double percentual){
        if(percentual > 0 && percentual <= 100){
            double desconto = preco * (percentual / 100);
            preco = preco - desconto;
        }else{
            System.out.println("Esse percentual de desconto não pode ser aplicado!");
        }
    }
}

