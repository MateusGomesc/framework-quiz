package appQuizConhecimentosGerais.programacao;

import framework.core.*;
import framework.log.ConsoleLog;
import framework.log.FileLog;
import framework.log.LoggerSubject;

public class QuizProgramacao extends QuizTemplate {
    public QuizProgramacao(){
        PontuacaoStrategy ps = new PontuacaoClassica();
        LoggerSubject logger = new LoggerSubject();
        logger.adicionarLog(new FileLog());
        logger.adicionarLog(new ConsoleLog());
        super(ps, logger);
    }

    @Override
    protected void criaPerguntas() {
        Pergunta p1 = FactoryPergunta.create("O que é usado em programação para armazenar um valor na memória do computador?");
        p1.adicionarAlternativa("Uma variável", true);
        p1.adicionarAlternativa("Um comentário", false);
        p1.adicionarAlternativa("Um loop", false);

        Pergunta p2 = FactoryPergunta.create("Qual das alternativas abaixo representa uma estrutura de repetição (loop)?");
        p2.adicionarAlternativa("if", false);
        p2.adicionarAlternativa("while", true);
        p2.adicionarAlternativa("class", false);

        Pergunta p3 = FactoryPergunta.create("Se uma condição 'if' for falsa, qual comando é usado para executar um bloco alternativo?");
        p3.adicionarAlternativa("break", false);
        p3.adicionarAlternativa("return", false);
        p3.adicionarAlternativa("else", true);

        Pergunta p4 = FactoryPergunta.create("O que o comando 'print' ou 'System.out.println' faz no programa?");
        p4.adicionarAlternativa("Apaga todo o código escrito", false);
        p4.adicionarAlternativa("Exibe uma mensagem na tela do terminal", true);
        p4.adicionarAlternativa("Fecha a janela do aplicativo", false);

        super.addPergunta(p1);
        super.addPergunta(p2);
        super.addPergunta(p3);
    }
}
