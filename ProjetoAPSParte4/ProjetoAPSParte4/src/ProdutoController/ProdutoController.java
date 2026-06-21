package ProdutoController;

import dao.ProdutoDAO;
import model.Produto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProdutoController {
    Scanner sc = new Scanner(System.in);

    static ProdutoDAO produtoDAO = new ProdutoDAO();

    public static ArrayList<Produto> listaProdutos = new ArrayList<Produto>();

    public double calcularTotal(int quantidade, double preco){
        return quantidade*preco;
    }

    public boolean adicionarProduto(Produto produto) {
        return produtoDAO.inserir(produto);
    }

    public boolean editarProduto(Produto produto) {
        return produtoDAO.editar(produto);
    }

    public boolean excluir(int id){
        return produtoDAO.excluir(id);
    }

    public static List<Produto> listarProdutos(){
        return produtoDAO.listarTodos();
    }

}
