package framework.core;

import java.util.ArrayList;
import java.util.UUID;

public class Pergunta {
    private String enunciado;
    private ArrayList<Alternativa> alternativas;
    private ContextoResposta contextoResposta;

    public Pergunta(String enunciado){
        this.enunciado = enunciado;
        this.alternativas = new ArrayList<Alternativa>();
        this.contextoResposta = new ContextoResposta(false, 0);
    }

    public void adicionarAlternativa(String texto, boolean correta){
        int proximoId = alternativas.size() + 1;
        this.alternativas.add(new Alternativa(proximoId, texto, correta));
    }

    public String getEnunciado(){
        return this.enunciado;
    }

    public ArrayList<Alternativa> getAlternativas(){
        return this.alternativas;
    }

    public ContextoResposta getContextoResposta(){
        return this.contextoResposta;
    }
}
