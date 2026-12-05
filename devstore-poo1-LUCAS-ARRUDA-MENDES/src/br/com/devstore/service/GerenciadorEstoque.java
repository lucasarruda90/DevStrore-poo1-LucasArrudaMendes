package br.com.devstore.service;

import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorEstoque {
    private final ArrayList<Produto> produtos = new ArrayList<>();
    private final Produto[][] galpao = new Produto[3][4];


    public void cadastrarProduto(Produto produto) throws CodigoInvalidoException {


    if (produto == null) {
        throw new IllegalArgumentException("Produto não informado.");
    }



    if (localizarOuNull(produto.getCodigo()) != null) {
        throw new CodigoInvalidoException("Já existe produto com esse código.");
    }



    produtos.add(produto);
}


    public Produto buscarPorCodigo(int codigo) throws CodigoInvalidoException {
        for (Produto p : produtos) if (p.getCodigo() == codigo) return p;
        throw new CodigoInvalidoException("Não existe produto com código " + codigo + ".");
    }


    public Produto localizarOuNull(int codigo) {
        for (Produto p : produtos) if (p.getCodigo() == codigo) return p;
        return null;
    }
    

    public void removerProduto(int codigo) throws CodigoInvalidoException {
        Produto p = localizarOuNull(codigo);
        if (p == null) throw new CodigoInvalidoException("Produto não encontrado.");
        produtos.remove(p);
        for (int i = 0; i < galpao.length; i++)
            for (int j = 0; j < galpao[i].length; j++)
                if (galpao[i][j] == p) galpao[i][j] = null;
    }

    public void venderProduto(int codigo, int quantidade)
            throws CodigoInvalidoException, EstoqueEsgotadoException {
        Produto p = localizarOuNull(codigo);
        if (p == null) throw new CodigoInvalidoException("Produto não encontrado.");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva.");
        if (quantidade > p.getQuantidade())
            throw new EstoqueEsgotadoException("Estoque insuficiente. Disponível: " + p.getQuantidade());
        p.baixarEstoque(quantidade);
    }

    public void alocarNoGalpao(int codigo, int corredor, int prateleira)
            throws CodigoInvalidoException {
        Produto p = buscarPorCodigo(codigo);
        if (corredor < 0 || corredor >= galpao.length ||
            prateleira < 0 || prateleira >= galpao[0].length)
            throw new IllegalArgumentException("Posição inválida. Corredores: 0 a 2; prateleiras: 0 a 3.");
        if (galpao[corredor][prateleira] != null)
            throw new IllegalArgumentException("Essa prateleira já está ocupada.");
        for (Produto[] linha : galpao)
            for (Produto item : linha)
                if (item == p) throw new IllegalArgumentException("Produto já está alocado no galpão.");
        galpao[corredor][prateleira] = p;
    }

    public void exibirGalpao() {
        System.out.println("\n--- MAPA DO GALPÃO (corredores x prateleiras) ---");
        for (int i = 0; i < galpao.length; i++) {
            System.out.print("Corredor " + i + ": ");
            for (int j = 0; j < galpao[i].length; j++) {
                Produto p = galpao[i][j];
                System.out.print("[P" + j + ": " + (p == null ? "vazia" : p.getNome() + " (#" + p.getCodigo() + ")") + "] ");
            }
            System.out.println();
        }
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) { System.out.println("Nenhum produto cadastrado."); return; }
        for (Produto p : produtos) System.out.println(p);
    }

    public List<Produto> getProdutos() { return new ArrayList<>(produtos); }

    public void substituirTodos(List<Produto> lista) throws CodigoInvalidoException {
        produtos.clear();
        for (Produto p : lista) cadastrarProduto(p);
        for (int i = 0; i < galpao.length; i++)
            for (int j = 0; j < galpao[i].length; j++) galpao[i][j] = null;
    }
}
