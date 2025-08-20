package org.example.model;

public interface IConta {

    abstract void depositar(double valor);

    abstract void sacar(double valor);

    abstract double getSaldo();

    abstract void encerrarConta();

    abstract void exibirConta();
}
