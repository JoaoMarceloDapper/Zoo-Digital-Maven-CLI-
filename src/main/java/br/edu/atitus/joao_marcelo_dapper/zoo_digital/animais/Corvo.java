package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Voador;

public class Corvo extends Ave implements Voador {
    public Corvo(String nome, int idade) { super(nome, idade, "Corvo"); }
    @Override public void emitirSom() { System.out.println(nome + ": croak!"); }
    @Override public void comer() { System.out.println(nome + " está comendo restos e pequenos insetos."); }
    @Override public void voar() { System.out.println(nome + " voa de forma inteligente pela cidade."); }
}
