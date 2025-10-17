import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int canal;
        int audiencia;
        double totalAudiencia = 0;
        int totalCasas = 0;
        
        
        System.out.println("Digite o número do canal (4, 5, 7, 12) e a audiência. Para finalizar, digite canal 0.");

        try {
            while (true) {
                System.out.print("Canal (4, 5, 7, 12 ou 0 para sair): ");
                canal = scanner.nextInt();

                if (canal == 0) {
                    break;
                }

                if (canal == 4 || canal == 5 || canal == 7 || canal == 12) {
                    System.out.print("Audiência (número de casas): ");
                    audiencia = scanner.nextInt();

                    totalAudiencia += audiencia;
                    totalCasas++;
                } else {
                    System.out.println("Canal inválido. Digite 4, 5, 7, 12 ou 0.");
                }
            }
            
            System.out.println("\n--- Resultados ---");
            if (totalCasas > 0) {
                double mediaAudiencia = totalAudiencia / totalCasas;
                System.out.printf("Média de audiência (média de casas por canal reportado): %.2f%n", mediaAudiencia);
            } else {
                System.out.println("Nenhum dado de audiência válido foi inserido.");
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite números.");
        } finally {
            scanner.close(); 
           
        }
    }
}