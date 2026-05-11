package org.example;

import java.time.LocalDate;
import java.time.LocalTime;

public class Loja {

    private String nome;
    private String cnpj;
    private LocalDate dtaFundacao;
    private LocalDate dtaCriacao;
    private LocalTime hrAbertura;
    private LocalTime hrTermino;
    private String enderecoLogradouro;
    private int enderecoNumero;
    private String enderecoComplemento;
    private String enderecoBairro;
    private String enderecoCidade;
    private String enderecoUF;
    private String cep;
    private String email;
    private String celular;
    private String telefone;

    public Loja (){
        this.cnpj= "";
        this.nome = "";
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public LocalDate getDtaFundacao() {
        return dtaFundacao;
    }

    public void setDtaFundacao(LocalDate dtaFundacao) {
        this.dtaFundacao = dtaFundacao;
    }

    public LocalDate getDtaCriacao() {
        return dtaCriacao;
    }

    public void setDtaCriacao(LocalDate dtaCriacao) {
        this.dtaCriacao = dtaCriacao;
    }

    public LocalTime getHrAbertura() {
        return hrAbertura;
    }

    public void setHrAbertura(LocalTime hrAbertura) {
        this.hrAbertura = hrAbertura;
    }

    public LocalTime getHrTermino() {
        return hrTermino;
    }

    public void setHrTermino(LocalTime hrTermino) {
        this.hrTermino = hrTermino;
    }

    public String getEnderecoLogradouro() {
        return enderecoLogradouro;
    }

    public void setEnderecoLogradouro(String enderecoLogradouro) {
        this.enderecoLogradouro = enderecoLogradouro;
    }

    public int getEnderecoNumero() {
        return enderecoNumero;
    }

    public void setEnderecoNumero(int enderecoNumero) {
        this.enderecoNumero = enderecoNumero;
    }

    public String getEnderecoComplemento() {
        return enderecoComplemento;
    }

    public void setEnderecoComplemento(String enderecoComplemento) {
        this.enderecoComplemento = enderecoComplemento;
    }

    public String getEnderecoBairro() {
        return enderecoBairro;
    }

    public void setEnderecoBairro(String enderecoBairro) {
        this.enderecoBairro = enderecoBairro;
    }

    public String getEnderecoCidade() {
        return enderecoCidade;
    }

    public void setEnderecoCidade(String enderecoCidade) {
        this.enderecoCidade = enderecoCidade;
    }

    public String getEnderecoUF() {
        return enderecoUF;
    }

    public void setEnderecoUF(String enderecoUF) {
        this.enderecoUF = enderecoUF;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
