import java.util.Scanner;
public class atividadeAluraCompararNumeroAtividade09 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

            System.out.print("Digite Um Número: ");
            int numeroUm = sc.nextInt();
            System.out.print("Digite Outro Número: ");
            int numeroDois = sc.nextInt();

            if (numeroUm == numeroDois){
                System.out.println("Os Número São Iguais");}
             else if(numeroUm > numeroDois){
                System.out.println("O Primeiro Número é Maior");
            }else{
                System.out.println("O Segundo Número é Maior");
            }

        sc.close();








    }
}
