package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Pinguim extends Ave implements Nadador, Predador {
    public Pinguim(String nome, int idade) { super(nome, idade, "Pinguim"); }
    @Override public void emitirSom() { System.out.println(nome + ": squawk!"); }
    @Override public void comer() { System.out.println(nome + " está comendo peixes e krill."); }
    @Override public void nadar() { System.out.println(nome + " está nadando com elegância."); }
    @Override public void cacar() { System.out.println(nome + " está caçando Krill no gelo."); }
}
