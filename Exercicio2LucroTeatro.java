public class Exercicio2LucroTeatro {
    
    public static void main(String[] args) {
        double preco = 5.0;         
        double despesa = 200.0;     
        int ingressos = 120;         
        double desconto = 0.5;      
        int aumento = 26;            
        double lucroMaximo = 0.0;
        double melhorPreco = 0.0;
        int melhorQtd = 0;

        System.out.println("Preço\tIngressos\tLucro");
        System.out.println("----------------------------------");

        for (double p = 5.0; p >= 1.0; p -= desconto){
            int qtd = ingressos + (int)(((preco - p) / desconto)* aumento);
            double lucro = (p * qtd) - despesa;

            System.out.printf("R$ %.2f\t%10d\tR$ %.2f%n", p, qtd, lucro);

            if (lucro > lucroMaximo){
                lucroMaximo = lucro;
                melhorPreco = p;
                melhorQtd = qtd;
            }
        
            System.out.println("----------------------------------");
            System.out.printf("Lucro máximo: R$ %.2f%n", lucroMaximo);
            System.out.printf("Melhor preço: R$ %.2f%n", melhorPreco);
            System.out.printf("Ingressos vendidos: %d%n", melhorQtd);
        }

    }
}
