package poo;

public abstract class Cliente{
    protected String nome;
    protected String email;
    protected String id;
    protected String telefone;

    public Cliente(String nome, String email){
        this.nome = nome;
        this.email = email;
    }

    public abstract String getIdentificadorUnico();

}