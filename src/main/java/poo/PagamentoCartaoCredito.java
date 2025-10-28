package poo;

import java.time.LocalDate;

public class PagamentoCartaoCredito implements IPagamento{
    private String numeroCartao;
    private String nomeTitular;
    private LocalDate dataValidade;
    private StatusPagamento statusPagamento;

    @Override
    public boolean processarPagamento(double valor) {
        if(valor < 5000){
            statusPagamento = StatusPagamento.APROVADO;
            return true;
        }else{
            statusPagamento = StatusPagamento.RECUSADO;
            return false;
        }
    }

    @Override
    public StatusPagamento getStatus() {
        return statusPagamento;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }
}
