package framework.view;

import framework.core.Alternativa;
import framework.core.Pergunta;
import framework.core.QuizTemplate;

import javax.swing.*;
import java.awt.*;

public class SwingView extends JFrame implements QuizView{
    private QuizTemplate quizTemplate;
    private JLabel labelEnunciado;
    private JPanel painelAlternativas;
    private long inicio;

    public SwingView(QuizTemplate quizTemplate, String title){
        this.quizTemplate = quizTemplate;
        this.inicializarInterface(title);
    }

    public void inicializarInterface(String title){
        setTitle(title);
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        labelEnunciado = new JLabel("Carregando pergunta...", SwingConstants.CENTER);
        labelEnunciado.setFont(new Font("Arial", Font.BOLD, 16));
        add(labelEnunciado, BorderLayout.NORTH);

        painelAlternativas = new JPanel();
        painelAlternativas.setLayout(new GridLayout(0, 1, 5, 5));
        add(painelAlternativas, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void exibirPergunta(Pergunta pergunta) {
        labelEnunciado.setText("<html><body style='width: 450px; text-align: center;'>" + pergunta.getEnunciado() + "</body></html>");

        painelAlternativas.removeAll();

        for (Alternativa alt : pergunta.getAlternativas()) {
            JButton botaoAlt = new JButton("[" + alt.getId() + "] " + alt.getTexto());
            botaoAlt.setFont(new Font("Arial", Font.PLAIN, 14));
            botaoAlt.setHorizontalAlignment(SwingConstants.LEFT);

            botaoAlt.addActionListener(e -> {
                botaoAlt.setEnabled(false);
                long fim = System.nanoTime();
                double tempoGasto = (fim - inicio) / 1000000.0;

                quizTemplate.processarResposta(alt.getId(), tempoGasto);
            });

            painelAlternativas.add(botaoAlt);
        }

        painelAlternativas.revalidate();
        painelAlternativas.repaint();
        this.inicio = System.nanoTime();
    }

    @Override
    public void exibirResultadoFinal(int acertos, int erros, double pontos) {
        labelEnunciado.setText("Quiz Finalizado!");
        painelAlternativas.removeAll();

        JPanel painelResultado = new JPanel();
        painelResultado.setLayout(new BoxLayout(painelResultado, BoxLayout.Y_AXIS));
        painelResultado.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JLabel lblPontuacao = new JLabel(String.format("<html><body style='width: 380px; text-align: center;'>Pontuação: %d de %d acertos<br/>Pontos: %.2f</body><html/>", acertos, erros + acertos, pontos));
        JButton btnFechar = new JButton("Fechar Aplicação");

        lblPontuacao.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnFechar.setAlignmentX(Component.CENTER_ALIGNMENT);

        lblPontuacao.setFont(new Font("Arial", Font.PLAIN, 16));

        btnFechar.addActionListener(e -> System.exit(0));

        painelResultado.add(lblPontuacao);
        painelResultado.add(Box.createRigidArea(new Dimension(0, 15)));
        painelResultado.add(btnFechar);

        painelAlternativas.add(painelResultado);

        painelAlternativas.revalidate();
        painelAlternativas.repaint();
    }
}
