import java.util.Scanner;

public class CalculadoraDesconto {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);

        System.out.println("=== Sistema de Vendas ===");
        System.out.print("Digite o valor total da compra (R$): ");
        
        double valorTotal = leitor.nextDouble();

        double valorFinal;

        // Lógica
        if (valorTotal > 100.00) {
            valorFinal = valorTotal * 0.90; // Aplica 10% de desconto
            System.out.println("Parabéns! Você ganhou 10% de desconto.");
        } else {
            valorFinal = valorTotal; // Sem desconto
            System.out.println("Compras até R$ 100,00 não possuem desconto.");
        }

        System.out.printf("Valor a pagar: R$ %.2f%n", valorFinal);
        System.out.println("=========================");

        leitor.close();
    }
}