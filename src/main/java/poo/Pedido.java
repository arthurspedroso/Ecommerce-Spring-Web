package poo;

import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private List<Item> itens;
    private Cliente cliente;
    private IPagamento metodoPagamento;
    private StatusPedido statusPedido;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.statusPedido = StatusPedido.PENDENTE;
    }

    public double calcularTotal(){
        double total = 0;
        for(int i = 0; i < itens.size(); i++){
            total += this.itens.get(i).getSubTotal();
        }
        return total;
    }


    public void adicionarItem(Item item){
        int j = itens.indexOf(item);
        if(j != -1){
            this.itens.get(j).setQuantidade(itens.get(j).getQuantidade() + item.getQuantidade());
        }else{
            this.itens.add(item);
        }
    }
    public void removerItem(Item item){
        this.itens.remove(item);
    }

    public boolean confirmarPedido(){
        if(this.statusPedido == StatusPedido.PENDENTE){
            if(this.metodoPagamento != null) {
                if(this.metodoPagamento.processarPagamento(this.calcularTotal())){
                    this.statusPedido = StatusPedido.PROCESSANDO;
                    return true;
                }else{
                    this.statusPedido = StatusPedido.PENDENTE;
                    return false;
                }
            }else{
                return false;
            }
        }else {
            return false;
        }
    }


    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public List <Item> getItens() {
        return new ArrayList<>(this.itens);
    }

    public IPagamento getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(IPagamento metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }
}
