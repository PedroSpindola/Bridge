package org.example.bridge;

public abstract class Funcao {

    protected float salarioBase;
    protected Processo processo;

    public Funcao(float salarioBase){
        this.salarioBase = salarioBase;
    }

    public Processo getProcesso() {
        return processo;
    }
    public void setProcesso(Processo processo){
        this.processo=processo;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }
    public abstract float calcularSalario();
}
