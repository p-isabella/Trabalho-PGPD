import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class DeteccaoSuspeitaExecutorAfinidade {

    private final int[] cpus;
    private final boolean verboso;

    public DeteccaoSuspeitaExecutorAfinidade(int[] cpus, boolean verboso) {
        this.cpus = cpus;
        this.verboso = verboso;
    }

    public ResultadoSuspeitas detectar(List<Transacao> transacoes, int numeroThreads) {
        if (transacoes == null || transacoes.isEmpty()) {
            return new ResultadoSuspeitas();
        }

        if (numeroThreads <= 0) {
            numeroThreads = 1;
        }

        int[] cpusUsadas = (cpus != null) ? cpus : AfinidadeThreadFactory.cpusPadrao(numeroThreads);

        int totalItens = transacoes.size();
        int tamanhoBloco = totalItens / numeroThreads;

        ExecutorService executor = Executors.newFixedThreadPool(
                numeroThreads, new AfinidadeThreadFactory(cpusUsadas, verboso));
        List<Future<ResultadoSuspeitas>> futuros = new ArrayList<>(numeroThreads);
        ResultadoSuspeitas resultadoFinal = new ResultadoSuspeitas();

        try {
            for (int i = 0; i < numeroThreads; i++) {
                int inicio = i * tamanhoBloco;
                int fim = (i == numeroThreads - 1) ? totalItens : (i + 1) * tamanhoBloco;

                TrabalhadorDeteccao tarefa = new TrabalhadorDeteccao(transacoes, inicio, fim);
                futuros.add(executor.submit(tarefa));
            }

            for (Future<ResultadoSuspeitas> futuro : futuros) {
                try {
                    resultadoFinal.incorporar(futuro.get());
                } catch (InterruptedException | ExecutionException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Erro na execução da tarefa: " + e.getMessage());
                }
            }
        } finally {
            executor.shutdown();
        }

        return resultadoFinal;
    }
}
