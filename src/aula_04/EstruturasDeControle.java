package aula_04;

public class EstruturasDeControle {
    public static void main(String[] args) {

        float media = 5;
        int numeroFaltas = 15;
        int numero = 10;

        String nome = "Gustavo";
        int idade = 20;

        String resultado = (numero % 2 == 0) ? "Par" : "Impar";

        System.out.println("O número " + numero + " é " + resultado);

        System.out.println("Olá " + idade + " você tem " + nome + " anos");

        if(media >= 6) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }

        if(media >= 6.0 && numeroFaltas <= 20) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }

        if(media < 6.0 || numeroFaltas > 20) {
            System.out.println("Reprovado!");
        } else {
            System.out.println("Aprovado!");
        }
    }
}
