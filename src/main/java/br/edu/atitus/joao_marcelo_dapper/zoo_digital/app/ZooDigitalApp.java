package br.edu.atitus.joao_marcelo_dapper.zoo_digital.app;

import br.edu.atitus.joao_marcelo_dapper.zoo_digital.animais.*;
import br.edu.atitus.joao_marcelo_dapper.zoo_digital.comportamentos.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {
    private static final List<Animal> animais = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seed();
        int opc;
        do {
            mostrarMenu();
            opc = lerInt("Escolha uma opção: ");
            switch (opc) {
                case 1 -> cadastrarAnimal();
                case 2 -> listarTodos();
                case 3 -> listarCorredores();
                case 4 -> listarNadadores();
                case 5 -> listarVoadores();
                case 6 -> listarPredadores();
                case 7 -> System.out.println("Total de animais: " + Animal.getContador());
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opc != 0);
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== ZOO DIGITAL MAVEN (CLI) ===");
        System.out.println("1 - Cadastrar Animal");
        System.out.println("2 - Listar Todos Animais");
        System.out.println("3 - Listar Animais Corredores");
        System.out.println("4 - Listar Animais Nadadores");
        System.out.println("5 - Listar Animais Voadores");
        System.out.println("6 - Listar Animais Predadores");
        System.out.println("7 - Exibir Total de Animais");
        System.out.println("0 - Sair");
    }

    private static void cadastrarAnimal() {
        System.out.println("-- Cadastro de Animal --");
        System.out.println("Tipos disponíveis: Cachorro, Gato, Leao, Coelho, Pinguim, Arara, Falcao, Corvo, Tubarao, PeixeDourado, Atum, Salmao, Cobra, Jacare, Teiuxu, Tartaruga");
        String tipo = lerString("Digite o tipo: ").trim();
        String nome = lerString("Nome: ");
        int idade = lerInt("Idade: ");

        Animal a = null;
        switch (tipo.toLowerCase()) {
            case "cachorro" -> a = new Cachorro(nome, idade);
            case "gato" -> a = new Gato(nome, idade);
            case "leao", "leão" -> a = new Leao(nome, idade);
            case "coelho" -> a = new Coelho(nome, idade);
            case "pinguim" -> a = new Pinguim(nome, idade);
            case "arara" -> a = new Arara(nome, idade);
            case "falcao", "falcão" -> a = new Falcao(nome, idade);
            case "corvo" -> a = new Corvo(nome, idade);
            case "tubarao", "tubarão" -> a = new Tubarao(nome, idade);
            case "peixedourado", "peixe dourado", "peixe_dourado" -> a = new PeixeDourado(nome, idade);
            case "atum" -> a = new Atum(nome, idade);
            case "salmao", "salmão" -> a = new Salmao(nome, idade);
            case "cobra" -> a = new Cobra(nome, idade);
            case "jacare", "jacaré" -> a = new Jacare(nome, idade);
            case "teiuxu", "teiú", "teiu" -> a = new Teiuxu(nome, idade);
            case "tartaruga" -> a = new Tartaruga(nome, idade);
            default -> System.out.println("Tipo não reconhecido. Cadastro cancelado.");
        }

        if (a != null) {
            animais.add(a);
            System.out.println("Animal cadastrado: " + a);
        }
    }

    private static void listarTodos() {
        System.out.println("-- Lista de Animais --");
        for (Animal a : animais) {
            System.out.println(a);
            a.emitirSom();
            a.comer();
            System.out.println();
        }
    }

    private static void listarCorredores() {
        System.out.println("-- Animais Corredores --");
        for (Animal a : animais) {
            if (a instanceof Corredor) {
                System.out.println(a);
                ((Corredor) a).correr();
                System.out.println();
            }
        }
    }

    private static void listarNadadores() {
        System.out.println("-- Animais Nadadores --");
        for (Animal a : animais) {
            if (a instanceof Nadador) {
                System.out.println(a);
                ((Nadador) a).nadar();
                System.out.println();
            }
        }
    }

    private static void listarVoadores() {
        System.out.println("-- Animais Voadores --");
        for (Animal a : animais) {
            if (a instanceof Voador) {
                System.out.println(a);
                ((Voador) a).voar();
                System.out.println();
            }
        }
    }

    private static void listarPredadores() {
        System.out.println("-- Animais Predadores --");
        for (Animal a : animais) {
            if (a instanceof Predador) {
                System.out.println(a);
                ((Predador) a).cacar();
                System.out.println();
            }
        }
    }

    private static int lerInt(String msg) {
        System.out.print(msg);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Valor inválido. " + msg);
        }
        int v = sc.nextInt();
        sc.nextLine();
        return v;
    }

    private static String lerString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    private static void seed() {
        animais.add(new Cachorro("Rex", 5));
        animais.add(new Gato("Mimi", 3));
        animais.add(new Leao("Simba", 7));
        animais.add(new Coelho("Floquinho", 2));
        animais.add(new Pinguim("Pingu", 4));
        animais.add(new Arara("Ararinha", 6));
        animais.add(new Falcao("Falcãozinho", 4));
        animais.add(new Corvo("Corvin", 2));
        animais.add(new Tubarao("Tubar", 10));
        animais.add(new PeixeDourado("Douradinho", 1));
        animais.add(new Atum("Atumão", 3));
        animais.add(new Salmao("Sal", 2));
        animais.add(new Cobra("Cobrinha", 2));
        animais.add(new Jacare("Jacarédo", 12));
        animais.add(new Teiuxu("Teiu", 3));
        animais.add(new Tartaruga("Tarty", 80));
    }
}
