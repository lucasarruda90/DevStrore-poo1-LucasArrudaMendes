package br.com.devstore.repository;

import br.com.devstore.model.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaArquivo {
    private final Path caminho = Paths.get("dados", "estoque_devstore.txt");

    public void salvar(List<Produto> produtos) throws IOException {
        Path pasta = caminho.getParent();
        if (pasta != null) Files.createDirectories(pasta);
        try (BufferedWriter writer = Files.newBufferedWriter(caminho, StandardCharsets.UTF_8)) {
            for (Produto p : produtos) {
                String linha;
                if (p instanceof Eletronico) {
                    Eletronico e = (Eletronico) p;
                    linha = String.join("|", "E", s(e.getCodigo()), enc(e.getNome()),
                        s(e.getPreco()), s(e.getQuantidade()), s(e.getGarantiaMeses()),
                        enc(e.getVoltagem()), s(e.getTaxaImportacao()), s(e.getValorGarantia()));
                } else if (p instanceof Vestuario) {
                    Vestuario v = (Vestuario) p;
                    linha = String.join("|", "V", s(v.getCodigo()), enc(v.getNome()),
                        s(v.getPreco()), s(v.getQuantidade()), enc(v.getTamanho()),
                        enc(v.getMaterial()), enc(v.getCor()), s(v.getDescontoPromocional()));
                } else continue;
                writer.write(linha);
                writer.newLine();
            }
        }
    }

    public List<Produto> carregar() throws IOException {
        List<Produto> lista = new ArrayList<>();
        if (!Files.exists(caminho)) return lista;
        int numeroLinha = 0;
        try (BufferedReader reader = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                numeroLinha++;
                if (linha.trim().isEmpty()) continue;
                try {
                    String[] c = linha.split("\\\\|", -1);
                    if (c[0].equals("E") && c.length == 9) {
                        lista.add(new Eletronico(Integer.parseInt(c[1]), dec(c[2]),
                            Double.parseDouble(c[3]), Integer.parseInt(c[4]),
                            Integer.parseInt(c[5]), dec(c[6]), Double.parseDouble(c[7]),
                            Double.parseDouble(c[8])));
                    } else if (c[0].equals("V") && c.length == 9) {
                        lista.add(new Vestuario(Integer.parseInt(c[1]), dec(c[2]),
                            Double.parseDouble(c[3]), Integer.parseInt(c[4]), dec(c[5]),
                            dec(c[6]), dec(c[7]), Double.parseDouble(c[8])));
                    } else throw new IllegalArgumentException("Formato desconhecido.");
                } catch (RuntimeException ex) {
                    throw new IOException("Erro na linha " + numeroLinha + " do arquivo: " + ex.getMessage(), ex);
                }
            }
        }
        return lista;
    }

    private String s(Object valor) { return String.valueOf(valor); }
    private String enc(String valor) {
        return java.util.Base64.getEncoder().encodeToString(valor.getBytes(StandardCharsets.UTF_8));
    }
    private String dec(String valor) {
        return new String(java.util.Base64.getDecoder().decode(valor), StandardCharsets.UTF_8);
    }
}
