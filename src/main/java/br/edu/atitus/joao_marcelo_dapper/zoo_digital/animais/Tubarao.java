package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Tubarao extends Peixe implements Nadador, Predador {
    public Tubarao(String nome, int idade) { super(nome, idade, "Tubarao"); }
    @Override public void emitirSom() { System.out.println(nome + ": *silêncio ameaçador*"); }
    @Override public void comer() { System.out.println(nome + " devora sua presa no mar."); }
    @Override public void nadar() { System.out.println(nome + " nada velozmente pelo oceano."); }
    @Override public void cacar() { System.out.println(nome + " está caçando peixes menores."); }
}
