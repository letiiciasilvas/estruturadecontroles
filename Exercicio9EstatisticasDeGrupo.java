import java.util.Scanner;

public class Exercicio9EstatisticasDeGrupo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int somaIdades = 0;
        int qtdPesoMaior90AlturaMenor150 = 0;
        int qtdEntre10e30AlturaMaior190 = 0;
        int qtdAlturaMaior190 = 0;

        
        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i + ":");

            System.out.print("Idade: ");
            int idade = scanner.nextInt();

            System.out.print("Peso (kg): ");
            double peso = scanner.nextDouble();

            System.out.print("Altura (m): ");
            double altura = scanner.nextDouble();

            System.out.println();

            
           
            if (peso > 90 && altura < 1.50) {
                qtdPesoMaior90AlturaMenor150++;
            }

            
            if (altura > 1.90) {
                qtdAlturaMaior190++;
              
                if (idade >= 10 && idade <= 30) {
                    qtdEntre10e30AlturaMaior190++;
                }
            }
        }

        
        double mediaIdades = somaIdades / 10.0;

        double porcentagemEntre10e30Mais190 = 0;
        if (qtdAlturaMaior190 > 0) {
            porcentagemEntre10e30Mais190 = (qtdEntre10e30AlturaMaior190 / (double) qtdAlturaMaior190) * 100;
        }

        
        System.out.println("==========================================");
        System.out.printf("Média das idades das 10 pessoas: %.2f anos%n", mediaIdades);
        System.out.println("Quantidade de pessoas com peso > 90 kg e altura < 1,50 m: " + qtdPesoMaior90AlturaMenor150);
        System.out.printf("Porcentagem de pessoas com idade entre 10 e 30 anos entre as que medem mais de 1,90 m: %.1f%%%n", porcentagemEntre10e30Mais190);
        System.out.println("==========================================");

        scanner.close();
    }
}