import java.util.Scanner;

public class Exercicio11FinanciamentoDeCarro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do valor do carro
        System.out.print("Digite o valor do carro: R$ ");
        double valorCarro = scanner.nextDouble();

        System.out.println("\n--- Tabela de Preços e Parcelamentos ---");

        
        double precoAVista = valorCarro * 0.8;
        System.out.printf("\nÀ VISTA (20%% de desconto): R$ %.2f\n", precoAVista);

        
        int[] parcelas = {6, 12, 18, 24, 30, 36, 42, 48, 54, 60};
        double[] acrescimos = {3, 6, 9, 12, 15, 18, 21, 24, 27, 30};

        System.out.println("\nParcelas\tAcréscimo\tPreço Final\t\tValor da Parcela");

        for (int i = 0; i < parcelas.length; i++) {
            double precoFinal = valorCarro * (1 + acrescimos[i] / 100);
            double valorParcela = precoFinal / parcelas[i];
            System.out.printf("%d\t\t\t%.0f%%\t\t\tR$ %.2f\t\tR$ %.2f\n",
                    parcelas[i], acrescimos[i], precoFinal, valorParcela);
        }

        scanner.close();
    }
}