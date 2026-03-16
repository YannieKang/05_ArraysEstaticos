package Exercicio02;

import java.util.Random;

public class Pedido {
    int numero;
    String data;
    ItemPedido[] itens;
    int indice;

    public Pedido(String data, int totalItens) {
        Random random = new Random();
        //random.nextInt = sobrecarga
        this.numero = random.nextInt(1000, 9999);
        this.data = data;
        this.itens = new ItemPedido[totalItens];
    }

    public void adicionarItem(ItemPedido item){
        if (indice < itens.length){
            itens[indice] = item;
            indice++;
        }

    }

    public double calcularValorTotal(){
        double total = 0;

        for (int i = 0; i < indice; i++){
            total += itens[i].totalParcial();
        }
        return total;
    }
}
