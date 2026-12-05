package br.com.devstore.model;

import br.com.devstore.interfaces.Promocional;
import br.com.devstore.interfaces.Vendavel;

public abstract class Produto implements Vendavel, Promocional {
    private int codigo;
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(int codigo, String nome, double preco, int quantidade) {
        setCodigo(codigo);
        setNome(nome);
        setPreco(preco);
        setQuantidade(quantidade);
    }

    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) {
        if (codigo <= 0) throw new IllegalArgumentException("O código deve ser maior que zero.");
        this.codigo = codigo;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome não pode ficar vazio.");
        this.nome = nome.trim();
    }

    public double getPreco() { return preco; }
    public void setPreco(double preco) {
        if (!Double.isFinite(preco) || preco < 0) throw new IllegalArgumentException("Preço inválido.");
        this.preco = preco;
    }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) {
        if (quantidade < 0) throw new IllegalArgumentException("Quantidade não pode ser negativa.");
        this.quantidade = quantidade;
    }

    public void adicionarQuantidade(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Informe uma quantidade positiva.");
        setQuantidade(getQuantidade() + quantidade);
    }

    public void baixarEstoque(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Informe uma quantidade positiva.");
        if (quantidade > this.quantidade) throw new IllegalArgumentException("Estoque insuficiente.");
        this.quantidade -= quantidade;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("Código: %d | %s | %s | Preço base: R$ %.2f | Estoque: %d",
                codigo, nome, getTipo(), preco, quantidade);
    }
}
