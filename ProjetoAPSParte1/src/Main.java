import controller.ProdutoController;
import model.Produto;
import java.util.ArrayList;
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ProdutoController controller = new ProdutoController();

        int op;

        //menu opções//
        do {
            System.out.println("<<<<Sistema de controle de produtos>>>>");
            System.out.println("1- Cadastrar Produto");
            System.out.println("2- Listar Produtos");
            System.out.println("3- Sair");
            System.out.println("Opção: ");
            op = sc.nextInt();

            switch (op) {
                case 1:
                    controller.adicionarProduto();
                    break;

                case 2:
                    controller.listarProduto();
                    break;

                case 3:
                    System.out.println("Fechando sistema de cadastro.");
                    break;

                default:1
                    System.out.println("Opção inválida, digite novamente.");
            }
        } while(op != 3);
    }
}
