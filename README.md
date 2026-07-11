# Relatório Técnico: Arquitetura e Implementação do Framework Quiz


## 1. Visão Geral do Sistema
O sistema consiste em um framework extensível para criação e execução de questionários interativos (quizzes), desenvolvido sob o paradigma de Orientação a Objetos. O motor do framework gerencia o fluxo de execução, controle de tempo, pontuação, geração automática de identificadores e o registro de métricas em tempo real, fornecendo suporte para múltiplas interfaces de usuário (Console e Interface Gráfica) de forma totalmente desacoplada.

## 2. Princípios de Projeto e Padrões Aplicados
O desenvolvimento do ecossistema baseou-se estritamente nas boas práticas de Engenharia de Software e nos princípios SOLID:

* **Padrão Strategy**
* **Padrão Observer**
* **Padrão Factory**
* **Padrão Template**

## 3. Modelo de Pontuação
O framework suporta dois modos computacionais para o cálculo do resultado final:

1.  **Métrica Linear:** Avaliação discreta direta onde cada acerto equivale a uma unidade inteira, limitando o teto de pontuação estritamente ao tamanho total do vetor de questões.
    
    $$\text{Pontos} = \text{Questões Acertadas}$$
    
2.  **Métrica Não-Linear por Tempo:** Aplicação de algoritmos de atenuação baseados em bônus de velocidade. O sistema atribui uma pontuação base fixa acrescida de um gradiente decrescente proporcional aos segundos decorridos na resposta. A função é limitada inferiormente por uma barreira zero, impedindo distorções ou pontuações negativas no sumário final renderizado na janela principal.
    
    $$\text{Pontos da Questão} = \text{Base} + \max(0, \text{Bônus} - \text{Penalidade})$$

## 4. Diagrama UML

<img src="uml-quiz.png" alt="Diagrama UML" ><img/>
