import java.util.List;

public class Principal {

    public static void main(String[] args) {
        int quantidadeTransacoes = 1_000_000;
        int numeroThreads = 4;

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente...");
        List<Transacao> listaTransacoes = GeradorTransacoes.gerar(quantidadeTransacoes);

        System.out.println("Iniciando processamento com ExecutorService (" + numeroThreads + " threads)...");
        ContagemExecutorService contagem = new ContagemExecutorService();

        long tempoInicio = System.currentTimeMillis();
        Resultado resultado = contagem.calcularSoma(listaTransacoes, numeroThreads);
        long tempoFim = System.currentTimeMillis();

        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento com ExecutorService: " + tempoDecorridoMs + " ms");
    }
}
