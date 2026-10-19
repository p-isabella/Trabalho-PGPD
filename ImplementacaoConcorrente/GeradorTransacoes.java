import java.util.ArrayList;
import java.util.List;

public class GeradorTransacoes {

    public static List<Transacao> gerar(int quantidade) {
        List<Transacao> transacoes = new ArrayList<>(quantidade);
        String[] categorias = {"Alimentação", "Transporte", "Eletrônicos", "Saúde", "Educação"};

        for (int i = 1; i <= quantidade; i++) {
            double valor = 10.0 + (i % 5000);
            String categoria = categorias[i % categorias.length];
            int idCliente = (i % 1000) + 1;

            transacoes.add(new Transacao(i, idCliente, valor, categoria));
        }

        return transacoes;
    }
}