
public class GuardaEstatisticas {
  private String categoria;
  private int quantidade;
  private double total;
  private double valorMedio;
  private double maiorValor;

  public GuardaEstatisticas(String categoria, int quantidade, double total, double valorMedio, double maiorValor) {
    this.categoria = categoria;
    this.quantidade = quantidade;
    this.total = total;
    this.valorMedio = valorMedio;
    this. maiorValor = maiorValor;
  }

  public String getCategoria() {
    return this.categoria;
  }
  public int getQuantidade() {
    return this.quantidade;
  }
  public double getTotal() {
    return this.total;
  }
  public double getValorMedio() {
    return this.valorMedio;
  }
  public double getMaiorValor() {
    return this.maiorValor;
  }
}
