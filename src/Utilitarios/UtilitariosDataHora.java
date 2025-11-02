package Utilitarios;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

    public class UtilitariosDataHora {

        public static String formatarData(LocalDate data) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return data.format(formatter);
        }

        public static String formatarDataHora(LocalDateTime dataHora) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
            return dataHora.format(formatter);
        }


        public static long diferencaEmDias(LocalDate dataInicial, LocalDate dataFinal) {
            return ChronoUnit.DAYS.between(dataInicial, dataFinal);
        }


        public static long diferencaEmMeses(LocalDate dataInicial, LocalDate dataFinal) {
            return ChronoUnit.MONTHS.between(dataInicial, dataFinal);
        }

        public static long diferencaEmAnos(LocalDate dataInicial, LocalDate dataFinal) {
            return ChronoUnit.YEARS.between(dataInicial, dataFinal);
        }

        public static boolean ehAnoBissexto(int ano) {
            return LocalDate.of(ano, 1, 1).isLeapYear();
        }

        public static long diasAteFimDoAno(LocalDate data) {
            LocalDate fimDoAno = LocalDate.of(data.getYear(), 12, 31);
            return ChronoUnit.DAYS.between(data, fimDoAno);
        }

        public static String dataAtualFormatada() {
            return formatarData(LocalDate.now());
        }

        public static String dataHoraAtualFormatada() {
            return formatarDataHora(LocalDateTime.now());
        }

    }
