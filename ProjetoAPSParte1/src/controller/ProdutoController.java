package controller;
import model.Produto;
import java.util.ArrayList;
import java.util.Scanner;

public class ProdutoController {
    Scanner sc = new Scanner(System.in);
    //Armazenamento da lista de objeto de produtos//
    public ArrayList<Produto> listaProdutos = new ArrayList<Produto>();

    public double calcularTotal(int quatidade, double preco){
        return quatidade*preco;
    }

    public void adicionarProduto(){
        int id=0;

        System.out.println("Nome:");
        String nome = sc.nextLine();

        System.out.println("Categoria: ");
        String categoria = sc.nextLine();

        System.out.println("Preço: ");
        double preco = sc.nextDouble();
        sc.nextLine();

        System.out.println("Quantidade: ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        Produto produto = new Produto(id, nome, categoria, preco, quantidade);
        listaProdutos.add(produto);

        System.out.println("Produto cadastrado com sucesso!!!");
    }

    public void listarProduto(){
        int j=0;
        if(listaProdutos.isEmpty()){
            System.out.println("Nenhum produto cadastrado");
            return;
        }
        for(Produto produto : listaProdutos){
            System.out.println("-----------------------------");
            System.out.println("PRODUTO " +(j+1));
            System.out.println("ID: " +produto.getId());
            System.out.println("Nome: " +produto.getNome());
            System.out.println("CATEGORIA: " +produto.getCategoria());
            System.out.println("QUANTIDADE: " +produto.getQuantidade());
            System.out.println("PREÇO: " +produto.getPreco());
            System.out.println("VALOR TOTAL DO PRODUTO EM ESTOQUE: R$" +calcularTotal(produto.getQuantidade(), produto.getPreco()));
        }
    }

}
