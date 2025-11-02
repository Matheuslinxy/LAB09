package Principal;
import Impostos.*;
public class Principal2 {

        public static void main(String[] args) {
            double valorProduto = 1000.0;

            System.out.println("=== Cálculo de Impostos ===");
            System.out.println("Valor base: R$ " + valorProduto);
            System.out.println("IRRF: R$ " + CalculadoraImpostos.calcularIRRF(valorProduto));
            System.out.println("ICMS: R$ " + CalculadoraImpostos.calcularICMS(valorProduto));
            System.out.println("ISS: R$ " + CalculadoraImpostos.calcularISS(valorProduto));

            System.out.println("\nResumo completo:");
            CalculadoraImpostos.exibirResumo(valorProduto);
        }

}
