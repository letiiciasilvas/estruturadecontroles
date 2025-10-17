import java.util.Scanner;

public class Exercicio10SomaParesEPrimos {

    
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

        int somaPares = 0;
        int somaPrimos = 0;

        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o " + i + "º número: ");
            int numero = scanner.nextInt();

           
            if (numero % 2 == 0) {
                somaPares += numero;
            }

           
            if (ehPrimo(numero)) {
                somaPrimos += numero;
            }
        }

        
        System.out.println("==========================================");
        System.out.println("Soma dos números pares: " + somaPares);
        System.out.println("Soma dos números primos: " + somaPrimos);
        System.out.println("==========================================");

        scanner.close();
    }
}