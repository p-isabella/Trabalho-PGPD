import java.util.List;

public class PrincipalSuspeitas {

    public static void main(String[] args) {
        int quantidadeTransacoes = 1_000_000;
        int numeroThreads = 8;

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente");
        List<Transacao> listaTransacoes = GeradorTransacoesSuspeitas.gerar(quantidadeTransacoes, 42L);

        System.out.println("Iniciando detecção concorrente sem executor com " + numeroThreads + " threads");
        DeteccaoSuspeitaConcorrente deteccao = new DeteccaoSuspeitaConcorrente();

        long tempoInicio = System.currentTimeMillis();
        ResultadoSuspeitas resultado = deteccao.detectar(listaTransacoes, numeroThreads);
        long tempoFim = System.currentTimeMillis();

        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento (" + numeroThreads + " threads): " + tempoDecorridoMs + " ms");
    }
}
