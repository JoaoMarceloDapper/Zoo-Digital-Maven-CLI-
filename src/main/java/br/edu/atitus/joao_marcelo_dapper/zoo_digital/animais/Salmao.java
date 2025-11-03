package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Nadador;

public class Salmao extends Peixe implements Nadador {
    public Salmao(String nome, int idade) { super(nome, idade, "Salmão"); }
    @Override public void emitirSom() { System.out.println(nome + ": *splah*"); }
    @Override public void comer() { System.out.println(nome + " come insetos aquáticos e pequenos crustáceos."); }
    @Override public void nadar() { System.out.println(nome + " nada rio acima durante a migração."); }
}
