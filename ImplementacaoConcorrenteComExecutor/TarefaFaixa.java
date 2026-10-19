import java.util.List;
import java.util.concurrent.Callable;

public class TarefaFaixa implements Callable<ResultadoParcial> {
    private final List<Transacao> listaThread;
    private final int inicio;
    private final int fim;
    private final String categoriaAlvo;

    public TarefaFaixa(List<Transacao> lista, int inicio, int fim, String categoriaAlvo) {
        this.listaThread = lista;
        this.inicio = inicio;
        this.fim = fim;
        this.categoriaAlvo = categoriaAlvo;
    }

    @Override 
    public ResultadoParcial call() {
        ResultadoParcial resultado = new ResultadoParcial();

        for (int i = inicio; i < fim; i++) {
            Transacao t = listaThread.get(i);
            if (t.getCategoria().equalsIgnoreCase(categoriaAlvo)) {
                resultado.acumulaParcial(t);
            }
        }
        return resultado;
    }
}
