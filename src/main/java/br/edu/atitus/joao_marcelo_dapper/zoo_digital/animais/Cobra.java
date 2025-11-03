package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Cobra extends Reptil implements Predador {
    public Cobra(String nome, int idade) { super(nome, idade, "Cobra"); }
    @Override public void emitirSom() { System.out.println(nome + ": *silenciosa*"); }
    @Override public void comer() { System.out.println(nome + " engole sua presa inteira."); }
    @Override public void cacar() { System.out.println(nome + " está caçando roedores no mato."); }
}
