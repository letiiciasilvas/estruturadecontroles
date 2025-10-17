import java.util.Scanner;

public class Exercicio12ContagemNumerosPrimos {

    
    public static boolean ehPrimo(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int contadorPrimos = 0;

        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número inteiro: ");
            int numero = scanner.nextInt();

            if (ehPrimo(numero)) {
                contadorPrimos++;
            }
        }

        System.out.println("\nQuantidade de números primos digitados: " + contadorPrimos);

        scanner.close();
    }
}