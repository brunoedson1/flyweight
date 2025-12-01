public class TipoRelatorioFinanceiro {

    private String nome;
    private String periodicidade; // Ex.: Mensal, Trimestral, Anual
    private String descricaoPadrao;

    public TipoRelatorioFinanceiro(String nome, String periodicidade, String descricaoPadrao) {
        this.nome = nome;
        this.periodicidade = periodicidade;
        this.descricaoPadrao = descricaoPadrao;
    }

    public String getNome() {
        return nome;
    }

    public String getPeriodicidade() {
        return periodicidade;
    }

    public String getDescricaoPadrao() {
        return descricaoPadrao;
    }
}