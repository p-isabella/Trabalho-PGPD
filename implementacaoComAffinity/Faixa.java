import java.util.List;
import java.util.concurrent.Callable;

public class Faixa implements Callable<ResultadoParcial> {
    private final List<Transacao> listaFaixa;
    private final int inicio;
    private final int fim;
    private final String categoria;

    public Faixa(List<Transacao> lista, int inicio, int fim, String categoria) {
        this.listaFaixa = lista;
        this.inicio = inicio;
        this.fim = fim;
        this.categoria = categoria;
    }

    @Override 
    public ResultadoParcial call() {
        return TrabalhadorFaixa.processar(
                listaFaixa, inicio, fim, categoria);
    }
}
