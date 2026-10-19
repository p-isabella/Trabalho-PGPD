import java.util.List;
import java.util.concurrent.ExecutionException;

public class PrincipalEstatisticasParalela {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int quantidadeTransacoes = 1_000_000;
        int numeroThreads = 4;

        System.err.println("------------------------TRANSAÇÕES GERAIS---------------------------");

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente...");
        List<Transacao> listaTransacoes = GeradorTransacoes.gerar(quantidadeTransacoes);

        System.out.println("Iniciando processamento com ExecutorService (" + numeroThreads + " threads)...");
        ContagemExecutorService contagem = new ContagemExecutorService();

        long tempoInicio = System.currentTimeMillis();
        Resultado resultado = contagem.calcularSoma(listaTransacoes, numeroThreads);
        long tempoFim = System.currentTimeMillis();

        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento com ExecutorService: " + tempoDecorridoMs + " ms");

        // Contagem sequencial por categoria
        //categorias == "Alimentação", "Transporte", "Eletrônicos", "Saúde", "Educação"

        System.err.println("\n");
        System.err.println("----------------------------------------------------------------------");
        System.err.println("---------------------TRANSAÇÕES POR CATEGORIA-------------------------");
        System.err.println("");

        System.err.println("---------------------Alimentação-------------------------");
        long tempoInicioCategorias = System.currentTimeMillis();
        CalculadoraEstatisticasParalela calculadora = new CalculadoraEstatisticasParalela();
        GuardaEstatisticas dadosAlimentacao = calculadora.calculaCategoriaParalela(listaTransacoes, "Alimentação", numeroThreads);
        CalculadoraEstatisticasParalela.mostraEstatisticas(dadosAlimentacao);

        System.err.println("");
        System.err.println("---------------------Transporte-------------------------");
        CalculadoraEstatisticasParalela calculadora2 = new CalculadoraEstatisticasParalela();
        GuardaEstatisticas dadosTransporte = calculadora2.calculaCategoriaParalela(listaTransacoes, "Transporte", numeroThreads);
        CalculadoraEstatisticasParalela.mostraEstatisticas(dadosTransporte);

        System.err.println("");
        System.err.println("---------------------Eletrônicos-------------------------");
        CalculadoraEstatisticasParalela calculadora3 = new CalculadoraEstatisticasParalela();
        GuardaEstatisticas dadosEletronicos = calculadora3.calculaCategoriaParalela(listaTransacoes, "Eletrônicos", numeroThreads);
        CalculadoraEstatisticasParalela.mostraEstatisticas(dadosEletronicos);

        System.err.println("");
        System.err.println("---------------------Saúde-------------------------");
        CalculadoraEstatisticasParalela calculadora4 = new CalculadoraEstatisticasParalela();
        GuardaEstatisticas dadosSaude = calculadora4.calculaCategoriaParalela(listaTransacoes, "Saúde", numeroThreads);
        CalculadoraEstatisticasParalela.mostraEstatisticas(dadosSaude);

        System.err.println("");
        System.err.println("---------------------Educação-------------------------");
        CalculadoraEstatisticasParalela calculadora5 = new CalculadoraEstatisticasParalela();
        GuardaEstatisticas dadosEducacao = calculadora5.calculaCategoriaParalela(listaTransacoes, "Educação", numeroThreads);
        CalculadoraEstatisticasParalela.mostraEstatisticas(dadosEducacao);

        long tempoFinalCategorias = System.currentTimeMillis();

        System.err.println("\n");
        System.err.println("---------------------Tempo das categorias-------------------------");
        long tempoDecorridoCategoriasMs = tempoFinalCategorias - tempoInicioCategorias;
        System.out.println("Tempo de processamento da contagem sequencial por categorias: " + tempoDecorridoCategoriasMs + " ms");
        System.err.println("\n");

    }
}