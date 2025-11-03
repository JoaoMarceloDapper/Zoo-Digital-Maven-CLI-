package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Nadador;

public class Tartaruga extends Reptil implements Nadador {
    public Tartaruga(String nome, int idade) { super(nome, idade, "Tartaruga"); }
    @Override public void emitirSom() { System.out.println(nome + ": *som calmo*"); }
    @Override public void comer() { System.out.println(nome + " mastiga algas e plantas aquáticas."); }
    @Override public void nadar() { System.out.println(nome + " nada devagar mas com firmeza."); }
}
