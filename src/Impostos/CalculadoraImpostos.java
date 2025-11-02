package Impostos;

public class CalculadoraImpostos {

        public static final double ALIQUOTA_IRRF = 0.11;

        public static final double ALIQUOTA_ICMS = 0.18;

        public static final double ALIQUOTA_ISS = 0.05;

        public static double calcularIRRF(double valorBase) {
            return valorBase * ALIQUOTA_IRRF;
        }


        public static double calcularICMS(double valorBase) {
            return valorBase * ALIQUOTA_ICMS;
        }


        public static double calcularISS(double valorBase) {
            return valorBase * ALIQUOTA_ISS;
        }

        public static void exibirResumo(double valorBase) {
            System.out.println("Valor base: R$ " + valorBase);
            System.out.println("IRRF: R$ " + calcularIRRF(valorBase));
            System.out.println("ICMS: R$ " + calcularICMS(valorBase));
            System.out.println("ISS: R$ " + calcularISS(valorBase));
            System.out.println("-----------------------------");
        }

}
