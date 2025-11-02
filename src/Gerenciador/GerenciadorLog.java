package Gerenciador;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GerenciadorLog {

        public static final int DESTINO_CONSOLE = 1;

        public static final int DESTINO_ARQUIVO = 2;

        private static final String CAMINHO_ARQUIVO = "logs.txt";

        private static int destinoLog = DESTINO_CONSOLE;

        private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");


        public static void configurarDestino(int destino) {
            destinoLog = destino;
        }

        public static void logInfo(String mensagem) {
            registrar("INFO", mensagem);
        }

        public static void logWarn(String mensagem) {
            registrar("WARN", mensagem);
        }

        public static void logError(String mensagem) {
            registrar("ERROR", mensagem);
        }

        private static void registrar(String nivel, String mensagem) {
            String dataHora = LocalDateTime.now().format(formatter);
            String log = "[" + dataHora + "] [" + nivel + "] " + mensagem;

            if (destinoLog == DESTINO_CONSOLE) {
                System.out.println(log);
            } else if (destinoLog == DESTINO_ARQUIVO) {
                try (FileWriter writer = new FileWriter(CAMINHO_ARQUIVO, true)) {
                    writer.write(log + System.lineSeparator());
                } catch (IOException e) {
                    System.err.println("Erro ao gravar log no arquivo: " + e.getMessage());
                }
            }
        }

}
