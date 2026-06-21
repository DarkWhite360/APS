package interfaces;

import model.Produto;

import java.util.List;

public interface InterfaceProdutoDAO {

    public boolean inserir(Produto produto);
    public boolean excluir (int id);
    public boolean editar (Produto produto);
    public List<Produto> listarTodos();
}
