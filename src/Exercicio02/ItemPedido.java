package Exercicio02;

public class ItemPedido {
    String produto;
    double precoUnitario;
    int qtdComprada;

    public ItemPedido(String produto, double precoUnitario, int qtdComprada) {
        this.produto = produto;
        this.precoUnitario = precoUnitario;
        this.qtdComprada = qtdComprada;
    }

    public double totalParcial(){
        return precoUnitario * qtdComprada;
    }
}
