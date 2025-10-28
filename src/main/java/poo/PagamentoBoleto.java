package poo;

import java.time.LocalDate;

public class PagamentoBoleto implements IPagamento{
    private String codigoBarras;
    private LocalDate dataVencimento;
    private double valor;
    private StatusPagamento statusPagamento;

    @Override
    public boolean processarPagamento(double valor) {
            statusPagamento = StatusPagamento.APROVADO;
            return true;
    }

    @Override
    public StatusPagamento getStatus() {
        return statusPagamento;
    }

    public double getValor() {
        return valor;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
