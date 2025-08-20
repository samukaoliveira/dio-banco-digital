package org.example.model;

import lombok.Getter;

@Getter
public enum Tipo {

    CORRENTE("Corrente"), POUPANCA("Poupança");

    private String nome;

    Tipo(String nome) {
        this.nome = nome;
    }
}
