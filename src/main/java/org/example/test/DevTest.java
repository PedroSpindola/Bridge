package org.example.test;

import org.example.bridge.*;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DevTest {
    @Test
    public void deveRetornarSalarioDevCaptacao(){
        Processo processo = new Captacao();
        Dev dev = new Dev(50.0f);
        dev.setNumTarefas(2);
        dev.setProcesso(processo);

        assertEquals(108.0f,dev.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioDevVenda(){
        Processo processo = new Venda();
        Dev dev = new Dev(50.0f);
        dev.setNumTarefas(2);
        dev.setProcesso(processo);

        assertEquals(115.0f,dev.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioDevRequisito(){
        Processo processo = new Requisito();
        Dev dev = new Dev(50.0f);
        dev.setNumTarefas(2);
        dev.setProcesso(processo);

        assertEquals(120.0f,dev.calcularSalario(),0.01f);
    }
    @Test
    public void deveRetornarSalarioDevDesenvolvimento(){
        Processo processo = new Desenvolvimento();
        Dev dev = new Dev(50.0f);
        dev.setNumTarefas(2);
        dev.setProcesso(processo);

        assertEquals(110.0f,dev.calcularSalario(),0.01f);
    }
}
