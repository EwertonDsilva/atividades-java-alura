import java.util.Scanner;

public class OutroLoopWhile {
    public static void main (String[] args){
        Scanner leitura = new Scanner (System.in);
        double mediaAvaliacao = 0;
        double nota = 0;
        int totalDeNotas = 0;

        while (nota != -1) {
            System.out.println("Digite sua avaliação para o filme ou -1 para encerrar ");
            nota = leitura.nextDouble();

            if(nota != -1){

                mediaAvaliacao +=  nota; //  += invez de repetir usa ( += )  ou (invez de repetir a mesma palavra igual a ele mesmo de usa +=)
                totalDeNotas++;
            }

        }

        System.out.println("Média de avaliações " + mediaAvaliacao / totalDeNotas);



    }
}



