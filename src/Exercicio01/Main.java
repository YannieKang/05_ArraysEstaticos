package Exercicio01;

public class Main {
    public static void main(String[] args) {
        MonitorEnergia monitor = new MonitorEnergia(10);
        monitor.registrar(2);
        monitor.registrar(1);
        monitor.registrar(3);
        monitor.registrar(4);
        monitor.registrar(2);
        monitor.registrar(1);


        System.out.println("media de consumo: " + monitor.calcularMedia());
        System.out.println(monitor.calcularMedia(3,5));
    }
}
