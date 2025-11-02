package Conversor;

public class ConversorMoeda {

        private static double taxaDolar = 5.70;

        private static double taxaEuro = 6.10;

        public static void atualizarTaxas(double novaTaxaDolar, double novaTaxaEuro) {
            taxaDolar = novaTaxaDolar;
            taxaEuro = novaTaxaEuro;
            System.out.println("Taxas atualizadas: Dólar = " + taxaDolar + ", Euro = " + taxaEuro);
        }

        public static double dolarParaEuro(double valorEmDolares) {
            double valorEmReais = dolarParaReal(valorEmDolares);
            return realParaEuro(valorEmReais);
        }

        public static double euroParaDolar(double valorEmEuros) {
            double valorEmReais = euroParaReal(valorEmEuros);
            return realParaDolar(valorEmReais);
        }


        public static double realParaDolar(double valorEmReais) {
            return valorEmReais / taxaDolar;
        }

        public static double dolarParaReal(double valorEmDolares) {
            return valorEmDolares * taxaDolar;
        }

        public static double realParaEuro(double valorEmReais) {
            return valorEmReais / taxaEuro;
        }

        public static double euroParaReal(double valorEmEuros) {
            return valorEmEuros * taxaEuro;
        }


}
