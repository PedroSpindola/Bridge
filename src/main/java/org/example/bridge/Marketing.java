package org.example.bridge;

public class Marketing extends Funcao {

    public int numTarefa;
    public Marketing(float salarioBase){
        super(salarioBase);
    }

    public void setNumTarefa(int numTarefa) {
        this.numTarefa = numTarefa;
    }
    @Override
    public float calcularSalario() {
        return salarioBase * numTarefa * (1+ this.processo.bonificacao());
    }
}
