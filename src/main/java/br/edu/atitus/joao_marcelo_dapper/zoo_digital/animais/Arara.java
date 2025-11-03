package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Voador;

public class Arara extends Ave implements Voador {
    public Arara(String nome, int idade) { super(nome, idade, "Arara"); }
    @Override public void emitirSom() { System.out.println(nome + ": squawk colorido!"); }
    @Override public void comer() { System.out.println(nome + " está comendo frutas."); }
    @Override public void voar() { System.out.println(nome + " está voando entre as árvores."); }
}
