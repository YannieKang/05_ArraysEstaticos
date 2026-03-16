package Exercicio01;

public class MonitorEnergia {
    double[] consumo;
    int indice;

    public MonitorEnergia(int tamanho) {
        this.consumo = new double[tamanho];
    }

    public void registrar(double valor) {
        //variavel indice não pode ficar dentro pq toda vez que inicializa ele vai botar o valor no 0
        if (indice < consumo.length) {
            consumo[indice] = valor;
            indice++;
        }
    }

    public double calcularMedia() {
        double media = 0;
        int total = 0;
        for (double valor : consumo) {
            if (valor != 0) {
                media += valor;
                total++;
            }
        }
        return media / total;
    }
    //Outro jeito de fazer
    //public double calcularMedia(){
    // return calcularMedia(1, consumo.length;
    // }

    public double calcularMedia(int inicio, int fim) {
        double media = 0;
        int total = 0;
        for (int i = inicio - 1; i < fim; i++) {
            if (consumo[i] != 0) {
                media += consumo[i];
                total++;
            }
        }
        return media / total;
    }
}
