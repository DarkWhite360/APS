package dao;

import interfaces.InterfaceProdutoDAO;
import model.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO implements InterfaceProdutoDAO {

    @Override
    public boolean inserir(Produto produto){
        String sql = "INSERT INTO produtos (nome, preco, quantidade, categoria) values (?, ?, ?, ?)";

        try(
                Connection conn = Conexao.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){
            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setString(4, produto.getCategoria());



            return stmt.executeUpdate()>0;

        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean excluir(int id){

        String sql = "DELETE FROM produtos WHERE id = ?";

        try(
                Connection conn = Conexao.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){
            stmt.setInt(1, id);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean editar(Produto produto){

        String sql = "UPDATE produtos SET nome = ?, preco = ?, quantidade = ?, categoria = ? WHERE id = ?";

        try(
                Connection conn = Conexao.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ){

            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getQuantidade());
            stmt.setString(4, produto.getCategoria());
            stmt.setInt(5, produto.getId());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Produto> listarTodos(){
        List<Produto> produtos = new ArrayList<>();

        String sql = "SELECT * FROM produtos";

        try(
                Connection conn = Conexao.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
                ){
            while(rs.next()){
                Produto produto = new Produto();

                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setCategoria(rs.getString("categoria"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setQuantidade(rs.getInt("quantidade"));

                produtos.add(produto);
            }
        } catch (Exception e){
            throw new RuntimeException(e);
        }

        return produtos;
    }

    public Produto buscarProdutoPorId(int id){


        String sql = "SELECT * FROM produtos WHERE id = ?";
        try(
                Connection conn = Conexao.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql);

                ){
            stmt.setInt(1,id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                Produto produto = new Produto();

                produto.setId(rs.getInt("id"));
                produto.setNome(rs.getString("nome"));
                produto.setCategoria(rs.getString("categoria"));
                produto.setPreco(rs.getDouble("preco"));
                produto.setQuantidade(rs.getInt("quantidade"));

                return produto;
            }
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return null;
    } //IMPLEMENTAR O BOTÃO FUTURAMENTE
}
