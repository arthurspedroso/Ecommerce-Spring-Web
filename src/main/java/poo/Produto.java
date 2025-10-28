package poo;

import java.util.Objects;

public class Produto{
    protected String nome;
    protected double preco;
    protected int estoque;
    protected String id;
    protected String descricao;

    Produto(String id, String nome, double preco, String descricao,int estoque){
        this.nome = nome;
        this.preco = preco;
        this.id = id;
        this.descricao = descricao;
        this.estoque = estoque;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return this.id.equals(produto.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public String getNome(){
        return this.nome;
    }

    public double getPreco(){
        return this.preco;
    }

    public int getEstoque(){
        return this.estoque;
    }

    public void setNome(String n){
        this.nome = n;
    }

    public void setPreco(double p){
        this.preco = p;
    }

    public void setEstoque(int e){
        this.estoque = e;
    }

    public String getDescricao(){
        return this.descricao;
    }

    public String getID(){
        return this.id;
    }

    public void adicionarEstoque(int quantidade){
        if(quantidade > 0){
            this.estoque += quantidade;
        }
    }
    void Imprime_produto(){
        System.out.println("Nome do Produto: "+ this.nome);
        System.out.println("Preco: "+ this.preco);
        System.out.println("Estoque: "+ this.estoque);
        System.out.println("Descricao: "+this.descricao);
    }
}
