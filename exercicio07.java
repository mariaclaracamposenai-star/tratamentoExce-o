package tratamentoExcecao;
import java.util.Scanner;
public class exercicio07 {
    public static void main (String[] args) {

        Scanner ler = new Scanner(System.in);
        int fat = 1, num;
        try {
            System.out.print("Informe o Fatorial: ");
            num = ler.nextInt();

            if (num < 0) {
                System.out.print(" Não existe fatorial de número negativo!");
                System.exit(0);
            }
                for (int i = 1; i <= num; i++) {
                    fat *= i;
                    }
                    System.out.println("O fatorial de " + num + " é :" + fat);

        } catch (RuntimeException e) {
            System.out.println("erro");
            ler.close();
        }
    }
}