package appQuizFutebol.programacao;

import framework.core.ContextoResposta;
import framework.core.PontuacaoStrategy;

public class PontuacaoPorTempo implements PontuacaoStrategy {
    @Override
    public double pontuar(ContextoResposta contextoResposta) {
        if (!contextoResposta.getAcertou()) {
            return 0;
        }

        int pontuacaoBase = 100;
        int bonusMaximo = 100;

        double segundosGastos = contextoResposta.getTempoGasto() / 1000.0;
        int penalidadeTempo = (int) (segundosGastos * 10);
        int bonusFinal = Math.max(0, bonusMaximo - penalidadeTempo);

        return pontuacaoBase + bonusFinal;
    }
}
