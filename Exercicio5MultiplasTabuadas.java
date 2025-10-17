public class Exercicio5MultiplasTabuadas {
    public static void main(String[] args) {

        
        for (int numero = 1; numero <= 10; numero++) {
            System.out.println("\nTabuada do " + numero + ":");

            
            for (int i = 0; i <= 10; i++) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }
        }
    }
}