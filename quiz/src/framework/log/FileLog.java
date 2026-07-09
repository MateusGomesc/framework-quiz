package framework.log;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileLog implements LogObserver {
    private final String logPath = "logs.txt";
    private BufferedWriter writer;

    public FileLog() {
        try {
            this.writer = new BufferedWriter(new FileWriter(logPath, true));
        } catch (IOException e) {
            System.err.println("Falha crítica ao inicializar o arquivo de log: " + e.getMessage());
        }
    }

    @Override
    public void registrar(StatusLog status, String msg) {
        if (this.writer == null) return;

        try {
            String mensagem = "[" + status + "] " + msg;
            this.writer.write(mensagem);
            this.writer.newLine();
            this.writer.flush();

        } catch (IOException e) {
            System.err.println("Falha ao escrever no arquivo de log: " + e.getMessage());
            this.fechar();
        }
    }

    public void fechar() {
        if (this.writer != null) {
            try {
                this.writer.close();
            } catch (IOException e) {
                System.err.println("Erro ao fechar o writer de log: " + e.getMessage());
            }
        }
    }
}