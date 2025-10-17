import java.util.Scanner;

public class Exercicio6TransacoesLoja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalAVista = 0;
        double totalAPrazo = 0;
        double valor;
        char codigo;

        
        for (int i = 1; i <= 15; i++) {
            System.out.print("Digite o código da transação " + i + " (V - à vista | P - a prazo): ");
            codigo = scanner.next().toUpperCase().charAt(0); 
            System.out.print("Digite o valor da transação: R$ ");
            valor = scanner.nextDouble();

            if (codigo == 'V') {
                totalAVista += valor;
            } else if (codigo == 'P') {
                totalAPrazo += valor;
            } else {
                System.out.println("Código inválido! Use apenas 'V' ou 'P'.");
                i--; 
            }
            System.out.println();
        }

        double totalGeral = totalAVista + totalAPrazo;
        double primeiraPrestacao = totalAPrazo / 3;

        System.out.println("==========================================");
        System.out.println("Valor total das compras à vista: R$ " + totalAVista);
        System.out.println("Valor total das compras a prazo: R$ " + totalAPrazo);
        System.out.println("Valor total das compras efetuadas: R$ " + totalGeral);
        System.out.println("Valor da 1ª prestação das compras a prazo (em 3x): R$ " + primeiraPrestacao);
        System.out.println("==========================================");

        scanner.close();
    }
}