import java.util.Scanner;

public class Exercicio7AnaliseDadosPessoais {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int qtdMais50 = 0;
        double somaAlturasEntre10e20 = 0;
        int qtdEntre10e20 = 0;
        int qtdPesoMenor40 = 0;

        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Pessoa " + i + ":");

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            System.out.print("Altura (em metros): ");
            double altura = scanner.nextDouble();

            System.out.print("Peso (em kg): ");
            double peso = scanner.nextDouble();

            System.out.println();

            
            if (idade > 50) {
                qtdMais50++;
            }

            
            if (idade >= 10 && idade <= 20) {
                somaAlturasEntre10e20 += altura;
                qtdEntre10e20++;
            }

           
            if (peso < 40) {
                qtdPesoMenor40++;
            }
        }

       
        double mediaAlturaEntre10e20 = 0;
        if (qtdEntre10e20 > 0) {
            mediaAlturaEntre10e20 = somaAlturasEntre10e20 / qtdEntre10e20;
        }

        double porcentagemPesoMenor40 = (qtdPesoMenor40 / 5.0) * 100;

        
        System.out.println("==========================================");
        System.out.println("Quantidade de pessoas com mais de 50 anos: " + qtdMais50);
        System.out.printf("Média das alturas das pessoas entre 10 e 20 anos: %.2f m%n", mediaAlturaEntre10e20);
        System.out.printf("Porcentagem de pessoas com peso inferior a 40 kg: %.1f%%%n", porcentagemPesoMenor40);
        System.out.println("==========================================");

        scanner.close();
    }
}