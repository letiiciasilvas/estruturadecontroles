import java.util.Scanner;

public class Exercicio8AnaliseDemografica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int qtdMais50Menos60kg = 0;
        int qtdAlturaMenor150 = 0;
        int somaIdadesMenor150 = 0;
        int qtdOlhosAzuis = 0;
        int qtdRuivosNaoAzuis = 0;

        
        for (int i = 1; i <= 6; i++) {
            System.out.println("Pessoa " + i + ":");

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            System.out.print("Peso (kg): ");
            double peso = scanner.nextDouble();

            System.out.print("Altura (m): ");
            double altura = scanner.nextDouble();

            System.out.print("Cor dos olhos (A - azul, P - preto, V - verde, C - castanho): ");
            char olhos = scanner.next().toUpperCase().charAt(0);

            System.out.print("Cor dos cabelos (P - preto, C - castanho, L - loiro, R - ruivo): ");
            char cabelos = scanner.next().toUpperCase().charAt(0);

            System.out.println();

            
            if (idade > 50 && peso < 60) {
                qtdMais50Menos60kg++;
            }

            
            if (altura < 1.50) {
                somaIdadesMenor150 += idade;
                qtdAlturaMenor150++;
            }

            
            if (olhos == 'A') {
                qtdOlhosAzuis++;
            }

           
            if (cabelos == 'R' && olhos != 'A') {
                qtdRuivosNaoAzuis++;
            }
        }

       
        double mediaIdadesMenor150 = 0;
        if (qtdAlturaMenor150 > 0) {
            mediaIdadesMenor150 = (double) somaIdadesMenor150 / qtdAlturaMenor150;
        }

        double porcentagemOlhosAzuis = (qtdOlhosAzuis / 6.0) * 100;

        
        System.out.println("==========================================");
        System.out.println("Quantidade de pessoas com idade > 50 e peso < 60 kg: " + qtdMais50Menos60kg);
        System.out.printf("Média das idades das pessoas com altura < 1,50 m: %.2f anos%n", mediaIdadesMenor150);
        System.out.printf("Porcentagem de pessoas com olhos azuis: %.1f%%%n", porcentagemOlhosAzuis);
        System.out.println("Quantidade de pessoas ruivas que não possuem olhos azuis: " + qtdRuivosNaoAzuis);
        System.out.println("==========================================");

        scanner.close();
    }
}