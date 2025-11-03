package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Nadador;
import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Jacare extends Reptil implements Nadador, Predador {
    public Jacare(String nome, int idade) { super(nome, idade, "Jacaré"); }
    @Override public void emitirSom() { System.out.println(nome + ": grunhido baixo"); }
    @Override public void comer() { System.out.println(nome + " arrasta sua presa para a água."); }
    @Override public void nadar() { System.out.println(nome + " nada silenciosamente na água."); }
    @Override public void cacar() { System.out.println(nome + " está caçando perto da margem."); }
}
