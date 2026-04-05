package org.example.bridge;

public class Po extends Funcao{

    private int numTarefas;

    public Po(float salarioBase){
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
        return salarioBase * numTarefas * (1+this.processo.bonificacao());
    }
}
