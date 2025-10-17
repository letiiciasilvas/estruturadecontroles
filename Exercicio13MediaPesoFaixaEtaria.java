import java.util.Scanner;

public class Exercicio13MediaPesoFaixaEtaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidadePessoas = 15;

        
        double soma1a10 = 0, soma11a20 = 0, soma21a30 = 0, soma31mais = 0;
        int cont1a10 = 0, cont11a20 = 0, cont21a30 = 0, cont31mais = 0;

        
        for (int i = 1; i <= quantidadePessoas; i++) {
            System.out.println("\nPessoa " + i + ":");

            System.out.print("Digite a idade: ");
            int idade = scanner.nextInt();

            System.out.print("Digite o peso: ");
            double peso = scanner.nextDouble();

            if (idade >= 1 && idade <= 10) {
                soma1a10 += peso;
                cont1a10++;
            } else if (idade >= 11 && idade <= 20) {
                soma11a20 += peso;
                cont11a20++;
            } else if (idade >= 21 && idade <= 30) {
                soma21a30 += peso;
                cont21a30++;
            } else if (idade > 30) {
                soma31mais += peso;
                cont31mais++;
            }
        }

        
        double media1a10 = (cont1a10 > 0) ? soma1a10 / cont1a10 : 0;
        double media11a20 = (cont11a20 > 0) ? soma11a20 / cont11a20 : 0;
        double media21a30 = (cont21a30 > 0) ? soma21a30 / cont21a30 : 0;
        double media31mais = (cont31mais > 0) ? soma31mais / cont31mais : 0;

        
        System.out.println("\n===== MÉDIA DE PESO POR FAIXA ETÁRIA =====");
        System.out.println("De 1 a 10 anos: " + media1a10 + " kg");
        System.out.println("De 11 a 20 anos: " + media11a20 + " kg");
        System.out.println("De 21 a 30 anos: " + media21a30 + " kg");
        System.out.println("Acima de 31 anos: " + media31mais + " kg");

        scanner.close();
    }
}