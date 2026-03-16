package Exemplos;

public class Exemplo01 {
    public static void main(String[] args) {
        int[] x = {1, 2, 3};
        double[] y = {0.5, 1.5, 3.0};
        String[] z = {"a", "b", "c"};

        imprimir(x);
        imprimir(y);
        imprimir(z);
    }

    //usa static pq não estamos trabalhando com objeto
    public static void imprimir(double[] v) {
        //length = atributo; v --> variavel, e seu atributo --> length
        for(int i = 0; i < v.length; i++){
            System.out.print(v[i] + " ");
        }
    }

    public static void imprimir(int[] v) {
        //    declaração da variável   valor
        //for(_______________________:________)
        //for mais usado nesse caso, porém esse laço não tem como controlar os índices
        //ent se for para imprimir só os índices pares esse laço não serve
        for(int i : v){
            System.out.print(i + " ");
        }
    }

    public static void imprimir(String[] v) {
        for(String i : v){
            System.out.print(i + " ");
        }
    }
}
