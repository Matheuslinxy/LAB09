package Principal;
import Gerenciador.*;
public class Principal3 {

        public static void main(String[] args) {

            GerenciadorLog.configurarDestino(GerenciadorLog.DESTINO_CONSOLE);
            GerenciadorLog.logInfo("Sistema iniciado com sucesso.");
            GerenciadorLog.logWarn("Memória próxima do limite.");
            GerenciadorLog.logError("Falha ao conectar ao banco de dados.");

            // Exemplo 2: Log em arquivo
            GerenciadorLog.configurarDestino(GerenciadorLog.DESTINO_ARQUIVO);
            GerenciadorLog.logInfo("Usuário fez login.");
            GerenciadorLog.logWarn("Tentativa de acesso indevido detectada.");
            GerenciadorLog.logError("Erro crítico: falha de autenticação.");
        }

}
