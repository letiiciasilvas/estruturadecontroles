import java.util.Scanner;

public class Exercicio14PesquisaCinema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int quantidadePessoas = 15;
        int somaIdadeOtimo = 0, contOtimo = 0;
        int contRegular = 0;
        int contBom = 0;

        
        for (int i = 1; i <= quantidadePessoas; i++) {
            System.out.println("\nEspectador " + i + ":");

            System.out.print("Digite a idade: ");
            int idade = scanner.nextInt();

            System.out.print("Digite a opinião (3=ótimo, 2=bom, 1=regular): ");
            int opiniao = scanner.nextInt();

            
            if (opiniao == 3) { // Ótimo
                somaIdadeOtimo += idade;
                contOtimo++;
            } else if (opiniao == 2) { // Bom
                contBom++;
            } else if (opiniao == 1) { // Regular
                contRegular++;
            } else {
                System.out.println("Opinião inválida! Use apenas 1, 2 ou 3.");
                i--; // repete a iteração
            }
        }

      
        double mediaIdadeOtimo = (contOtimo > 0) ? (double) somaIdadeOtimo / contOtimo : 0;
        double percentualBom = ((double) contBom / quantidadePessoas) * 100;

        
        System.out.println("\n===== RESULTADOS DA PESQUISA =====");
        System.out.println("Média das idades das pessoas que responderam 'ótimo': " + mediaIdadeOtimo);
        System.out.println("Quantidade de pessoas que responderam 'regular': " + contRegular);
        System.out.println("Porcentagem de pessoas que responderam 'bom': " + percentualBom + "%");

        scanner.close();
    }
}
