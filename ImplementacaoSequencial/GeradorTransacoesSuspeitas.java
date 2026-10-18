import java.util.ArrayList;
import java.util.List;
import java.util.Random;

//gera transações suspeitas
public class GeradorTransacoesSuspeitas {

    private static final String[] CATEGORIAS = {"Alimentação", "Transporte", "Eletrônicos", "Saúde", "Educação"};

    public static List<Transacao> gerar(int quantidade, long semente) {
        List<Transacao> transacoes = new ArrayList<>(quantidade);
        Random random = new Random(semente);

        for (int i = 1; i <= quantidade; i++) {
            double valor;
            switch (i % 4) {
                case 0:
                    valor = 10.0 + random.nextDouble() * 1_990.0;
                    break;
                case 1:
                    valor = Math.max(10.0, 800.0 + random.nextGaussian() * 400.0);
                    break;
                case 2:
                    valor = Math.exp(6.0 + 1.2 * random.nextGaussian());
                    break;
                default:
                    valor = 10.0 - 1_500.0 * Math.log(1.0 - random.nextDouble());
                    break;
            }
            valor = Math.round(valor * 100.0) / 100.0;

            String categoria = CATEGORIAS[random.nextInt(CATEGORIAS.length)];
            int idCliente = random.nextInt(1000) + 1;

            transacoes.add(new Transacao(i, idCliente, valor, categoria));
        }

        return transacoes;
    }
}
