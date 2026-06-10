package tratamentoExcecao;

import java. util.Scanner;

public class exercicio01 {
        public static void main (String[] args) {
            Scanner ler = new Scanner(System.in);
            int a, b;

            System.out.print("Informe o primeiro valor: ");
            a = ler.nextInt();

            System.out.print("Informe o segundo valor .: ");
            b = ler.nextInt();

            try {

            System.out.println("Resultados");
            System.out.println("Soma: " + (a + b));
            System.out.println("Subtraçao: " + (a - b));
            System.out.println("Multiplicação: " + (a * b));
            System.out.println("Divisao inteira: " + (a % b));
            System.out.println("Divisao exata: " + ((double) a / b));
        }catch (ArithmeticException erro){
                System.out.println("Erro");

        }
}}
