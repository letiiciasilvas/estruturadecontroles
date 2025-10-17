import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade;
        int somaIdades = 0;
        int contador = 0;

       
        System.out.println("Digite as idades. Para finalizar, digite 0.");

        try {
            
            while (true) {
                System.out.print("Idade: ");
                idade = scanner.nextInt();

                if (idade == 0) {
                    break; 
                }

                somaIdades += idade;
                contador++;
            }

            
            System.out.println("\n--- Resultados ---");
            if (contador > 0) {
                double media = (double) somaIdades / contador;
                System.out.printf("Total de idades lidas: %d%n", contador);
                System.out.printf("Média das idades: %.2f%n", media);
            } else {
                System.out.println("Nenhuma idade válida foi digitada.");
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite um número inteiro.");
        } finally {
            scanner.close(); 
            
        }
    }
}