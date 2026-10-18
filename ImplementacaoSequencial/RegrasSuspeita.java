public final class RegrasSuspeita {

    public static final int TOTAL_REGRAS = 4;

    //regras doq é considerado suspeito
    public static final String[] NOMES = {
        "Valor > R$ 10.000",
        "Eletrônicos > R$ 5.000",
        "Saúde > R$ 7.500",
        "Transporte > R$ 4.000"
    };

    private RegrasSuspeita() {
    }

    public static int avaliar(Transacao transacao) {
        double valor = transacao.getValor();
        String categoria = transacao.getCategoria();
        int mascara = 0; //contador de quao suspeita e a transação

        if (valor > 10_000.0) {
            mascara |= 1;
        }
        if (valor > 5_000.0 && "Eletrônicos".equals(categoria)) {
            mascara |= 1 << 1;
        }
        if (valor > 7_500.0 && "Saúde".equals(categoria)) {
            mascara |= 1 << 2;
        }
        if (valor > 4_000.0 && "Transporte".equals(categoria)) {
            mascara |= 1 << 3;
        }

        return mascara;
    }
}
