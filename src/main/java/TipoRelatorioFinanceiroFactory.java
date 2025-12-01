import java.util.HashMap;
import java.util.Map;

public class TipoRelatorioFinanceiroFactory {

    private static Map<String, TipoRelatorioFinanceiro> tipos = new HashMap<>();

    public static TipoRelatorioFinanceiro getTipoRelatorio(String nome, String periodicidade, String descricaoPadrao) {
        TipoRelatorioFinanceiro tipo = tipos.get(nome);
        if (tipo == null) {
            tipo = new TipoRelatorioFinanceiro(nome, periodicidade, descricaoPadrao);
            tipos.put(nome, tipo);
            System.out.println("Criando novo tipo: " + nome); // Debug
        }
        return tipo;
    }

    public static int getQuantidadeTipos() {
        return tipos.size();
    }
}