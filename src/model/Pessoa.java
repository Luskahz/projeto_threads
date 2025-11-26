/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

/**
 *
 * @author cg3034186
 */
public class Pessoa {
    private String cpf;
    private String nome;
    private String endereco;
    private int idade;
    private float altura;
    private String dataNascimento;

    public Pessoa(String cpf, String nome, String endereço, int idade, float altura, String dataNascimento) {
        this.cpf = cpf;
        this.nome = nome;
        this.endereco = endereço;
        this.idade = idade;
        this.altura = altura;
        this.dataNascimento = dataNascimento;
    }
    public Pessoa() {
    }
    public String getCpf() {
        return cpf;
    }
    public String getNome() {
        return nome;
    }
    public String getEndereço() {
        return endereco;
    }
    public int getIdade() {
        return idade;
    }
    public float getAltura() {
        return altura;
    }
    public String getDataNascimento() {
        return dataNascimento;
    }
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setEndereço(String endereço) {
        this.endereco = endereço;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    public void setAltura(float altura) {
        this.altura = altura;
    }
    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
    
    
    public String linhaToSave(){
        return this.cpf + "," +
                this.nome+ "," +
                this.endereco+ "," +
                this.idade+ "," +
                this.altura+ "," +
                this.dataNascimento + ";";
    }
    
}
