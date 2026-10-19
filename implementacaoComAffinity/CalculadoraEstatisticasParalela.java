import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class CalculadoraEstatisticasParalela {
    
    public GuardaEstatisticas calculaCategoriaParalela(List<Transacao> listaTransacoes, String categoria, int numThreads) throws InterruptedException, ExecutionException {
        int totalItens = listaTransacoes.size();

        if (numThreads == 1) {
            return TrabalhadorFaixa.processar(listaTransacoes, 0, totalItens, categoria)
            .criaObjetoFinal(categoria);
        }

        int tamanhoFatia = (int) Math.ceil((double) totalItens / numThreads);
        //ExecutorService pool = Executors.newFixedThreadPool(numThreads);
        ThreadFactory fabrica = FabricaThreadsAffinity.criar("calculadora-de-estatisticas"); //Alteração com affinity
        List<Future<ResultadoParcial>> futuros = new ArrayList<>(numThreads, fabrica);

        try {
            for (int i = 0; i < numThreads; i++) {
                int inicio = i*tamanhoFatia;
                int fim = Math.min(inicio + tamanhoFatia, totalItens);
                if (inicio >= fim) break;
                futuros.add(pool.submit(new Faixa(listaTransacoes, inicio, fim, categoria)));
            }

            ResultadoParcial combinado = new ResultadoParcial();
            for (Future<ResultadoParcial> f : futuros) {
                combinado.combinaParciais(f.get());
            }

            return combinado.criaObjetoFinal(categoria);

        } finally { pool.shutdown(); }
    }

    public static void mostraEstatisticas(GuardaEstatisticas dadosCategoria) {
        System.out.printf("Categoria:       " + dadosCategoria.getCategoria());
        System.out.println("");
        System.out.printf("Quantidade:      %,d%n", dadosCategoria.getQuantidade());
        System.out.printf("Total:           %,.2f%n", dadosCategoria.getTotal());
        System.out.printf("Valor Médio:     %,.2f%n", dadosCategoria.getValorMedio());
        System.out.printf("Maior Transação: %,.2f%n", dadosCategoria.getMaiorValor());
    }
}
