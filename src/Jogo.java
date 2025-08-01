import java.util.Random;
import java.util.Scanner;

public class Jogo{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random gerador = new Random();
        String escJogd, escMaq, winner = "";
        int escNjgd, escNmaq, total, totalR, winP = 0, WinM = 0;

        while (winP < 3 && WinM < 3){



            System.out.print("Qual numero você escolhe?: ");
            escNjgd = sc.nextInt();
            System.out.print("Escolhe Ímpar ou Par? [I/P]: ");
            escJogd = sc.next();

            escNmaq = gerador.nextInt(100);

            total = escNjgd + escNmaq;
            totalR = total %2;

            if (totalR==0){// se esse numero par
              if (escJogd.equalsIgnoreCase("P")){
                  winP ++;
                  winner = "Você Ganhou";

              }else {
                  WinM ++;
                  winner = "Você Perdeu";
              }

            }else {
                if (escJogd.equalsIgnoreCase("I")){
                    winP ++;
                    winner = "Você Ganhou";

                }else {
                    WinM ++;
                    winner = "Você Perdeu";
                }
            }
            System.out.printf("Você escolheu %d e %s e eu escolhi %d, o total ficou %d, %s", escNjgd, escJogd, escNmaq,total, winner);
            System.out.printf("%n============Placar============ %nPlayer: %d %nMaquina: %d%n==============================%n", winP, WinM);

        }
        if (winP ==3){
            System.out.print("Parabens você ganhou:)");
        }else {
            System.out.println("Que pena você perdeu:(");
        }
    }
}