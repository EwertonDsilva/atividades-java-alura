import java.util.Scanner;
public class Loop {
    public static void main (String[] args){
        Scanner leitura = new Scanner (System.in);
        double mediaAvaliacao = 0;
        double nota = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Digite sua avaliação para o filme: ");
            nota = leitura.nextDouble();
            mediaAvaliacao +=  nota; //  += invez de repetir usa ( += )  ou (invez de repetir a mesma palavra igual a ele mesmo de usa +=)

        }

        System.out.println("Média de avaliações " + mediaAvaliacao/3);



    }
}
