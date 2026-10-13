import java.util.List;

public class ContagemConcorrente {

    public Resultado calcularSoma(List<Transacao> transacoes, int numeroThreads) {
        if (transacoes == null || transacoes.isEmpty()) {
            return new Resultado(0.0, 0, 0.0, 0.0, 0.0);
        }

        if (numeroThreads <= 0) {
            numeroThreads = 1;
        }

        int totalItens = transacoes.size();
        TrabalhadorContagem[] trabalhadores = new TrabalhadorContagem[numeroThreads];
        Thread[] threads = new Thread[numeroThreads];

        int tamanhoBloco = totalItens / numeroThreads;

        for (int i = 0; i < numeroThreads; i++) {
            int inicio = i * tamanhoBloco;
            int fim = (i == numeroThreads - 1) ? totalItens : (i + 1) * tamanhoBloco;

            trabalhadores[i] = new TrabalhadorContagem(transacoes, inicio, fim);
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

        double somaTotal = 0.0;
        long quantidadeTotal = 0;
        double maximoValor = Double.NEGATIVE_INFINITY;
        double minimoValor = Double.POSITIVE_INFINITY;

        for (int i = 0; i < numeroThreads; i++) {
            Resultado parcial = trabalhadores[i].getResultadoParcial();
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
        }

        double mediaGlobal = quantidadeTotal > 0 ? (somaTotal / quantidadeTotal) : 0.0;

        return new Resultado(somaTotal, quantidadeTotal, maximoValor, minimoValor, mediaGlobal);
    }
}
