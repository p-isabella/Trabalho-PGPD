import java.util.List;

public class DeteccaoSuspeitaConcorrente {

    public ResultadoSuspeitas detectar(List<Transacao> transacoes, int numeroThreads) {
        if (transacoes == null || transacoes.isEmpty()) {
            return new ResultadoSuspeitas();
        }

        if (numeroThreads <= 0) {
            numeroThreads = 1;
        }

        int totalItens = transacoes.size();
        TrabalhadorDeteccao[] trabalhadores = new TrabalhadorDeteccao[numeroThreads];
        Thread[] threads = new Thread[numeroThreads];

        int tamanhoBloco = totalItens / numeroThreads;

        for (int i = 0; i < numeroThreads; i++) {
            int inicio = i * tamanhoBloco;
            int fim = (i == numeroThreads - 1) ? totalItens : (i + 1) * tamanhoBloco;

            trabalhadores[i] = new TrabalhadorDeteccao(transacoes, inicio, fim);
            threads[i] = new Thread(trabalhadores[i]);
            threads[i].start();
        }

        for (int i = 0; i < numeroThreads; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Thread interrompida: " + e.getMessage());
            }
        }

        ResultadoSuspeitas resultadoFinal = new ResultadoSuspeitas();
        for (int i = 0; i < numeroThreads; i++) {
            resultadoFinal.incorporar(trabalhadores[i].getResultadoParcial());
        }

        return resultadoFinal;
    }
}
