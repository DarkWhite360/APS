import ProdutoController.ProdutoController;
import model.Produto;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormCadastroProduto extends JFrame {
    private JTextField Txt_Produto;
    private JTextField Txt_Categoria;
    private JTextField Txt_Quantidade;
    private JButton Btn_Adicionar;
    private JButton Btn_Cadastrar;
    private JButton Btn_Excluir;
    private JTextField Txt_Preco;
    private JButton Btn_Limpar;
    private JLabel Lbl_Produto;
    private JLabel Lbl_Categoria;
    private JLabel Lbl_Quantidade;
    private JLabel Lbl_preco;
    private JPanel MainPanel;

    ProdutoController produtoController = new ProdutoController();

    public FormCadastroProduto() {
        setContentPane(MainPanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setTitle("Cadastro de Produto");
        setVisible(true);

        limparCampos();
        habilitarCampos(false);

        Btn_Adicionar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                habilitarCampos(true);
                Btn_Adicionar.setEnabled(false);
                Btn_Excluir.setEnabled(false);
            }
        });

        Btn_Cadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = Txt_Produto.getText().trim();
                String categoria = Txt_Categoria.getText().trim();
                if(nome.isEmpty()||categoria.isEmpty()){
                    JOptionPane.showMessageDialog(null,
                            "Campo produto e categoria são obrigatórios!",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int quantidade = Integer.parseInt(Txt_Quantidade.getText());
                    double preco = Double.parseDouble(Txt_Preco.getText());

                    if (quantidade < 0) {
                        JOptionPane.showMessageDialog(null,
                                "Quantidade deve ser maior que zero",
                                "Erro",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (preco < 0) {
                        JOptionPane.showMessageDialog(null,
                                "Preço deve ser maior que zero",
                                "Erro",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (produtoController.adicionarProduto(new Produto(nome, categoria, preco, quantidade))) {
                        JOptionPane.showMessageDialog(null,
                                "Produto adicionado com sucesso!",
                                "Sucesso",
                                JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Ocorreu um erro ao adicionar o produto tente novamente mais tarde!",
                                "Erro",
                                JOptionPane.ERROR_MESSAGE);
                    }

                    limparCampos();
                    produtoController.listaProdutos();
                }catch (NumberFormatException ex){
                    JOptionPane.showMessageDialog(null,
                            "O campo quantidade e campo preço precisam ser numéricos",
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        Btn_Limpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limparCampos();
            }
        });
    }

        public void limparCampos(){
            Txt_Categoria.setText("");
            Txt_Produto.setText("");
            Txt_Preco.setText("");
            Txt_Quantidade.setText("");
        }
        public void habilitarCampos(boolean status){
            Txt_Produto.setEnabled(status);
            Txt_Categoria.setEnabled(status);
            Txt_Quantidade.setEnabled(status);
            Txt_Preco.setEnabled(status);
        }
}
