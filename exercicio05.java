package tratamentoExcecao;
import java. util.Scanner;
public class exercicio05 {
    public static void main (String[] args) {
        Scanner ler = new Scanner (System. in) ;
        int qtdeAcerto, totalAlunos = 0, somaAcertos = 0;
        String resp;
        String continua ="S";

        try{
            while (continua.equalsIgnoreCase("S")) {
                System.out.println(" #####Informe o Gabarito #### ");
                qtdeAcerto = 0;

                System.out.print("Informe a questao 1: ");
                resp = ler.next();
                if (resp.equalsIgnoreCase("A")) {
                    qtdeAcerto++;
                }

                System.out.print("Informe a questão 2: ");
                resp = ler.next();
                if (resp.equalsIgnoreCase("B")) {
                    qtdeAcerto++;
                }

                System.out.print("Informe a questao 3: ");
                resp = ler.next();
                if (resp.equalsIgnoreCase("C")) {
                    qtdeAcerto++;
                }

                somaAcertos = +qtdeAcerto;
                totalAlunos++;

                System.out.println(" Total de acertos: " + qtdeAcerto);

                System.out.print("Deseja Continuar? S ou N ");
                continua = ler.next();
            }

                            System.out.println(" Total de acertos: " + somaAcertos);
                            System.out.print("O total de alunos e: " + totalAlunos);
                        }catch (RuntimeException e){
            System.out.println("erro");}
        ler.close();



                    }
        }



