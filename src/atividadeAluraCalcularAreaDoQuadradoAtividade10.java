import java.util.Scanner;

public class atividadeAluraCalcularAreaDoQuadradoAtividade10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcao;
        System.out.println("Digite 1: Para Calcular Área do Quadrado");
        System.out.println("Digite 2: Para Calcular Área do Circulo");
        opcao = sc.nextInt();

        switch (opcao){
            case 1:
                System.out.print("Você escolheu calcular a área do quadrado: ");
                System.out.println("Digite o lado do quadrado: ");
                int lado = sc.nextInt();
                int resultado = lado * lado;
                System.out.println(resultado);
                break;
            case 2:
                System.out.print("Você escolheu calcular a área do Circulo: ");
                System.out.println("Digite o Raio do Círculo: ");
                int raio = sc.nextInt();
                double areaDoCirculo = (3.14 * raio * raio) ;
                System.out.println(areaDoCirculo);
                break;

        }
        }
    }
