import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ContagemExecutorService {

    public Resultado calcularSoma(List<Transacao> transacoes, int numeroThreads) {
        if (transacoes == null || transacoes.isEmpty()) {
            return new Resultado(0.0, 0, 0.0, 0.0, 0.0);
        }

        if (numeroThreads <= 0) {
            numeroThreads = 1;
        }

        int totalItens = transacoes.size();
        int tamanhoBloco = totalItens / numeroThreads;

        ExecutorService executor = Executors.newFixedThreadPool(numeroThreads);
        List<Future<Resultado>> futuros = new ArrayList<>(numeroThreads);

        for (int i = 0; i < numeroThreads; i++) {
            int inicio = i * tamanhoBloco;
            int fim = (i == numeroThreads - 1) ? totalItens : (i + 1) * tamanhoBloco;

            TrabalhadorContagem tarefa = new TrabalhadorContagem(transacoes, inicio, fim);
            futuros.add(executor.submit(tarefa));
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
                Thread.currentThread().interrupt();
                System.err.println("Erro na execução da tarefa: " + e.getMessage());
            }
        }

        executor.shutdown();

        double mediaGlobal = quantidadeTotal > 0 ? (somaTotal / quantidadeTotal) : 0.0;

        return new Resultado(somaTotal, quantidadeTotal, maximoValor, minimoValor, mediaGlobal);
    }
}
