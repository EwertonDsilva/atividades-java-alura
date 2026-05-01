import java.util.Scanner;

public class atividadeAluraCalcularNumeroFatorialAtividade13 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite Um Número: ");
        int numero = sc.nextInt();

        int fatorial = 1;
        int soma = 0;

        for (int i = 1; i <= numero; i++) {
            soma += i;
            fatorial *= i;
        }
            System.out.println("A Soma é: " + soma + "e a fatorial é " + fatorial);
        }
    }







