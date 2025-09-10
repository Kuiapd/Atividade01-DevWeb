/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifnmg.aluno.pdss8.pablodanielapp1.classes;

/**
 *
 * @author PABLO DANIEL
 */
public class Formulario {

    private String nome;
    private String email;
    private int idade;
    private String senha;

    public Formulario(String nome, String email, int idade, String senha) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.senha = senha;
    }

    public boolean validar() {
        return validarNome() && validarEmail() && validarIdade() && validarSenha();
    }

    public String getErros() {
        if (!validarNome()) return "Nome não pode estar vazio!";
        if (!validarEmail()) return "Email inválido!";
        if (!validarIdade()) return "Idade deve ser maior ou igual a 18!";
        if (!validarSenha()) return "Senha deve ter pelo menos 6 caracteres!";
        return null;
    }

    private boolean validarNome() {
        return nome != null && !nome.trim().isEmpty();
    }

    private boolean validarEmail() {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    private boolean validarIdade() {
        return idade >= 18;
    }

    private boolean validarSenha() {
        return senha != null && senha.length() >= 6;
    }
}
