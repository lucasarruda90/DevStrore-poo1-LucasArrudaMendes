package br.com.devstore.service;

import br.com.devstore.model.Produto;
import java.util.ArrayList;
import java.util.List;

public class OrdenadorEstoque {
    public List<Produto> ordenarPorPrecoBubble(List<Produto> origem) {
        List<Produto> lista = new ArrayList<>(origem);
        for (int i = 0; i < lista.size() - 1; i++)
            for (int j = 0; j < lista.size() - 1 - i; j++)
                if (lista.get(j).calcularPrecoFinal() > lista.get(j + 1).calcularPrecoFinal()) {
                    Produto aux = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, aux);
                }
        return lista;
    }

    public List<Produto> ordenarPorNomeSelection(List<Produto> origem) {
        List<Produto> lista = new ArrayList<>(origem);
        for (int i = 0; i < lista.size() - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < lista.size(); j++)
                if (lista.get(j).getNome().compareToIgnoreCase(lista.get(menor).getNome()) < 0)
                    menor = j;
            Produto aux = lista.get(i);
            lista.set(i, lista.get(menor));
            lista.set(menor, aux);
        }
        return lista;
    }
}
