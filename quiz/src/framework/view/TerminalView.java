package framework.view;

import framework.core.Alternativa;
import framework.core.Pergunta;
import framework.core.QuizTemplate;

import java.util.Scanner;
import java.util.UUID;

public class TerminalView implements QuizView{
    private Scanner scanner;
    private QuizTemplate quizTemplate;

    public TerminalView(QuizTemplate quizTemplate){
        this.scanner = new Scanner(System.in);
        this.quizTemplate = quizTemplate;
    }

    @Override
    public void exibirPergunta(Pergunta pergunta) {
        long inicio = System.nanoTime();

        System.out.println("\n" + pergunta.getEnunciado());

        for(Alternativa a : pergunta.getAlternativas()){
            System.out.println(a.getId() + " - " + a.getTexto());
        }

        System.out.print("\nSua resposta: ");
        int idResposta = scanner.nextInt();

        long fim = System.nanoTime();
        double tempoGasto = (fim - inicio) / 1000000.0;

        this.quizTemplate.processarResposta(idResposta, tempoGasto);
    }

    @Override
    public void exibirResultadoFinal(int acertos, int erros, double pontos) {
        System.out.println("\n-----------------------------------------------\n");
        System.out.println("   Acertos: " + acertos + "  Erros: " + erros);
        System.out.printf("   Pontos obtidos: %.2f", pontos);
        System.out.println("\n-----------------------------------------------\n");
    }
}
