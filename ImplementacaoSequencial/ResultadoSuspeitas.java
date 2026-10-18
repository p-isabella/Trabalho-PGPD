import java.util.ArrayList;
import java.util.List;

public class ResultadoSuspeitas implements ExibirResultados {
    private long totalAnalisadas;
    private long totalSuspeitas;
    private double valorTotalSuspeito;
    private double maiorValorSuspeito;
    private long[] contagemPorRegra;
    private List<Transacao> suspeitas;

    //criador
    public ResultadoSuspeitas() {
        this.totalAnalisadas = 0;
        this.totalSuspeitas = 0;
        this.valorTotalSuspeito = 0.0;
        this.maiorValorSuspeito = 0.0;
        this.contagemPorRegra = new long[RegrasSuspeita.TOTAL_REGRAS];
        this.suspeitas = new ArrayList<>();
    }

    //registra uma transação já avaliada
    public void registrar(Transacao transacao, int mascaraRegras) {
        totalAnalisadas++;

        if (mascaraRegras == 0) {
            return;
        } //se nao tiver suspeitas

        totalSuspeitas++;
        valorTotalSuspeito += transacao.getValor();
        if (transacao.getValor() > maiorValorSuspeito) {
            maiorValorSuspeito = transacao.getValor();
        }
        for (int r = 0; r < RegrasSuspeita.TOTAL_REGRAS; r++) {
            if ((mascaraRegras & (1 << r)) != 0) {
                contagemPorRegra[r]++;
            }
        }
        suspeitas.add(transacao);
    }

    public void incorporar(ResultadoSuspeitas parcial) {
        if (parcial == null) {
            return;
        }
        this.totalAnalisadas += parcial.totalAnalisadas;
        this.totalSuspeitas += parcial.totalSuspeitas;
        this.valorTotalSuspeito += parcial.valorTotalSuspeito;
        if (parcial.maiorValorSuspeito > this.maiorValorSuspeito) {
            this.maiorValorSuspeito = parcial.maiorValorSuspeito;
        }
        for (int r = 0; r < RegrasSuspeita.TOTAL_REGRAS; r++) {
            this.contagemPorRegra[r] += parcial.contagemPorRegra[r];
        }
        this.suspeitas.addAll(parcial.suspeitas);
    }

    public long getTotalAnalisadas() {
        return totalAnalisadas;
    }

    public long getTotalSuspeitas() {
        return totalSuspeitas;
    }

    public double getValorTotalSuspeito() {
        return valorTotalSuspeito;
    }

    public double getMaiorValorSuspeito() {
        return maiorValorSuspeito;
    }

    public long[] getContagemPorRegra() {
        return contagemPorRegra;
    }

    public List<Transacao> getSuspeitas() {
        return suspeitas;
    }

    //prints
    @Override
    public void exibirValores() {
        double percentual = totalAnalisadas > 0 ? (100.0 * totalSuspeitas / totalAnalisadas) : 0.0;

        System.out.println("==============================================");
        System.out.println("     DETECÇÃO DE TRANSAÇÕES SUSPEITAS");
        System.out.println("==============================================");
        System.out.printf("Transações analisadas : %,d%n", totalAnalisadas);
        System.out.printf("Transações suspeitas  : %,d (%.2f%%)%n", totalSuspeitas, percentual);
        System.out.printf("Valor total suspeito  : R$ %,.2f%n", valorTotalSuspeito);
        System.out.printf("Maior valor suspeito  : R$ %,.2f%n", maiorValorSuspeito);
        System.out.println("----------------------------------------------");
        System.out.println("Ocorrências por regra (uma transação pode atender a mais de uma):");
        for (int r = 0; r < RegrasSuspeita.TOTAL_REGRAS; r++) {
            System.out.printf("  %-24s: %,d%n", RegrasSuspeita.NOMES[r], contagemPorRegra[r]);
        }
        System.out.println("----------------------------------------------");
        System.out.println("Primeiras transações suspeitas:");
        int limite = Math.min(5, suspeitas.size());
        for (int i = 0; i < limite; i++) {
            Transacao t = suspeitas.get(i);
            System.out.printf("  id=%d cliente=C%03d %-12s R$ %,.2f%n",
                    t.getId(), t.getIdCliente(), t.getCategoria(), t.getValor());
        }
        System.out.println("==============================================");
    }
}
