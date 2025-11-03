package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Leao extends Mamifero implements Predador {
    public Leao(String nome, int idade) { super(nome, idade, "Leão"); }
    @Override public void emitirSom() { System.out.println(nome + ": roar!"); }
    @Override public void comer() { System.out.println(nome + " devora sua carne."); }
    @Override public void cacar() { System.out.println(nome + " está caçando na savana."); }
}
