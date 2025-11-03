package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Corredor;

public class Coelho extends Mamifero implements Corredor {
    public Coelho(String nome, int idade) { super(nome, idade, "Coelho"); }
    @Override public void emitirSom() { System.out.println(nome + ": *som de coelho silencioso*"); }
    @Override public void comer() { System.out.println(nome + " está comendo cenoura."); }
    @Override public void correr() { System.out.println(nome + " está correndo rapidamente pelo campo."); }
}
