import java.util.List;

public class Main {
    public static void main(String[] args) {
        int quantidadeRegistros = 10_000_000;
        int numeroThreads = Runtime.getRuntime().availableProcessors();

        System.out.println("Gerando transações...");
        List<Transacao> transacoes = GeradorTransacoes.gerar(quantidadeRegistros);

        System.out.println("Iniciando Contagem com Afinidade de Processador...");
        ContagemAffinity contagem = new ContagemAffinity();

        long inicio = System.currentTimeMillis();
        Resultado resultado = contagem.calcularSoma(transacoes, numeroThreads);
        long fim = System.currentTimeMillis();

        resultado.exibirValores();
        System.out.printf("Tempo de Execução (%d threads): %d ms%n", numeroThreads, (fim - inicio));
    }
}
