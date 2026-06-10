package ProdutoController;

import model.Produto;

import java.util.ArrayList;
import java.util.Scanner;

public class ProdutoController {
    Scanner sc = new Scanner(System.in);

    public ArrayList<Produto> listaProdutos = new ArrayList<Produto>();

    public double calcularTotal(int quantidade, double preco){
        return quantidade*preco;
    }

    public boolean adicionarProduto(Produto produto) {
        return listaProdutos.add(produto);
    }

    public void listaProdutos(){
        if(listaProdutos.isEmpty()){
            System.out.println("Nenhum Produto Encontrado");
            return;
        }
        for (Produto produto: listaProdutos){
            System.out.println("---------------------");
            System.out.println("PRODUTO: " +produto.getNome());
            System.out.println("Categoria: " +produto.getCategoria());
            System.out.println("Quantidade: " +produto.getQuantidade());
            System.out.println("Preço: " +produto.getPreco());
            System.out.println("Valor total em estoque: R$" +calcularTotal(produto.getQuantidade(), produto.getPreco()));
        }
    }

}
