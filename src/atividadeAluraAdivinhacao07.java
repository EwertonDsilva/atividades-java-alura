import java.util.Random;
import java.util.Scanner;
public class atividadeAluraAdivinhacao07 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

            int numeroAleatorio = new Random().nextInt(100);
            int tentativas = 0;
            int numeroDigitado = 0;

            while (tentativas < 5){
                System.out.println("Digite um número: ");
                tentativas = sc.nextInt();
                tentativas++;

                if(numeroDigitado == numeroAleatorio){
                    System.out.println("O Número Digitado está Correto ");
                } else if ( numeroDigitado != numeroAleatorio) {
                    System.out.println("O Número Digitado é diferente");

                }
            }



        }

        }




