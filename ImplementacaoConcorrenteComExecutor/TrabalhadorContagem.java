import java.util.List;
import java.util.concurrent.Callable;

public class TrabalhadorContagem implements Callable<Resultado> {
    private List<Transacao> transacoes;
    private int indiceInicio;
    private int indiceFim;

    public TrabalhadorContagem(List<Transacao> transacoes, int indiceInicio, int indiceFim) {
        this.transacoes = transacoes;
        this.indiceInicio = indiceInicio;
        this.indiceFim = indiceFim;
    }

    @Override
    public Resultado call() {
        if (transacoes == null || indiceInicio >= indiceFim) {
            return new Resultado(0.0, 0, 0.0, 0.0, 0.0);
        }

        double somaParcial = 0.0;
        double maximoParcial = Double.NEGATIVE_INFINITY;
        double minimoParcial = Double.POSITIVE_INFINITY;
        long quantidadeParcial = 0;

        for (int i = indiceInicio; i < indiceFim; i++) {
            Transacao transacao = transacoes.get(i);
            double valor = transacao.getValor();

            somaParcial += valor;
            quantidadeParcial++;

            if (valor > maximoParcial) {
                maximoParcial = valor;
            }
            if (valor < minimoParcial) {
                minimoParcial = valor;
            }
        }

        double mediaParcial = quantidadeParcial > 0 ? (somaParcial / quantidadeParcial) : 0.0;
        return new Resultado(somaParcial, quantidadeParcial, maximoParcial, minimoParcial, mediaParcial);
    }
}
