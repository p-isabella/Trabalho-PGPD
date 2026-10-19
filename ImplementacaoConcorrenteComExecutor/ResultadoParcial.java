public final class ResultadoParcial {
    private long quantidade = 0;
    private double total = 0.0;
    private double maiorValor = Double.NEGATIVE_INFINITY;

    void setQuantidade(long quant) {
        this.quantidade = quant;
    }

    void setTotal(double tot) {
        this.total = tot;
    }

    void setMaiorValor(double maior) {
        this.maiorValor = maior;
    }

    void acumulaParcial(Transacao t) {
        quantidade++;
        double valor = t.getValor();
        total += t.getValor();
        if (valor > maiorValor) {
            maiorValor = valor;
        }
    }
    void combinaParciais(ResultadoParcial outro) {
        this.quantidade += outro.quantidade;
        this.total += outro.total;
        if (outro.maiorValor > this.maiorValor) {
            this.maiorValor = outro.maiorValor;
        }
    }
    GuardaEstatisticas criaObjetoFinal(String categoria) {
        double media = 0.0;
        if (quantidade > 0) {
            media = this.total / this.quantidade;
            return new GuardaEstatisticas(categoria, this.quantidade, this.total, media, this.maiorValor);
        }
        else {
            return new GuardaEstatisticas(categoria, 0, 0.0, media, 0.0);
        }
    }
}