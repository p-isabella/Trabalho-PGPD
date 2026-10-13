import java.util.List;

public class ContagemSequencial {

    public Resultado calcularSoma(List<Transacao> transacoes) {
        if (transacoes == null || transacoes.isEmpty()) {
            return new Resultado(0.0, 0, 0.0, 0.0, 0.0);
        }

        double somaTotal = 0.0;
        double maximoValor = Double.NEGATIVE_INFINITY;
        double minimoValor = Double.POSITIVE_INFINITY;
        long quantidade = transacoes.size();

        for (Transacao transacao : transacoes) {
            double valorTransacao = transacao.getValor();
            somaTotal += valorTransacao;

            if (valorTransacao > maximoValor) {
                maximoValor = valorTransacao;
            }
            if (valorTransacao < minimoValor) {
                minimoValor = valorTransacao;
            }
        }

        double media = somaTotal / quantidade;

        return new Resultado(somaTotal, quantidade, maximoValor, minimoValor, media);
    }
}
