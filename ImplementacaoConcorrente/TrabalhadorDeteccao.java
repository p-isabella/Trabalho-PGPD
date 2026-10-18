import java.util.List;

public class TrabalhadorDeteccao implements Runnable {
    private List<Transacao> transacoes;
    private int indiceInicio;
    private int indiceFim;
    private ResultadoSuspeitas resultadoParcial;

    public TrabalhadorDeteccao(List<Transacao> transacoes, int indiceInicio, int indiceFim) {
        this.transacoes = transacoes;
        this.indiceInicio = indiceInicio;
        this.indiceFim = indiceFim;
    }

    @Override
    public void run() {
        ResultadoSuspeitas parcial = new ResultadoSuspeitas();

        if (transacoes != null) {
            for (int i = indiceInicio; i < indiceFim; i++) {
                Transacao transacao = transacoes.get(i);
                parcial.registrar(transacao, RegrasSuspeita.avaliar(transacao));
            }
        }

        this.resultadoParcial = parcial;
    }

    public ResultadoSuspeitas getResultadoParcial() {
        return resultadoParcial;
    }
}
