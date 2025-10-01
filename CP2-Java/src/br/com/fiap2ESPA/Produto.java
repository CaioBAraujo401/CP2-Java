package br.com.fiap2ESPA;

public class Produto {
    private int numeroItem;
    private String nomeProduto;
    private int quantidadeEstoque;
    private double preco;
    private boolean ativo = true; // valor padrão

    // Construtor padrão
    public Produto() {}

    // Construtor com parâmetros
    public Produto(int numeroItem, String nomeProduto, int quantidadeEstoque, double preco) {
        this.numeroItem = numeroItem;
        this.nomeProduto = nomeProduto;
        this.quantidadeEstoque = quantidadeEstoque;
        this.preco = preco;
    }

    // Getters e Setters
    public int getNumeroItem() { return numeroItem; }
    public void setNumeroItem(int numeroItem) { this.numeroItem = numeroItem; }

    public String getNomeProduto() { return nomeProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }

    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    // Metodo que retorna o valor do inventário (estoque * preço)
    public double getValorEstoque() {
        return quantidadeEstoque * preco;
    }

    // toString sobrescrito
    @Override
    public String toString() {
        String status = ativo ? "Ativo" : "Descontinuado";
        return "Número do Item       : " + numeroItem +
                "\nNome                : " + nomeProduto +
                "\nQuantidade em Estoque: " + quantidadeEstoque +
                "\nPreço               : R$ " + preco +
                "\nValor do Estoque    : R$ " + getValorEstoque() +
                "\nStatus do Produto   : " + status;
    }
}

