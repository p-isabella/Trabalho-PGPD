import java.util.List;

public class PrincipalSuspeitas {

    public static void main(String[] args) {
        int quantidadeTransacoes = 1_000_000;
        int numeroThreads = 4;

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente");
        List<Transacao> listaTransacoes = GeradorTransacoesSuspeitas.gerar(quantidadeTransacoes, 42L);

        System.out.println("Iniciando detecção com ExecutorService (" + numeroThreads + " threads)");
        DeteccaoSuspeitaExecutorService deteccao = new DeteccaoSuspeitaExecutorService();

        long tempoInicio = System.currentTimeMillis();
        ResultadoSuspeitas resultado = deteccao.detectar(listaTransacoes, numeroThreads);
        long tempoFim = System.currentTimeMillis();

        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento com ExecutorService: " + tempoDecorridoMs + " ms");
    }
}
