package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Voador;
import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Falcao extends Ave implements Voador, Predador {
    public Falcao(String nome, int idade) { super(nome, idade, "Falcão"); }
    @Override public void emitirSom() { System.out.println(nome + ": piiiu!"); }
    @Override public void comer() { System.out.println(nome + " está comendo sua presa."); }
    @Override public void voar() { System.out.println(nome + " está planando em alta velocidade."); }
    @Override public void cacar() { System.out.println(nome + " está caçando roedores no campo."); }
}
