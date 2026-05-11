package org.example;

import java.time.LocalDate;
import java.time.LocalTime;

public class LojaBuilder {

    private Loja loja;

    public LojaBuilder(){
        this.loja = new Loja();
    }

    public Loja builder(){

        if (loja.getCnpj().equals("")){
             throw new IllegalArgumentException("CNPJ inavlido");
        }
        if (loja.getNome().equals("")){
            throw new IllegalArgumentException("Nome invalido");
        }
        return loja;
    }
    public LojaBuilder setNome(String nome) {
        loja.setNome(nome);
        return this;
    }

    public LojaBuilder setCnpj(String cnpj) {
        loja.setCnpj(cnpj);
        return this;
    }

    public LojaBuilder setDtaFundacao(LocalDate dtaFundacao) {
        loja.setDtaFundacao(dtaFundacao);
        return this;
    }

    public LojaBuilder setDtaCriacao(LocalDate dtaCriacao) {
        loja.setDtaCriacao(dtaCriacao);
        return this;
    }

    public LojaBuilder setHrAbertura(LocalTime hrAbertura) {
        loja.setHrAbertura(hrAbertura);
        return this;
    }

    public LojaBuilder setHrTermino(LocalTime hrTermino) {
        loja.setHrTermino(hrTermino);
        return this;
    }

    public LojaBuilder setEnderecoLogradouro(String enderecoLogradouro) {
        loja.setEnderecoLogradouro(enderecoLogradouro);
        return this;
    }

    public LojaBuilder setEnderecoNumero(int enderecoNumero) {
        loja.setEnderecoNumero(enderecoNumero);
        return this;
    }

    public LojaBuilder setEnderecoComplemento(String enderecoComplemento) {
        loja.setEnderecoComplemento(enderecoComplemento);
        return this;
    }

    public LojaBuilder setEnderecoBairro(String enderecoBairro) {
        loja.setEnderecoBairro(enderecoBairro);
        return this;
    }

    public LojaBuilder setEnderecoCidade(String enderecoCidade) {
        loja.setEnderecoCidade(enderecoCidade);
        return this;
    }

    public LojaBuilder setEnderecoUF(String enderecoUF) {
        loja.setEnderecoUF(enderecoUF);
        return this;
    }

    public LojaBuilder setCep(String cep) {
        loja.setCep(cep);
        return this;
    }

    public LojaBuilder setEmail(String email) {
        loja.setEmail(email);
        return this;
    }

    public LojaBuilder setCelular(String celular) {
        loja.setCelular(celular);
        return this;
    }

    public LojaBuilder setTelefone(String telefone) {
        loja.setTelefone(telefone);
        return this;
    }
    
}
