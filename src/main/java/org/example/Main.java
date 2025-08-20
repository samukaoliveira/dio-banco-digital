package org.example;

import org.example.model.*;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new PessoaFisica();
        cliente.setNome("José");
        ((PessoaFisica) cliente).setCpf("123");

        Conta corrente = new ContaCorrente();
        corrente.setNumero(123L);
        corrente.setTitular(cliente);

        corrente.depositar(100.0);
        corrente.sacar(30.0);

        corrente.exibirConta();

        Cliente empresa = new PessoaJuridica();
        empresa.setNome("Empresa Tal");
        ((PessoaJuridica) empresa).setCnpj("456/0001-01");

        Conta poupanca = new ContaPoupanca();
        poupanca.setNumero(789L);
        poupanca.setTitular(cliente);

        poupanca.depositar(7800.0);
        poupanca.sacar(3500.0);

        poupanca.exibirConta();
    }
}