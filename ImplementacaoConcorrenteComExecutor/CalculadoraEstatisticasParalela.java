import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CalculadoraEstatisticasParalela {

    private static int definirThreads(int tamanho) {
        if (tamanho <= 2500000) return 1;
        else if (tamanho <= 5000000) return 2;
        else if (tamanho <= 7500000) return 4;
        else return 8;
    }
    
    public GuardaEstatisticas calculaCategoria(List<Transacao> listaTransacoes, String categoria) throws InterruptedException, ExecutionException {
        int totalItens = listaTransacoes.size();
        int numThreads = definirThreads(totalItens);

        if (numThreads == 1) {
            ResultadoParcial r1 = new ResultadoParcial();
            r1.setQuantidade(totalItens);
            for (int i = 0; i < totalItens; i++) {
                r1.acumulaParcial(listaTransacoes.get(i));
            }
            GuardaEstatisticas g1 = r1.criaObjetoFinal(categoria);
            return g1;
        }

        int tamanhoFatia = (int) Math.ceil((double) totalItens / numThreads);
        ExecutorService pool = Executors.newFixedThreadPool(numThreads);
        List<Future<ResultadoParcial>> futuros = new ArrayList<>(numThreads);

        try {
            for (int i = 0; i < numThreads; i++) {
                int inicio = i*tamanhoFatia;
                int fim = Math.min(inicio + tamanhoFatia, totalItens);
                if (inicio >= fim) break;
                futuros.add(pool.submit(new TarefaFaixa(listaTransacoes, inicio, fim, categoria)));
            }

            ResultadoParcial combinado = new ResultadoParcial();
            for (Future<ResultadoParcial> f : futuros) {
                combinado.combinaParciais(f.get());
            }
            return combinado.criaObjetoFinal(categoria);
        }
        finally { pool.shutdown(); }
    }
}
