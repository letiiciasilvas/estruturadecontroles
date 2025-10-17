import java.util.Scanner;

public class Exercicio3FaixaEtaria {
    public static void main(String [] args){
        Scanner entrada = new Scanner(System.in);

        int[] contador = new int[5];
        int totalPessoas = 8;

         for (int i = 1; i <= totalPessoas; i++) {
            System.out.print("Digite a idade da pessoa " + i + ": ");
            int idade = entrada.nextInt();

             if (idade <= 15) {
                contador[0]++;
            } else if (idade <= 30) {
                contador[1]++;
            } else if (idade <= 45) {
                contador[2]++;
            } else if (idade <= 60) {
                contador[3]++;
            } else {
                contador[4]++;
            }

            double porcentagem1 = (contador[0] * 100.0) / totalPessoas;
            double porcentagem5 = (contador[4] * 100.0) / totalPessoas;

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Faixa 1 (até 15 anos): " + contador[0] + " pessoas");
        System.out.println("Faixa 2 (16 a 30 anos): " + contador[1] + " pessoas");
        System.out.println("Faixa 3 (31 a 45 anos): " + contador[2] + " pessoas");
        System.out.println("Faixa 4 (46 a 60 anos): " + contador[3] + " pessoas");
        System.out.println("Faixa 5 (acima de 60 anos): " + contador[4] + " pessoas");

    System.out.printf("\nPorcentagem na 1ª faixa (até 15 anos): %.2f%%\n", porcentagem1);
    System.out.printf("Porcentagem na 5ª faixa (acima de 60 anos): %.2f%%\n", porcentagem5);


        entrada.close();

    }
    }
}
        


