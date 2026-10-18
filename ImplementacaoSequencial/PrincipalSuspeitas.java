import java.util.List;

public class PrincipalSuspeitas {

    public static void main(String[] args) {
        int quantidadeTransacoes = 1_000_000;

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente...");
        List<Transacao> listaTransacoes = GeradorTransacoesSuspeitas.gerar(quantidadeTransacoes, 42L);

        System.out.println("Iniciando detecção sequencial de transações suspeitas...");
        DeteccaoSuspeitaSequencial deteccao = new DeteccaoSuspeitaSequencial();

        long tempoInicio = System.currentTimeMillis();
        ResultadoSuspeitas resultado = deteccao.detectar(listaTransacoes);
        long tempoFim = System.currentTimeMillis();

        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento sequencial: " + tempoDecorridoMs + " ms");
    }
}
