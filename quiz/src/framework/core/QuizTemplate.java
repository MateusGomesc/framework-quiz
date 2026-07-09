package framework.core;

import framework.log.LoggerSubject;
import framework.log.StatusLog;
import framework.view.QuizView;

import java.util.ArrayList;

abstract public class QuizTemplate {
    private ArrayList<Pergunta> perguntas;
    private PontuacaoStrategy pontuacaoStrategy;
    private int acertos;
    private int erros;
    private double pontos;
    private int indicePerguntaAtual;
    private LoggerSubject loggerSubject;
    private QuizView view;

    public QuizTemplate(PontuacaoStrategy pontuacaoStrategy, LoggerSubject loggerSubject){
        this.perguntas = new ArrayList<Pergunta>();
        this.pontuacaoStrategy = pontuacaoStrategy;
        this.acertos = 0;
        this.erros = 0;
        this.pontos = 0.00;
        this.indicePerguntaAtual = 0;
        this.loggerSubject = loggerSubject;
        this.view = null;
    }

    protected abstract void criaPerguntas();

    public void addPergunta(Pergunta pergunta){
        this.perguntas.add(pergunta);
    }

    public void iniciar(){
        this.loggerSubject.notificarLog(StatusLog.INFO, "Iniciando o quiz");
        this.criaPerguntas();
        this.loggerSubject.notificarLog(StatusLog.INFO, "Perguntas do quiz criadas");
        view.exibirPergunta(this.perguntas.get(this.indicePerguntaAtual));
    }

    public void processarResposta(int idResposta, double tempoGasto){
        Pergunta perguntaAtual = this.perguntas.get(this.indicePerguntaAtual);

        perguntaAtual.getContextoResposta().setTempoGasto(tempoGasto);

        boolean acertou = false;
        for(Alternativa a : perguntaAtual.getAlternativas()){
            if(a.isCorreta() && a.getId() == idResposta){
                perguntaAtual.getContextoResposta().setAcertou(true);
                this.acertos++;
                acertou = true;
            }
        }

        if(!acertou){
            perguntaAtual.getContextoResposta().setAcertou(false);
            this.erros++;
        }

        this.pontos += this.pontuacaoStrategy.pontuar(perguntaAtual.getContextoResposta());

        this.loggerSubject.notificarLog(StatusLog.INFO, "Pergunta respondida com resposta " + (acertou ? "certa" : "errada"));
        this.loggerSubject.notificarLog(StatusLog.INFO, "Pontuacao atual do quiz: " + this.pontos);

        try{
            this.avancarProximaPergunta();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    public void avancarProximaPergunta() throws Exception {
        if(this.view == null) throw new Exception("View não foi passada para quiz template.");

        this.indicePerguntaAtual++;
        if(this.indicePerguntaAtual >= this.perguntas.size()){
            view.exibirResultadoFinal(acertos, erros, pontos);
            this.loggerSubject.notificarLog(StatusLog.INFO, "Quiz finalizado");
        } else {
            Pergunta perguntaAtual = this.perguntas.get(this.indicePerguntaAtual);
            this.loggerSubject.notificarLog(StatusLog.INFO, "Passando pergunta");
            view.exibirPergunta(perguntaAtual);
        }
    }

    public void setView(QuizView view){
        this.view = view;
    }
}
