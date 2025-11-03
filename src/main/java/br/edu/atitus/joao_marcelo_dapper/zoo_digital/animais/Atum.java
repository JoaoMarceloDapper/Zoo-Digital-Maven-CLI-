package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Nadador;

public class Atum extends Peixe implements Nadador {
    public Atum(String nome, int idade) { super(nome, idade, "Atum"); }
    @Override public void emitirSom() { System.out.println(nome + ": *nada rápido*"); }
    @Override public void comer() { System.out.println(nome + " se alimenta de pequenos peixes."); }
    @Override public void nadar() { System.out.println(nome + " nada em cardume rapidamente."); }
}
