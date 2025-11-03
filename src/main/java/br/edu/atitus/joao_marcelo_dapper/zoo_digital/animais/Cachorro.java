package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Corredor;
import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Predador;

public class Cachorro extends Mamifero implements Corredor, Predador {
    public Cachorro(String nome, int idade) { super(nome, idade, "Cachorro"); }

    @Override public void emitirSom() { System.out.println(nome + ": au au!"); }
    @Override public void comer() { System.out.println(nome + " está comendo ração."); }
    @Override public void correr() { System.out.println(nome + " está correndo atrás da bola."); }
    @Override public void cacar() { System.out.println(nome + " está caçando a meia que roubou."); }
}
