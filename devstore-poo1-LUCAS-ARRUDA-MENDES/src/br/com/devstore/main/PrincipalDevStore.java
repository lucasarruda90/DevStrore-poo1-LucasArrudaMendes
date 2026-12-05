package br.com.devstore.main;

import br.com.devstore.exception.*;
import br.com.devstore.model.*;
import br.com.devstore.repository.PersistenciaArquivo;
import br.com.devstore.service.*;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class PrincipalDevStore {
    private static final Scanner entrada = new Scanner(System.in);
    private static final GerenciadorEstoque estoque = new GerenciadorEstoque();
    private static final OrdenadorEstoque ordenador = new OrdenadorEstoque();
    private static final PersistenciaArquivo arquivo = new PersistenciaArquivo();

    public static void main(String[] args) {
        carregarAutomaticamente();
        int opcao;
        do {
            menu();
            opcao = lerInt("Escolha uma opção: ");
            try {
                switch (opcao) {
                    case 1: cadastrarEletronico(); break;
                    case 2: cadastrarVestuario(); break;
                    case 3: estoque.listarProdutos(); break;
                    case 4: buscarProduto(); break;
                    case 5: venderProduto(); break;
                    case 6: removerProduto(); break;
                    case 7: alocarProduto(); break;
                    case 8: estoque.exibirGalpao(); break;
                    case 9: ordenarPreco(); break;
                    case 10: ordenarNome(); break;
                    case 11: salvar(); break;
                    case 0:
                        salvar();
                        System.out.println("Sistema encerrado. Até mais!");
                        break;
                    default: System.out.println("Opção inválida.");
                }
            } catch (CodigoInvalidoException | EstoqueEsgotadoException |
                     IllegalArgumentException ex) {
                System.out.println("Atenção: " + ex.getMessage());
            }
        } while (opcao != 0);
        entrada.close();
    }

    private static void menu() {
        
        System.out.print("BEM VINDO AO DEVSTORE");
        System.out.println("\n========== DEVSTORE ==========");
        System.out.println("1 - Cadastrar eletrônico");
        System.out.println("2 - Cadastrar vestuário");
        System.out.println("3 - Listar produtos");
        System.out.println("4 - Buscar produto por código");
        System.out.println("5 - Vender produto");
        System.out.println("6 - Remover produto");
        System.out.println("7 - Alocar produto no galpão");
        System.out.println("8 - Exibir mapa do galpão");
        System.out.println("9 - Ordenar por preço ");
        System.out.println("10 - Ordenar por nome ");
        System.out.println("0 - Sair");
        System.out.println("==============================");
    }

    private static void cadastrarEletronico() throws CodigoInvalidoException {
        System.out.println("\n--- Cadastro de eletrônico ---");
        int codigo = lerInt("Código: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preço: ");
        int quantidade = lerInt("Quantidade: ");
        int garantia = lerInt("Garantia em meses: ");
        String voltagem = lerTexto("Voltagem (110V/220V/Bivolt): ");
        double taxa = lerDouble("Taxa de importação em % (0 a 100): ");
        double valorGarantia = lerDouble("Valor adicional da garantia (R$): ");
        estoque.cadastrarProduto(new Eletronico(codigo, nome, preco, quantidade,
                garantia, voltagem, taxa, valorGarantia));
        System.out.println("Eletrônico cadastrado com sucesso!");
    }

    private static void cadastrarVestuario() throws CodigoInvalidoException {
        System.out.println("\n--- Cadastro de vestuário ---");
        int codigo = lerInt("Código: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preço: ");
        int quantidade = lerInt("Quantidade: ");
        String tamanho = lerTexto("Tamanho (P/M/G/GG): ");
        String material = lerTexto("Material: ");
        String cor = lerTexto("Cor: ");
        double desconto = lerDouble("Desconto promocional em % (0 a 100): ");
        estoque.cadastrarProduto(new Vestuario(codigo, nome, preco, quantidade,
                tamanho, material, cor, desconto));
        System.out.println("Vestuário cadastrado com sucesso!");
    }

    private static void buscarProduto() throws CodigoInvalidoException {
        int codigo = lerInt("Código para buscar: ");
        System.out.println(estoque.buscarPorCodigo(codigo));
    }

    private static void venderProduto() throws CodigoInvalidoException, EstoqueEsgotadoException {
        int codigo = lerInt("Código do produto: ");
        int quantidade = lerInt("Quantidade para venda: ");
        Produto p = estoque.buscarPorCodigo(codigo);
        double total = p.calcularPrecoFinal() * quantidade;
        estoque.venderProduto(codigo, quantidade);
        System.out.printf("Venda registrada! Total: R$ %.2f%n", total);
    }

    private static void removerProduto() throws CodigoInvalidoException {
        estoque.removerProduto(lerInt("Código para remover: "));
        System.out.println("Produto removido.");
    }

    private static void alocarProduto() throws CodigoInvalidoException {
        int codigo = lerInt("Código do produto: ");
        int corredor = lerInt("Corredor (0 a 2): ");
        int prateleira = lerInt("Prateleira (0 a 3): ");
        estoque.alocarNoGalpao(codigo, corredor, prateleira);
        System.out.println("Produto alocado no galpão!");
    }

    private static void ordenarPreco() {
        List<Produto> lista = ordenador.ordenarPorPrecoBubble(estoque.getProdutos());
        System.out.println("\n--- Produtos por preço final (menor para maior) ---");
        for (Produto p : lista) System.out.println(p);
    }

    private static void ordenarNome() {
        List<Produto> lista = ordenador.ordenarPorNomeSelection(estoque.getProdutos());
        System.out.println("\n--- Produtos por nome (A-Z) ---");
        for (Produto p : lista) System.out.println(p);
    }

    private static void salvar() {
        try {
            arquivo.salvar(estoque.getProdutos());
            System.out.println("Dados salvos em dados/estoque_devstore.txt");
        } catch (IOException ex) {
            System.out.println("Não foi possível salvar: " + ex.getMessage());
        }
    }

    private static void carregarAutomaticamente() {
        try {
            List<Produto> lista = arquivo.carregar();
            estoque.substituirTodos(lista);
            if (!lista.isEmpty()) System.out.println(lista.size() + " produto(s) carregado(s).");
        } catch (IOException | CodigoInvalidoException ex) {
            System.out.println("Não foi possível carregar os dados: " + ex.getMessage());
        }
    }

    private static int lerInt(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try { return Integer.parseInt(entrada.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Digite um número inteiro válido."); }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                String valor = entrada.nextLine().trim().replace(",", ".");
                double numero = Double.parseDouble(valor);
                if (!Double.isFinite(numero)) throw new NumberFormatException();
                return numero;
            } catch (NumberFormatException ex) {
                System.out.println("Digite um número válido. Exemplo: 59,90");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = entrada.nextLine().trim();
            if (!valor.isEmpty()) return valor;
            System.out.println("Este campo não pode ficar vazio.");
        }
    }
}
