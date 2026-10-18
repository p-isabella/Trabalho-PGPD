import java.util.List;

public class CalculadoraEstatisticas {
    int quantidade = 0;
    double total = 0.0;
    double maiorValor = 0.0;

    public GuardaEstatisticas calculaPorCategoria(List<Transacao> listaTransacoes, String categoriaAlvo) {
        for (Transacao t : listaTransacoes) {
            if (t.getCategoria().equalsIgnoreCase(categoriaAlvo)) {
                this.quantidade++;
                double valor = t.getValor();
                this.total += valor;

                if (valor > maiorValor) {
                    this.maiorValor = valor;
                }
            }
        }
        double valorMedio = 0.0;
        if (this.quantidade > 0) {
            valorMedio = this.total / this.quantidade;
        }
        return new GuardaEstatisticas(categoriaAlvo, this.quantidade, this.total, valorMedio, this.maiorValor);
    }
}
