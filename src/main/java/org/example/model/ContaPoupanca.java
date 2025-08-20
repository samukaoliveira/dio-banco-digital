package org.example.model;

public class ContaPoupanca extends Conta {

    public ContaPoupanca() {
        setTipo(Tipo.POUPANCA);
    }

    private double rendimento;
}
