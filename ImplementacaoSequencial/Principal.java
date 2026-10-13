import java.util.List;

public class Principal {

    public static void main(String[] args) {
        int quantidadeTransacoes = 1_000_000;

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente...");
        List<Transacao> listaTransacoes = GeradorTransacoes.gerar(quantidadeTransacoes);

        System.out.println("Iniciando processamento sequencial...");
        ContagemSequencial contagem = new ContagemSequencial();

        long tempoInicio = System.currentTimeMillis();
        Resultado resultado = contagem.calcularSoma(listaTransacoes);
        long tempoFim = System.currentTimeMillis();

        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento sequencial: " + tempoDecorridoMs + " ms");
    }
}
