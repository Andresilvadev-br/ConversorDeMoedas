import java.util.Scanner;

public class ConversorMoedas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Conversor de Moedas ===");
        System.out.println("Escolha a moeda de origem:");
        System.out.println("1 - Real (BRL)");
        System.out.println("2 - Dólar (USD)");
        System.out.println("3 - Euro (EUR)");
        int moedaOrigem = scanner.nextInt();

        System.out.println("Escolha a moeda de destino:");
        System.out.println("1 - Real (BRL)");
        System.out.println("2 - Dólar (USD)");
        System.out.println("3 - Euro (EUR)");
        int moedaDestino = scanner.nextInt();

        System.out.print("Digite o valor a ser convertido: ");
        double valor = scanner.nextDouble();

        double resultado = converter(moedaOrigem, moedaDestino, valor);

        if (resultado >= 0) {
            System.out.printf("Valor convertido: %.2f\n", resultado);
        } else {
            System.out.println("Conversão inválida.");
        }

        scanner.close();
    }

    // Conversão baseada em taxas fixas (exemplo)
    public static double converter(int origem, int destino, double valor) {
        // Taxas fixas - valores aproximados
        double BRL_USD = 0.20;  // 1 BRL = 0.20 USD
        double BRL_EUR = 0.18;  // 1 BRL = 0.18 EUR
        double USD_BRL = 5.0;   // 1 USD = 5 BRL
        double USD_EUR = 0.90;  // 1 USD = 0.90 EUR
        double EUR_BRL = 5.5;   // 1 EUR = 5.5 BRL
        double EUR_USD = 1.1;   // 1 EUR = 1.1 USD

        if (origem == destino) {
            return valor; // mesma moeda, retorna valor
        }

        // BRL -> USD
        if (origem == 1 && destino == 2) return valor * BRL_USD;

        // BRL -> EUR
        if (origem == 1 && destino == 3) return valor * BRL_EUR;

        // USD -> BRL
        if (origem == 2 && destino == 1) return valor * USD_BRL;

        // USD -> EUR
        if (origem == 2 && destino == 3) return valor * USD_EUR;

        // EUR -> BRL
        if (origem == 3 && destino == 1) return valor * EUR_BRL;

        // EUR -> USD
        if (origem == 3 && destino == 2) return valor * EUR_USD;

        // Se chegou aqui, conversão inválida
        return -1;
    }
}
