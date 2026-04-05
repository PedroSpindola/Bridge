package org.example.test;

import org.example.bridge.*;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TechLeadTest {
    @Test
    public void deveRetornarSalarioTechLeadCaptacao(){
        Processo processo = new Captacao();
        TechLead techLead = new TechLead(50.0f);
        techLead.setNumTarefas(2);
        techLead.setProcesso(processo);

        assertEquals(108.0f,techLead.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioTechLeadVenda(){
        Processo processo = new Venda();
        TechLead techLead = new TechLead(50.0f);
        techLead.setNumTarefas(2);
        techLead.setProcesso(processo);

        assertEquals(115.0f,techLead.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioTechLeadRequisito(){
        Processo processo = new Requisito();
        TechLead techLead = new TechLead(50.0f);
        techLead.setNumTarefas(2);
        techLead.setProcesso(processo);

        assertEquals(120.0f,techLead.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioTeachLeadDesenvolvimento(){
        Processo processo = new Desenvolvimento();
        TechLead techLead = new TechLead(50.0f);
        techLead.setNumTarefas(2);
        techLead.setProcesso(processo);

        assertEquals(110.0f,techLead.calcularSalario(),0.01f);
    }
}
