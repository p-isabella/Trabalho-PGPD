import java.util.List;
import java.util.concurrent.Callable;

public class TrabalhadorDeteccao implements Callable<ResultadoSuspeitas> {
    private List<Transacao> transacoes;
    private int indiceInicio;
    private int indiceFim;

    public TrabalhadorDeteccao(List<Transacao> transacoes, int indiceInicio, int indiceFim) {
        this.transacoes = transacoes;
        this.indiceInicio = indiceInicio;
        this.indiceFim = indiceFim;
    }

    @Override
    public ResultadoSuspeitas call() {
        ResultadoSuspeitas parcial = new ResultadoSuspeitas();

        if (transacoes == null) {
            return parcial;
        }

        for (int i = indiceInicio; i < indiceFim; i++) {
            Transacao transacao = transacoes.get(i);
            parcial.registrar(transacao, RegrasSuspeita.avaliar(transacao));
        }

        return parcial;
    }
}
