package br.com.devstore.model;

public class Vestuario extends Produto {
    private String tamanho;
    private String material;
    private String cor;
    private double descontoPromocional;

    public Vestuario(int codigo, String nome, double preco, int quantidade,
                     String tamanho, String material, String cor, double descontoPromocional) {
        super(codigo, nome, preco, quantidade);
        setTamanho(tamanho);
        setMaterial(material);
        setCor(cor);
        setDescontoPromocional(descontoPromocional);
    }

    public String getTamanho() { return tamanho; }
    public void setTamanho(String valor) { tamanho = textoObrigatorio(valor, "tamanho"); }
    public String getMaterial() { return material; }
    public void setMaterial(String valor) { material = textoObrigatorio(valor, "material"); }
    public String getCor() { return cor; }
    public void setCor(String valor) { cor = textoObrigatorio(valor, "cor"); }
    public double getDescontoPromocional() { return descontoPromocional; }
    public void setDescontoPromocional(double valor) {
        if (valor < 0 || valor > 100) throw new IllegalArgumentException("Desconto deve estar entre 0 e 100.");
        descontoPromocional = valor;
    }
    private String textoObrigatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) throw new IllegalArgumentException("Informe " + campo + ".");
        return valor.trim();
    }

    @Override public double calcularDesconto() { return getPreco() * descontoPromocional / 100.0; }
    @Override public double calcularPrecoFinal() { return getPreco() - calcularDesconto(); }
    @Override public String getTipo() { return "Vestuário"; }

    @Override public String toString() {
        return super.toString() + String.format(
                " | Tamanho: %s | Material: %s | Cor: %s | Desconto: %.1f%% | Preço final: R$ %.2f",
                tamanho, material, cor, descontoPromocional, calcularPrecoFinal());
    }
}
