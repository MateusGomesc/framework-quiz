package appQuizConhecimentosGerais.programacao;

import appQuizFutebol.programacao.PontuacaoPorTempo;
import framework.core.*;
import framework.log.ConsoleLog;
import framework.log.FileLog;
import framework.log.LoggerSubject;

public class QuizFutebol extends QuizTemplate {
    public QuizFutebol(){
        PontuacaoStrategy ps = new PontuacaoPorTempo();
        LoggerSubject logger = new LoggerSubject();
        logger.adicionarLog(new FileLog());
        super(ps, logger);
    }

    @Override
    protected void criaPerguntas() {
        Pergunta p1 = FactoryPergunta.create("Quantos jogadores de cada time entram em campo no início de uma partida oficial de futebol?");
        p1.adicionarAlternativa("10 jogadores", false);
        p1.adicionarAlternativa("11 jogadores", true);
        p1.adicionarAlternativa("12 jogadores", false);
        p1.adicionarAlternativa("13 jogadores", false);

        Pergunta p2 = FactoryPergunta.create("Qual é o único jogador em campo que pode tocar a bola com as mãos de forma legal durante o jogo?");
        p2.adicionarAlternativa("O capitão do time", false);
        p2.adicionarAlternativa("O árbitro", false);
        p2.adicionarAlternativa("O goleiro", true);
        p2.adicionarAlternativa("O treinador", false);

        Pergunta p3 = FactoryPergunta.create("Quanto tempo dura cada tempo regulamentar de uma partida de futebol (sem contar os acréscimos)?");
        p3.adicionarAlternativa("45 minutos", true);
        p3.adicionarAlternativa("90 minutos", false);
        p3.adicionarAlternativa("60 minutos", false);
        p3.adicionarAlternativa("120 minutos", false);

        Pergunta p4 = FactoryPergunta.create("De quantos em quantos anos é realizada a Copa do Mundo de futebol masculino?");
        p4.adicionarAlternativa("De 2 em 2 anos", false);
        p4.adicionarAlternativa("De 4 em 4 anos", true);
        p4.adicionarAlternativa("De 5 em 5 anos", false);
        p4.adicionarAlternativa("De 8 em 8 anos", false);

        super.addPergunta(p1);
        super.addPergunta(p2);
        super.addPergunta(p3);
        super.addPergunta(p4);
    }
}
