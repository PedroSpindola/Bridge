package org.example.bridge;

public class TechLead extends Funcao{

    public int numTarefas;

    public TechLead(float salarioBase){
        super(salarioBase);
    }

    public void setNumTarefas(int numTarefas) {
        this.numTarefas = numTarefas;
    }

    @Override
    public float calcularSalario() {
        return this.salarioBase * numTarefas * (1+ this.processo.bonificacao());
    }
}
