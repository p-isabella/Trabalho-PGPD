import java.util.List;

public class PrincipalEstatistica {

    public static void main(String[] args) {
        int quantidadeTransacoes = 1_000_000;

        System.out.println("Gerando " + quantidadeTransacoes + " transações automaticamente...");
        List<Transacao> listaTransacoes = GeradorTransacoes.gerar(quantidadeTransacoes);

        // Contagem sequencial geral
        System.out.println("Iniciando processamento sequencial...");
        ContagemSequencial contagem = new ContagemSequencial();
        long tempoInicio = System.currentTimeMillis();
        Resultado resultado = contagem.calcularSoma(listaTransacoes);
        long tempoFim = System.currentTimeMillis();
        long tempoDecorridoMs = tempoFim - tempoInicio;

        resultado.exibirValores();
        System.out.println("Tempo de processamento da contagem sequencial: " + tempoDecorridoMs + " ms");

        // Contagem sequencial por categoria
        //categorias == "Alimentação", "Transporte", "Eletrônicos", "Saúde", "Educação"
        //Alimentação:

        long tempoInicioCategorias = System.currentTimeMillis();
        CalculadoraEstatisticas calculadora = new CalculadoraEstatisticas();
        GuardaEstatisticas dadosAlimentacao = calculadora.calculaPorCategoria(listaTransacoes, "Alimentação");
        CalculadoraEstatisticas.mostraEstatisticas(dadosAlimentacao);

        //Transporte
        CalculadoraEstatisticas calculadora2 = new CalculadoraEstatisticas();
        GuardaEstatisticas dadosTransporte = calculadora2.calculaPorCategoria(listaTransacoes, "Transporte");
        CalculadoraEstatisticas.mostraEstatisticas(dadosTransporte);

        //Eletrônicos:
        CalculadoraEstatisticas calculadora3 = new CalculadoraEstatisticas();
        GuardaEstatisticas dadosEletronicos = calculadora3.calculaPorCategoria(listaTransacoes, "Eletrônicos");
        CalculadoraEstatisticas.mostraEstatisticas(dadosEletronicos);

        //Saúde:
        CalculadoraEstatisticas calculadora4 = new CalculadoraEstatisticas();
        GuardaEstatisticas dadosSaude = calculadora4.calculaPorCategoria(listaTransacoes, "Saúde");
        CalculadoraEstatisticas.mostraEstatisticas(dadosSaude);

        //Educação:
        CalculadoraEstatisticas calculadora5 = new CalculadoraEstatisticas();
        GuardaEstatisticas dadosEducacao = calculadora5.calculaPorCategoria(listaTransacoes, "Educação");
        CalculadoraEstatisticas.mostraEstatisticas(dadosEducacao);

        long tempoFinalCategorias = System.currentTimeMillis();

        long tempoDecorridoCategoriasMs = tempoFinalCategorias - tempoInicioCategorias;
        System.out.println("Tempo de processamento da contagem sequencial por categorias: " + tempoDecorridoCategoriasMs + " ms");
    }
}