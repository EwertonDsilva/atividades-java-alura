public class atividadePrecoDoProduto06 {
    public static void main (String[] args){

        double precoOriginal = 20.20;
        double percentualDesconto = 10;


        double resultado = (precoOriginal * percentualDesconto) / 100;
        double precoFinal = precoOriginal - resultado;

        System.out.println("O Preço Original era " + precoOriginal + " e com o desconto ficou " + precoFinal);




    }

}
