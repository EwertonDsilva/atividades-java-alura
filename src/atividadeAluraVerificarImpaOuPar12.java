import java.util.Scanner;

public class atividadeAluraVerificarImpaOuPar12 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um Número: ");
        int numero = sc.nextInt();

        if(numero % 2 == 0 ){
            System.out.println("O Número Digitado é PAR");
        }else{
            System.out.println("O  Número é IMPAR");
        }
    }
}
