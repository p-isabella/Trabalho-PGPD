import java.util.List;

public class TrabalhadorContagem implements Runnable {
    private List<Transacao> transacoes;
    private int indiceInicio;
    private int indiceFim;
    private Resultado resultadoParcial;

    public TrabalhadorContagem(List<Transacao> transacoes, int indiceInicio, int indiceFim) {
        this.transacoes = transacoes;
        this.indiceInicio = indiceInicio;
        this.indiceFim = indiceFim;
    }

    @Override
    public void run() {
        if (transacoes == null || indiceInicio >= indiceFim) {
            this.resultadoParcial = new Resultado(0.0, 0, 0.0, 0.0, 0.0);
            return;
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
        this.resultadoParcial = new Resultado(somaParcial, quantidadeParcial, maximoParcial, minimoParcial, mediaParcial);
    }

    public Resultado getResultadoParcial() {
        return resultadoParcial;
    }
}
