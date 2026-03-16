package Exercicio02;

public class Cliente {
    String nome;
    long cpf;
    Pedido[] pedidos;
    int indice;

    public Cliente(String nome, long cpf, int totalPedidos) {
        this.nome = nome;
        this.cpf = cpf;
        this.pedidos = new Pedido[totalPedidos];
    }

    public void adicionarPedido(Pedido pedido){
        if(indice < this.pedidos.length){
            this.pedidos[indice] = pedido;
            indice++;
        }
    }

    public double total(){
        double valorTotal = 0;
        for(int i = 0; i < indice; i++){
            valorTotal += pedidos[i].calcularValorTotal();
        }
        return valorTotal;
    }
}
