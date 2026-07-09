package framework.core;

public class FactoryPergunta {
    public static Pergunta create(String enunciado){
        return new Pergunta(enunciado);
    }
}
