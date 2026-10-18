import java.util.List;

public class DeteccaoSuspeitaSequencial {

    public ResultadoSuspeitas detectar(List<Transacao> transacoes) {
        ResultadoSuspeitas resultado = new ResultadoSuspeitas();

        if (transacoes == null || transacoes.isEmpty()) {
            return resultado;
        }

        for (Transacao transacao : transacoes) {
            int mascara = RegrasSuspeita.avaliar(transacao);
            resultado.registrar(transacao, mascara);
        }

        return resultado;
    }
}
