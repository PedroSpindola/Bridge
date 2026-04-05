package org.example.bridge;

public class Venda implements Processo{

    @Override
    public float bonificacao() {
        return 0.15f;
    }
}
