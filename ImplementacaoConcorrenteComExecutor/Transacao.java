public class Transacao {
    private long id;
    private int idCliente;
    private double valor;
    private String categoria;

    public Transacao(long id, int idCliente, double valor, String categoria) {
        this.id = id;
        this.idCliente = idCliente;
        this.valor = valor;
        this.categoria = categoria;
    }

    public long getId() {
        return id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public double getValor() {
        return valor;
    }

    public String getCategoria() {
        return categoria;
    }
}