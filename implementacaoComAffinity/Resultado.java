public class Resultado implements ExibirResultados {
    private double somaTotal;
    private long quantidade;
    private double maximoValor;
    private double minimoValor;
    private double media;

    public Resultado(double somaTotal, long quantidade, double maximoValor, double minimoValor, double media) {
        this.somaTotal = somaTotal;
        this.quantidade = quantidade;
        this.maximoValor = maximoValor;
        this.minimoValor = minimoValor;
        this.media = media;
    }

    public double getSomaTotal() {
        return somaTotal;
    }

    public long getQuantidade() {
        return quantidade;
    }

    public double getMaximoValor() {
        return maximoValor;
    }

    public double getMinimoValor() {
        return minimoValor;
    }

    public double getMedia() {
        return media;
    }

    @Override
    public void exibirValores() {
        System.out.println("==============================================");
        System.out.println("          RESULTADO DA ANÁLISE");
        System.out.println("==============================================");
        System.out.printf("Total de Transações : %,d%n", quantidade);
        System.out.printf("Soma Total          : R$ %,.2f%n", somaTotal);
        System.out.printf("Média dos Valores   : R$ %,.2f%n", media);
        System.out.printf("Maior Transação     : R$ %,.2f%n", maximoValor);
        System.out.printf("Menor Transação     : R$ %,.2f%n", minimoValor);
        System.out.println("==============================================");
    }
}
