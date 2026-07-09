package appQuizConhecimentosGerais.programacao;

import framework.core.ContextoResposta;
import framework.core.PontuacaoStrategy;

public class PontuacaoClassica implements PontuacaoStrategy {
    @Override
    public double pontuar(ContextoResposta contextoResposta) {
        if(contextoResposta.getAcertou()){
            return 10.00;
        }
        return 0;
    }
}
