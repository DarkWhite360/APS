package model;

public class Produto {
    private int id;
    private String nome;
    private String categoria;
    private double preco;
    private int quantidade;

    public Produto() {
    }

    public Produto(int id, String nome, String categoria, double preco, int quantidade) {
        this.setId(id);
        this.setNome(nome);
        this.setCategoria(categoria);
        this.setPreco(preco);
        this.setQuantidade(quantidade);
    }

    //------setters-----//
   public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    //-----getters-----//
    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public double getPreco() {
        return this.preco;
    }

    public int getQuantidade() {
        return this.quantidade;
    }
}

