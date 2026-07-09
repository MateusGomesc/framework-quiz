package appQuizConhecimentosGerais.programacao;

import framework.core.*;
import framework.log.ConsoleLog;
import framework.log.FileLog;
import framework.log.LoggerSubject;

public class QuizConhecimentosGerais extends QuizTemplate {
    public QuizConhecimentosGerais(){
        PontuacaoStrategy ps = new PontuacaoClassica();
        LoggerSubject logger = new LoggerSubject();
        logger.adicionarLog(new FileLog());
        logger.adicionarLog(new ConsoleLog());
        super(ps, logger);
    }

    @Override
    protected void criaPerguntas() {
        Pergunta p1 = FactoryPergunta.create("Qual é o maior país do mundo em extensão territorial?");
        p1.adicionarAlternativa("Canadá", false);
        p1.adicionarAlternativa("Rússia", true);
        p1.adicionarAlternativa("Estados Unidos", false);

        Pergunta p2 = FactoryPergunta.create("Qual é o planeta do Sistema Solar mais próximo do Sol?");
        p2.adicionarAlternativa("Mercúrio", true);
        p2.adicionarAlternativa("Vênus", false);
        p2.adicionarAlternativa("Marte", false);

        Pergunta p3 = FactoryPergunta.create("Qual é o maior órgão do corpo humano?");
        p3.adicionarAlternativa("fígado", false);
        p3.adicionarAlternativa("intestino grosso", false);
        p3.adicionarAlternativa("pele", true);

        super.addPergunta(p1);
        super.addPergunta(p2);
        super.addPergunta(p3);
    }
}
