package br.com.devstore.model;

public class Eletronico extends Produto {
    private int garantiaMeses;
    private String voltagem;
    private double taxaImportacao;
    private double valorGarantia;

    public Eletronico(int codigo, String nome, double preco, int quantidade,
                      int garantiaMeses, String voltagem,
                      double taxaImportacao, double valorGarantia) {
        super(codigo, nome, preco, quantidade);
        setGarantiaMeses(garantiaMeses);
        setVoltagem(voltagem);
        setTaxaImportacao(taxaImportacao);
        setValorGarantia(valorGarantia);
    }

    public int getGarantiaMeses() { return garantiaMeses; }
    public void setGarantiaMeses(int valor) {
        if (valor < 0) throw new IllegalArgumentException("Garantia não pode ser negativa.");
        garantiaMeses = valor;
    }
    public String getVoltagem() { return voltagem; }
    public void setVoltagem(String valor) {
        if (valor == null || valor.trim().isEmpty()) throw new IllegalArgumentException("Informe a voltagem.");
        voltagem = valor.trim();
    }
    public double getTaxaImportacao() { return taxaImportacao; }
    public void setTaxaImportacao(double valor) {
        if (valor < 0 || valor > 100) throw new IllegalArgumentException("Taxa deve estar entre 0 e 100.");
        taxaImportacao = valor;
    }
    public double getValorGarantia() { return valorGarantia; }
    public void setValorGarantia(double valor) {
        if (valor < 0) throw new IllegalArgumentException("Valor da garantia não pode ser negativo.");
        valorGarantia = valor;
    }

    @Override public double calcularDesconto() { return 0.0; }
    @Override public double calcularPrecoFinal() {
        return getPreco() + (getPreco() * taxaImportacao / 100.0) + valorGarantia;
    }
    @Override public String getTipo() { return "Eletrônico"; }

    @Override public String toString() {
        return super.toString() + String.format(
                " | Garantia: %d meses | Voltagem: %s | Preço final: R$ %.2f",
                garantiaMeses, voltagem, calcularPrecoFinal());
    }
}
