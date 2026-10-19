import java.util.List;

public final class TrabalhadorFaixa {

    private TrabalhadorFaixa() {}

    public static ResultadoParcial processar(List<Transacao> lista,
                                             int inicio, int fim,
                                             String categoria) {
        ResultadoParcial r = new ResultadoParcial();
        for (int i = inicio; i < fim; i++) {
            Transacao t = lista.get(i);
            if (t.getCategoria().equalsIgnoreCase(categoria)) {
                r.acumulaParcial(t);
            }
        }
        return r;
    }
}