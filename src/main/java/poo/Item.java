package poo;

public class Item{
    private Produto produto;
    private int quantidade;
    private double precoUnitario;

    public Item (Produto produto, int quantidade){
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = produto.preco;
    }

    public double getSubTotal(){
        return this.produto.preco * this.quantidade;
    }


    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
    public double getPrecoUnitario() {
        return precoUnitario;
    }
}
