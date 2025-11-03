package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Gato extends Mamifero implements Predador {
    public Gato(String nome, int idade) { super(nome, idade, "Gato"); }
    @Override public void emitirSom() { System.out.println(nome + ": miau!"); }
    @Override public void comer() { System.out.println(nome + " está comendo ração úmida."); }
    @Override public void cacar() { System.out.println(nome + " está caçando um brinquedo imaginário."); }
}
