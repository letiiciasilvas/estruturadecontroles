import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int codigoCliente;
        int tipoInvestimento;
        double valorInvestido;
        
        double totalInvestido = 0;
        double totalJuros = 0;
        
        System.out.println("--- Exercício 25: Investimentos e Rendimento ---");
        System.out.println("Taxas: 1. Poupança (1.5%), 2. Plus (2%), 3. Renda Fixa (4%). Finalize com código <= 0.");

        try {
            while (true) {
                System.out.print("\nCódigo do Cliente (ou <= 0 para finalizar): ");
                
                if (!scanner.hasNextInt()) {
                    System.out.println("Entrada inválida para o Código do Cliente. Finalizando...");
                    break;
                }
                
                codigoCliente = scanner.nextInt();

                if (codigoCliente <= 0) {
                    break; 
                }
                
                System.out.println("Tipo de Investimento:");
                System.out.println("1 - Poupança (1.5%)");
                System.out.println("2 - Plus (2%)");
                System.out.println("3 - Renda Fixa (4%)");
                System.out.print("Escolha o código do investimento: ");
                tipoInvestimento = scanner.nextInt();
                
                System.out.print("Valor investido: R$");
                valorInvestido = scanner.nextDouble();
                
                double taxaMensal;
                
                
                switch (tipoInvestimento) {
                    case 1:
                        taxaMensal = 0.015; 
                        break;
                    case 2:
                        taxaMensal = 0.02; 
                        break;
                    case 3:
                        taxaMensal = 0.04; 
                        break;
                    default:
                        System.out.println("Tipo de investimento inválido. Cliente ignorado.");
                        continue; 
                }
                
                double rendimentoMensal = valorInvestido * taxaMensal;
                totalInvestido += valorInvestido;
                totalJuros += rendimentoMensal;
                
                
                System.out.printf("Rendimento Mensal para o Cliente %d: R$%.2f%n", codigoCliente, rendimentoMensal);
            }
            
           
            System.out.println("\n--- Totais Finais ---");
            System.out.printf("Total Investido: R$%.2f%n", totalInvestido);
            System.out.printf("Total de Juros (Rendimento Mensal Acumulado): R$%.2f%n", totalJuros);
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Verifique se digitou números nos campos de código e valor.");
        } finally {
            scanner.close(); 
        }
    }
}
