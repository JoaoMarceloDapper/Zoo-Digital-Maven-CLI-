package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Nadador;

public class PeixeDourado extends Peixe implements Nadador {
    public PeixeDourado(String nome, int idade) { super(nome, idade, "Peixe Dourado"); }
    @Override public void emitirSom() { System.out.println(nome + ": *bolhas*"); }
    @Override public void comer() { System.out.println(nome + " come ração para peixes."); }
    @Override public void nadar() { System.out.println(nome + " nada calmamente no aquário."); }
}
