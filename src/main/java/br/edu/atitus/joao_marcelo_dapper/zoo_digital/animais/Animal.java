package br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais;

public abstract class Animal {
    protected String nome;
    protected int idade;
    protected String especie;
    protected static int contador = 0;

    public Animal(String nome, int idade, String especie) {
        this.nome = nome;
        this.idade = idade;
        this.especie = especie;
        contador++;
    }

    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getEspecie() { return especie; }

    public static int getContador() { return contador; }

    public abstract void emitirSom();
    public abstract void comer();

    @Override
    public String toString() {
        return String.format("%s (Espécie: %s, Idade: %d)", nome, especie, idade);
    }
}
