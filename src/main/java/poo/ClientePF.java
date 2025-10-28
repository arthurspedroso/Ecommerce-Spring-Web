package poo;

public class ClientePF extends Cliente {
    private String cpf;

    public ClientePF(String nome, String email, String cpf){
        super(nome, email);
        this.cpf = cpf;
    }

    @Override
    public String getIdentificadorUnico() {
        return this.id;
    }

    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public String getCpf() {
        return this.cpf;
    }
}
