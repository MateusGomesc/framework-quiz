package framework.core;

import java.util.UUID;

public class Alternativa {
    private int id;
    private String texto;
    private boolean correta;

    public Alternativa(int id, String texto, boolean correta){
        this.id = id;
        this.texto = texto;
        this.correta = correta;
    }

    public int getId(){
        return this.id;
    }

    public String getTexto(){
        return this.texto;
    }

    public boolean isCorreta(){
        return this.correta;
    }
}
