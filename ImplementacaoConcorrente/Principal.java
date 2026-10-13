import java.util.List;

public class Principal {

    public static void main(String[] args) {
        int quantidadeTransacoes = 1_000_000;
        int numeroThreads = 8;

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente...");
        List<Transacao> listaTransacoes = GeradorTransacoes.gerar(quantidadeTransacoes);

        System.out.println("Iniciando processamento concorrente sem executor com " + numeroThreads + " threads...");
        ContagemConcorrente contagem = new ContagemConcorrente();

        long tempoInicio = System.currentTimeMillis();
        Resultado resultado = contagem.calcularSoma(listaTransacoes, numeroThreads);
        long tempoFim = System.currentTimeMillis();

        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento (" + numeroThreads + " threads): " + tempoDecorridoMs + " ms");
    }
}
