import ProdutoController.ProdutoController;
import dao.ProdutoDAO;
import model.Produto;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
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
    private JTable table1;
    private JButton Btn_Listar;
    private JButton Btn_Editar;

    ProdutoController produtoController = new ProdutoController();

    DefaultTableModel modeloTabela = new DefaultTableModel(
            new Object[]{
                    "ID", "PRODUTO", "CATEGORIA", "QUANTIDADE", "PREÇO", "TOTAL"
            }, 0
    );

    static int id = 0;

    public FormCadastroProduto() {
        setContentPane(MainPanel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 1000);
        setLocationRelativeTo(null);
        setTitle("Cadastro de Produto");
        setVisible(true);
        table1.setModel(modeloTabela);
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
                if (nome.isEmpty() || categoria.isEmpty()) {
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

                    if (Btn_Cadastrar.getText().equals("Cadastrar")) {
                        id++;
                        if (produtoController.adicionarProduto(new Produto(id, nome, categoria, preco, quantidade))) {
                            JOptionPane.showMessageDialog(null,
                                    "Produto adicionado com sucesso!",
                                    "Sucesso",
                                    JOptionPane.INFORMATION_MESSAGE);
                            Btn_Excluir.setEnabled(true);
                        } else {
                            JOptionPane.showMessageDialog(null,
                                    "Ocorreu um erro ao adicionar o produto tente novamente mais tarde!",
                                    "Erro",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    } else {

                        int linhaSelecionada = table1.getSelectedRow();
                        int id = (int) table1.getValueAt(linhaSelecionada, 0);

                        if (produtoController.editarProduto(new Produto(id, nome, categoria, preco, quantidade))) {
                            JOptionPane.showMessageDialog(null,
                                    "Produto adicionado com sucesso!",
                                    "Sucesso",
                                    JOptionPane.INFORMATION_MESSAGE);
                            Btn_Excluir.setEnabled(true);
                        } else {
                            JOptionPane.showMessageDialog(null,
                                    "Ocorreu um erro ao adicionar o produto tente novamente mais tarde!",
                                    "Erro",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    }

                    Btn_Cadastrar.setText("Cadastrar");
                    atualizarLista();
                    limparCampos();

                } catch (NumberFormatException ex) {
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

        Btn_Listar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarLista();
            }
        });


        Btn_Excluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int linhaSelecionada = table1.getSelectedRow();
                if (linhaSelecionada != -1) {
                    int id = (int) table1.getValueAt(linhaSelecionada, 0);
                    int confirm = JOptionPane.showConfirmDialog(null, "Confirma a exclusão", "Atenção", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        produtoController.excluir(id);
                        JOptionPane.showMessageDialog(null, "Produto excluido com sucesso");
                    }
                    atualizarLista();
                } else {
                    JOptionPane.showMessageDialog(null, "Selecione uma linha para excluir");
                }
            }
        });


        Btn_Editar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int linhaSelecionada = table1.getSelectedRow();
                if (linhaSelecionada == 0) {
                    JOptionPane.showMessageDialog(null, "Necessário selecionar uma linha");
                    return;
                } else {
                    Btn_Cadastrar.setText("Atualizar");
                    habilitarCampos(true);
                    Txt_Produto.setText(String.valueOf(modeloTabela.getValueAt(linhaSelecionada, 1)));
                    Txt_Categoria.setText(String.valueOf(modeloTabela.getValueAt(linhaSelecionada, 2)));
                    Txt_Quantidade.setText(String.valueOf(modeloTabela.getValueAt(linhaSelecionada, 3)));
                    Txt_Preco.setText(String.valueOf(modeloTabela.getValueAt(linhaSelecionada, 4)));
                }
            }
        });

    }

    public void atualizarLista() {


        modeloTabela.setNumRows(0);
        for (Produto p : ProdutoController.listarProdutos()) {

            modeloTabela.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getCategoria(),
                    p.getQuantidade(),
                    p.getPreco(),
                    p.getQuantidade() * p.getPreco()
            });
        }
    }


    public void limparCampos() {
        Txt_Categoria.setText("");
        Txt_Produto.setText("");
        Txt_Preco.setText("");
        Txt_Quantidade.setText("");
    }

    public void habilitarCampos(boolean status) {
        Txt_Produto.setEnabled(status);
        Txt_Categoria.setEnabled(status);
        Txt_Quantidade.setEnabled(status);
        Txt_Preco.setEnabled(status);
    }
}
