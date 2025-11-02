package Principal;

import Conversor.*;

public class Principal {
    public static void main(String[] args) {
        double valorReais = 1000.0;

        System.out.println("R$ " + valorReais + " em Dólar: $" + ConversorMoeda.realParaDolar(valorReais));
        System.out.println("R$ " + valorReais + " em Euro: €" + ConversorMoeda.realParaEuro(valorReais));

        // Atualizando as taxas
        ConversorMoeda.atualizarTaxas(5.50, 6.00);

        System.out.println("Após atualização das taxas:");
        System.out.println("R$ " + valorReais + " em Dólar: $" + ConversorMoeda.realParaDolar(valorReais));
        System.out.println("R$ " + valorReais + " em Euro: €" + ConversorMoeda.realParaEuro(valorReais));
    }
}
