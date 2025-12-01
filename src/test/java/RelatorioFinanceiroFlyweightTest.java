import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelatorioFinanceiroFlyweightTest {

    @Test
    void deveCompartilharMesmoTipoParaRelatoriosIguais() {
        TipoRelatorioFinanceiro tipoMensal1 = TipoRelatorioFinanceiroFactory
                .getTipoRelatorio("Mensal", "Mensal", "Relatório financeiro mensal padrão");
        TipoRelatorioFinanceiro tipoMensal2 = TipoRelatorioFinanceiroFactory
                .getTipoRelatorio("Mensal", "Mensal", "Relatório financeiro mensal padrão");

        assertSame(tipoMensal1, tipoMensal2);
        assertEquals(1, TipoRelatorioFinanceiroFactory.getQuantidadeTipos());

        RelatorioFinanceiroFlyweight r1 = new RelatorioFinanceiroFlyweight(1, 10000.0, "01/2025", tipoMensal1);
        RelatorioFinanceiroFlyweight r2 = new RelatorioFinanceiroFlyweight(2, 12000.0, "02/2025", tipoMensal2);

        assertEquals("Mensal", r1.getTipo().getNome());
        assertEquals("Mensal", r2.getTipo().getNome());
        assertSame(r1.getTipo(), r2.getTipo());
    }

    @Test
    void deveCriarTiposDiferentesParaNomesDiferentes() {
        TipoRelatorioFinanceiro tipoMensal = TipoRelatorioFinanceiroFactory
                .getTipoRelatorio("Mensal", "Mensal", "Relatório financeiro mensal padrão");
        TipoRelatorioFinanceiro tipoTrimestral = TipoRelatorioFinanceiroFactory
                .getTipoRelatorio("Trimestral", "Trimestral", "Relatório financeiro trimestral padrão");

        assertNotSame(tipoMensal, tipoTrimestral);
        assertEquals(2, TipoRelatorioFinanceiroFactory.getQuantidadeTipos());

        RelatorioFinanceiroFlyweight r1 = new RelatorioFinanceiroFlyweight(3, 30000.0, "01/2025 - 03/2025", tipoTrimestral);
        assertEquals("Trimestral", r1.getTipo().getNome());
    }

    @Test
    void naoDeveCriarNovoTipoSeChaveJaExiste() {
        TipoRelatorioFinanceiro tipoMensal1 = TipoRelatorioFinanceiroFactory
                .getTipoRelatorio("Mensal", "Mensal", "Relatório mensal A");
        TipoRelatorioFinanceiro tipoMensal2 = TipoRelatorioFinanceiroFactory
                .getTipoRelatorio("Mensal", "Mensal", "Relatório mensal B"); // Mesma chave!

        assertSame(tipoMensal1, tipoMensal2);
        assertEquals(1, TipoRelatorioFinanceiroFactory.getQuantidadeTipos());
    }
}