package framework.core;

public class ContextoResposta {
    private boolean acertou;
    private double tempoGasto;

    public ContextoResposta(boolean acertou, double tempoGasto){
        this.acertou = acertou;
        this.tempoGasto = tempoGasto;
    }

    protected void setAcertou(boolean acertou){
        this.acertou = acertou;
    }

    public boolean getAcertou(){
        return this.acertou;
    }

    protected void setTempoGasto(double tempoGasto){
        this.tempoGasto = tempoGasto;
    }

    public double getTempoGasto(){
        return this.tempoGasto;
    }
}
