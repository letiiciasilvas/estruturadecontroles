import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int valor;
        
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        
        System.out.println("--- Exercício 24: Maior e Menor Positivo ---");
        System.out.println("Digite valores inteiros e positivos. Encerre com 0 ou negativos.");

        try {
            while (true) {
                System.out.print("Valor: ");
                
                if (!scanner.hasNextInt()) {
                    System.out.println("Entrada inválida! Digite um número inteiro.");
                    scanner.next();
                    continue;
                }
                
                valor = scanner.nextInt();

                if (valor <= 0) {
                    break; 
                }
                
                
                if (valor > maior) {
                    maior = valor;
                }
                
               
                if (valor < menor) {
                    menor = valor;
                }
            }
            
            
            System.out.println("\n--- Resultados ---");
            if (maior != Integer.MIN_VALUE) {
                System.out.printf("Maior valor inserido: %d%n", maior);
                System.out.printf("Menor valor inserido: %d%n", menor);
            } else {
                System.out.println("Nenhum valor inteiro e positivo foi inserido.");
            }
        } catch (Exception e) {
            System.out.println("Ocorreu um erro inesperado.");
        } finally {
            scanner.close(); 
        }
    }
}
