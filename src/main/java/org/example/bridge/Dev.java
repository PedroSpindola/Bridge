package org.example.bridge;

public class Dev extends Funcao{

    private int numTarefas;
    public Dev(float salarioBase){
        super(salarioBase);
    }

    public void setNumTarefas(int numTarefas) {
        this.numTarefas = numTarefas;
    }

    public int getNumTarefas() {
        return numTarefas;
    }

    @Override
    public float calcularSalario() {
        return salarioBase * numTarefas * (1+ this.processo.bonificacao());
    }
}
