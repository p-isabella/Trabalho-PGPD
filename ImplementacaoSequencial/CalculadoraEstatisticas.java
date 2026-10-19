import java.util.List;

public class CalculadoraEstatisticas {

    public GuardaEstatisticas calculaPorCategoria(List<Transacao> listaTransacoes, String categoriaAlvo) {
        int quantidade = 0;
        double total = 0.0;
        double maiorValor = Double.NEGATIVE_INFINITY;
        for (Transacao t : listaTransacoes) {
            if (t.getCategoria().equalsIgnoreCase(categoriaAlvo)) {
                quantidade++;
                double valor = t.getValor();
                total += valor;

                if (valor > maiorValor) {
                    maiorValor = valor;
                }
            }
        }
        double valorMedio = 0.0;
        if (quantidade > 0) {
            valorMedio = total / quantidade;
        }
        return new GuardaEstatisticas(categoriaAlvo, quantidade, total, valorMedio, maiorValor);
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
