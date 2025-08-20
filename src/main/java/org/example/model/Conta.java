package org.example.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Conta implements IConta {

    private Long numero;

    private double saldo;

    private Cliente titular;

    private boolean encerrada;

    private Tipo tipo;


    @Override
    public double getSaldo() {
        return saldo;
    }

    @Override
    public void encerrarConta() {
        encerrada = true;
    }

    @Override
    public void depositar(double valor) {
        saldo += valor;
    }

    @Override
    public void sacar(double valor) {
        saldo -= valor;
    }

    @Override
    public void exibirConta() {
        System.out.println("Conta Tipo: " + tipo.getNome() + "\nNúmero: " + numero + "\nSaldo: " + saldo +
                "\nTitular: " + titular.getNome() + "\nEncerrada: " + isEncerrada()
        + "\n===========================");
    }

    public String isEncerrada() {
        if(encerrada){
            return "SIM";
        }
        return "NAO";
    }


}
