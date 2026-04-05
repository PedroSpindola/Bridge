package org.example.bridge;

public class Requisito implements Processo {
    @Override
    public float bonificacao() {
        return 0.2f;
    }
}
