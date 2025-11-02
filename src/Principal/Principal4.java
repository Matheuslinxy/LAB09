package Principal;
import Utilitarios.*;

import java.time.LocalDate;

public class Principal4 {

        public static void main(String[] args) {
            LocalDate data1 = LocalDate.of(2023, 5, 10);
            LocalDate data2 = LocalDate.now();

            System.out.println("=== Testando Utilitários de Data e Hora ===");
            System.out.println("Data formatada: " + UtilitariosDataHora.formatarData(data1));
            System.out.println("Data e hora atuais: " + UtilitariosDataHora.dataHoraAtualFormatada());
            System.out.println("Diferença em dias: " + UtilitariosDataHora.diferencaEmDias(data1, data2));
            System.out.println("Diferença em meses: " + UtilitariosDataHora.diferencaEmMeses(data1, data2));
            System.out.println("Diferença em anos: " + UtilitariosDataHora.diferencaEmAnos(data1, data2));
            System.out.println("Ano 2024 é bissexto? " + UtilitariosDataHora.ehAnoBissexto(2024));
            System.out.println("Dias até o fim do ano: " + UtilitariosDataHora.diasAteFimDoAno(data2));
        }
}
