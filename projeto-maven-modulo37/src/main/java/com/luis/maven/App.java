package com.luis.maven;

import com.google.gson.Gson;
import org.apache.commons.lang3.StringUtils;

/**
 * Classe principal do projeto.
 * Demonstra o uso de bibliotecas de terceiros adicionadas via Maven.
 */
public class App {

    private static class Pessoa {
        private String nome;
        private int idade;

        public Pessoa(String nome, int idade) {
            this.nome = nome;
            this.idade = idade;
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Projeto Maven - Módulo 37 ---");
        System.out.println();

        // Exemplo 1: Utilizando Gson para manipulacao de JSON
        System.out.println("1. Demonstracao da biblioteca Gson:");
        Pessoa pessoa = new Pessoa("Luis", 30);
        Gson gson = new Gson();
        String json = gson.toJson(pessoa);
        System.out.println("Objeto Java convertido para JSON: " + json);
        System.out.println();

        // Exemplo 2: Utilizando Apache Commons Lang para utilidades de String
        System.out.println("2. Demonstracao da biblioteca Apache Commons Lang3:");
        String texto = "  Hello, world!  ";
        System.out.println("Texto original: '" + texto + "'");
        
        // Remove espacos em branco do inicio e fim
        String textoLimpo = StringUtils.trim(texto);
        System.out.println("Texto apos trim(): '" + textoLimpo + "'");

        // Verifica se uma string eh vazia ou nula
        boolean isVazio = StringUtils.isBlank(texto);
        System.out.println("O texto eh vazio ou nulo? " + isVazio);
        System.out.println();

        System.out.println("Projeto executado com sucesso!");
    }
}