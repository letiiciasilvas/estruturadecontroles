import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade;
        double altura;
        
        double somaAlturas = 0;
        int contadorPessoas = 0;
        
        System.out.println("--- Exercício 22: Alturas de Pessoas com Mais de 50 Anos ---");
        System.out.println("Digite a idade e a altura. Para finalizar, digite idade <= 0.");

        try {
            while (true) {
                System.out.print("Idade: ");
                idade = scanner.nextInt();

                if (idade <= 0) {
                    break;
                }
                
                System.out.print("Altura (em metros): ");
                altura = scanner.nextDouble();
                
                
                if (idade > 50) {
                    somaAlturas += altura;
                    contadorPessoas++;
                }
            }
            
            
            System.out.println("\n--- Resultados ---");
            if (contadorPessoas > 0) {
                double mediaAltura = somaAlturas / contadorPessoas;
                System.out.printf("Quantidade de pessoas com mais de 50 anos: %d%n", contadorPessoas);
                System.out.printf("Média das alturas dessas pessoas: %.2f m%n", mediaAltura);
            } else {
                System.out.println("Nenhuma pessoa com mais de 50 anos foi registrada.");
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Entrada inválida. Por favor, digite números.");
        } finally {
            scanner.close(); 
           
        }
    }
}