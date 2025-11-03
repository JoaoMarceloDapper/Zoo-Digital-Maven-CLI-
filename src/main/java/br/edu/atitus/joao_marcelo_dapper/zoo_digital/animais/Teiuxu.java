package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.Corredor;

public class Teiuxu extends Reptil implements Corredor {
    public Teiuxu(String nome, int idade) { super(nome, idade, "Teiú"); }
    @Override public void emitirSom() { System.out.println(nome + ": *chiado*"); }
    @Override public void comer() { System.out.println(nome + " se alimenta de insetos e pequenos vertebrados."); }
    @Override public void correr() { System.out.println(nome + " corre agilmente entre as pedras."); }
}
