package Exercicio03;

import java.util.Scanner;

public class Main {
    static BilheteUnico[] bilhete = new BilheteUnico[3];
    static Scanner sc = new Scanner(System.in);
    static int index;

    public static void main(String[] args) {
       int opcao;

       do {
           System.out.println("[1] Cadastrar bilhete");
           System.out.println("[2] Carregar bilhete");
           System.out.println("[3] Consultar bilhete");
           System.out.println("[4] Passar na catraca");
           System.out.println("[5] Finalizar");
           opcao = sc.nextInt();

           switch (opcao){
               case 1 -> cadastrar();
               case 2 -> carregar();
               case 3 -> consultarSaldo();
               case 4 -> passarNaCatraca();
               case 5 -> System.out.println("Até breve");
               default -> System.out.println("Opção inválida");

           }
       }while (opcao != 5);
    }

    private static void cadastrar(){
        String nome;
        long cpf;
        String tipoTarifa;

        if (index < bilhete.length){
            System.out.println("Nome do usuário: ");
            nome = sc.next();
            System.out.println("CPF: ");
            cpf = sc.nextLong();
            System.out.println("Tipo de tarifa(estudante | professor | comum): ");
            tipoTarifa = sc.next();
            bilhete[index] = new BilheteUnico(new Usuario(nome, cpf, tipoTarifa));
            index++;
        }
        else{
            System.out.println("Erro ao gerar bilhete! Procure um posto de atendimento");
        }
    }

    public static BilheteUnico pesquisar() {
        long cpf;

        System.out.println("Digite seu cpf: ");
        cpf = sc.nextLong();
        for (int i = 0; i < index; i++){
            if (bilhete[i].usuario.cpf == cpf){
                return bilhete[i];
            }
        }
        System.out.println("Bilhete não encontrado");
        return null;
    }

    public static void carregar(){
        double valor;
        BilheteUnico bilheteUnico = pesquisar();
        if (bilheteUnico != null){
            System.out.print("Valor da recarga: ");
            valor = sc.nextDouble();
            //carregar que está dentro do bilhete != metodo carregar
            bilheteUnico.carregar(valor);
        }
    }
    public static void consultarSaldo(){
        BilheteUnico bilheteUnico = pesquisar();
        if (bilheteUnico != null){
            System.out.println("Saldo atual R$" + bilheteUnico.saldo);
        }
    }

    public static void passarNaCatraca(){
        BilheteUnico bilheteUnico = pesquisar();
        if(bilheteUnico != null){
            if (bilheteUnico.passarNaCatraca() == false){
                System.out.println("Saldo insuficiente");
            }
            System.out.println("Saldo atual R$" + bilheteUnico.saldo);
        }
    }


}






