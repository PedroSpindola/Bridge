package org.example.test;

import org.example.bridge.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class PoTest {
    @Test
    public void deveRetornarSalarioPoCaptacao(){
        Processo processo = new Captacao();
        Po po = new Po(50.0f);
        po.setNumTarefas(2);
        po.setProcesso(processo);

        assertEquals(108.0f,po.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioPoVenda(){
        Processo processo = new Venda();
        Po po = new Po(50.0f);
        po.setNumTarefas(2);
        po.setProcesso(processo);

        assertEquals(115.0f,po.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioPoRequisito(){
        Processo processo = new Requisito();
        Po po = new Po(50.0f);
        po.setNumTarefas(2);
        po.setProcesso(processo);

        assertEquals(120.0f,po.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioPoDesenvolvimento(){
        Processo processo = new Desenvolvimento();
        Po po = new Po(50.0f);
        po.setNumTarefas(2);
        po.setProcesso(processo);

        assertEquals(110.0f,po.calcularSalario(),0.01f);
    }
}
