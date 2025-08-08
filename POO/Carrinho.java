package POO;

import java.util.ArrayList;

public class Carrinho {
   private ArrayList<Item> itens = new ArrayList<Item>();

   public void AdicionarItem(Produto produto, int quantidade){
       Item novoProduto = new Item(produto, quantidade);
       itens.add(novoProduto);
   }

   public double CalculaTotal(){
       double total = 0;
       for( Item item : itens){
           total+= item.CalculaValor();
       }
       return total;
   }

   public void MostrarResumo(){
       System.out.println("======================== Resumo do carrinho =======================");
       for(Item item : itens){
           System.out.println(item.quantidade + " unidades de " + item.produto.nome_produto + " disponíveis em estoque");
       }
       System.out.println("Total do carrinho: " + CalculaTotal());
   }

   class Item {
       Produto produto;
       int quantidade;

       public Item(Produto produto, int quantidade){
           this.produto = produto;
           this.quantidade = quantidade;
       }

       public double CalculaValor(){
           return produto.preco * quantidade;
       }

   }

}
