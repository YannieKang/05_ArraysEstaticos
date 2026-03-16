package Exemplos;

public class Exemplo02 {
    public static void main(String[] args) {
        System.out.println(somar(2, 3));
        System.out.println(somar(2, 3, 5));
        System.out.println(somar(1, 2, 3, 4, 5, 6));


    }

    //... -> representa que não é uma quantidade fixa
    public static int somar(int... v) {
        int total = 0;
        for (int i : v){
            total += i;
        }
        return total;
    }
}
