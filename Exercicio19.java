import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String tipoAcao; 
        double precoCompra;
        double precoVenda;
        
        double lucroTotal = 0;
        int contadorLucroMaior1000 = 0;
        int contadorLucroMenor200 = 0;
        
       
        System.out.println("Digite os dados. Para finalizar, digite o tipo de ação 'F'.");

        try {
            while (true) {
                System.out.print("Tipo de ação (C/V/F para finalizar): ");
                tipoAcao = scanner.next().toUpperCase();

                if (tipoAcao.equals("F")) {
                    break; 
                }

                if (tipoAcao.equals("C") || tipoAcao.equals("V")) {
                    System.out.print("Preço de Compra: ");
                    precoCompra = scanner.nextDouble();
                    
                    System.out.print("Preço de Venda: ");
                    precoVenda = scanner.nextDouble();
                    
                    double lucro = precoVenda - precoCompra;
                    lucroTotal += lucro;
                    
                    
                    if (lucro > 1000.0) {
                        contadorLucroMaior1000++;
                    }
                    if (lucro < 200.0) {
                        contadorLucroMenor200++;
                    }
                    
                    System.out.printf("Lucro desta ação: R$%.2f%n", lucro);

                } else {
                    System.out.println("Tipo de ação inválido. Use C (Compra), V (Venda) ou F (Finalizar).");
                }
            }
            
           
            System.out.println("\n--- Resultados ---");
            System.out.printf("Lucro total: R$%.2f%n", lucroTotal);
            System.out.printf("Quantidade de ações com lucro > R$1000: %d%n", contadorLucroMaior1000);
            System.out.printf("Quantidade de ações com lucro < R$200: %d%n", contadorLucroMenor200);
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Verifique se digitou números nos preços.");
        } finally {
            scanner.close(); 
            
        }
    }
}