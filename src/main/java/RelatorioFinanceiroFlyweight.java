public class RelatorioFinanceiroFlyweight {

    private int numero;
    private double valorTotal;
    private String periodo;
    private TipoRelatorioFinanceiro tipo; // Flyweight compartilhado

    public RelatorioFinanceiroFlyweight(int numero, double valorTotal, String periodo, TipoRelatorioFinanceiro tipo) {
        this.numero = numero;
        this.valorTotal = valorTotal;
        this.periodo = periodo;
        this.tipo = tipo;
    }

    public int getNumero() {
        return numero;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public String getPeriodo() {
        return periodo;
    }

    public TipoRelatorioFinanceiro getTipo() {
        return tipo;
    }
}