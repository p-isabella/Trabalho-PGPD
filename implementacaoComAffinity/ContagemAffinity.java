import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ContagemAffinity {

    public Resultado calcularSoma(List<Transacao> transacoes, int numeroThreads) {
        if (transacoes == null || transacoes.isEmpty()) {
            return new Resultado(0.0, 0, 0.0, 0.0, 0.0);
        }

        if (numeroThreads <= 0) {
            numeroThreads = 1;
        }

        int totalItens = transacoes.size();
        int tamanhoBloco = totalItens / numeroThreads;
        int nucleosDisponiveis = Runtime.getRuntime().availableProcessors();

        ExecutorService executor = Executors.newFixedThreadPool(numeroThreads);
        List<Future<Resultado>> futuros = new ArrayList<>();

        for (int i = 0; i < numeroThreads; i++) {
            int inicio = i * tamanhoBloco;
            int fim = (i == numeroThreads - 1) ? totalItens : (i + 1) * tamanhoBloco;
            int idNucleo = i % nucleosDisponiveis;

            TrabalhadorContagem trabalhador = new TrabalhadorContagem(transacoes, inicio, fim, idNucleo);
            futuros.add(executor.submit(trabalhador));
        }

        double somaTotal = 0.0;
        long quantidadeTotal = 0;
        double maximoValor = Double.NEGATIVE_INFINITY;
        double minimoValor = Double.POSITIVE_INFINITY;

        for (Future<Resultado> futuro : futuros) {
            try {
                Resultado parcial = futuro.get();
                if (parcial != null && parcial.getQuantidade() > 0) {
                    somaTotal += parcial.getSomaTotal();
                    quantidadeTotal += parcial.getQuantidade();

                    if (parcial.getMaximoValor() > maximoValor) {
                        maximoValor = parcial.getMaximoValor();
                    }
                    if (parcial.getMinimoValor() < minimoValor) {
                        minimoValor = parcial.getMinimoValor();
                    }
                }
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Erro ao obter resultado: " + e.getMessage());
            }
        }

        executor.shutdown();

        double mediaGlobal = quantidadeTotal > 0 ? (somaTotal / quantidadeTotal) : 0.0;
        return new Resultado(somaTotal, quantidadeTotal, maximoValor, minimoValor, mediaGlobal);
    }
}
