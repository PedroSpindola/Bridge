package org.example.test;

import org.example.bridge.*;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MarketingTest {
    @Test
    public void deveRetornarSalarioMarketingCaptacao(){
        Processo processo = new Captacao();
        Marketing marketing = new Marketing(50.0f);
        marketing.setNumTarefa(2);
        marketing.setProcesso(processo);

        assertEquals(108.0f,marketing.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioMarketingVenda(){
        Processo processo = new Venda();
        Marketing marketing = new Marketing(50.0f);
        marketing.setNumTarefa(2);
        marketing.setProcesso(processo);

        assertEquals(115.0f,marketing.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioMarketingRequisito(){
        Processo processo = new Requisito();
        Marketing marketing = new Marketing(50.0f);
        marketing.setNumTarefa(2);
        marketing.setProcesso(processo);

        assertEquals(120.0f,marketing.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioMarketingDesenvolvimento(){
        Processo processo = new Desenvolvimento();
        Marketing marketing = new Marketing(50.0f);
        marketing.setNumTarefa(2);
        marketing.setProcesso(processo);

        assertEquals(110.0f,marketing.calcularSalario(),0.01f);
    }
}
