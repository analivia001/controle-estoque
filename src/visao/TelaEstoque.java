
package visao;

import controle.Estoque;
import modelo.Produto;
import modelo.ProdutoComum;
import modelo.ProdutoPerecivel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaEstoque extends JFrame {

    private Estoque estoque = new Estoque();

    private JTextField campoCodigo = new JTextField();
    private JTextField campoNome = new JTextField();
    private JTextField campoPreco = new JTextField();
    private JTextField campoQuantidade = new JTextField();
    private JTextField campoValidade = new JTextField();

    private JComboBox<String> campoTipo =
            new JComboBox<>(new String[]{"Comum", "Perecivel"});

    private DefaultTableModel modeloTabela = new DefaultTableModel(
            new String[]{"Codigo", "Nome", "Preco", "Quantidade",
                         "Tipo", "Detalhes"}, 0) {

        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private JTable tabela = new JTable(modeloTabela);

    public TelaEstoque() {

        setTitle("Sistema de Controle de Estoque");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formulario = new JPanel(new GridLayout(6, 2, 5, 5));

        formulario.add(new JLabel("Codigo:"));
        formulario.add(campoCodigo);

        formulario.add(new JLabel("Nome:"));
        formulario.add(campoNome);

        formulario.add(new JLabel("Preco:"));
        formulario.add(campoPreco);

        formulario.add(new JLabel("Quantidade:"));
        formulario.add(campoQuantidade);

        formulario.add(new JLabel("Tipo:"));
        formulario.add(campoTipo);

        formulario.add(new JLabel("Validade:"));
        formulario.add(campoValidade);

        campoValidade.setEnabled(false);

        campoTipo.addActionListener(e -> {
            boolean perecivel = campoTipo.getSelectedIndex() == 1;
            campoValidade.setEnabled(perecivel);

            if (!perecivel) {
                campoValidade.setText("");
            }
        });

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnAlterar = new JButton("Alterar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnEntrada = new JButton("Entrada");
        JButton btnSaida = new JButton("Saida");

        JPanel botoes = new JPanel();

        botoes.add(btnCadastrar);
        botoes.add(btnAlterar);
        botoes.add(btnExcluir);
        botoes.add(btnLimpar);
        botoes.add(btnEntrada);
        botoes.add(btnSaida);

        JPanel painelSuperior = new JPanel(new BorderLayout());

        painelSuperior.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10));

        painelSuperior.add(formulario, BorderLayout.CENTER);
        painelSuperior.add(botoes, BorderLayout.SOUTH);

        add(painelSuperior, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        btnCadastrar.addActionListener(e -> cadastrar());
        btnAlterar.addActionListener(e -> alterar());
        btnExcluir.addActionListener(e -> excluir());
        btnLimpar.addActionListener(e -> limpar());

        btnEntrada.addActionListener(e -> movimentar(true));
        btnSaida.addActionListener(e -> movimentar(false));

        tabela.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {
                selecionarProduto();
            }
        });
    }

    private Produto criarProduto() {

        int codigo = Integer.parseInt(campoCodigo.getText().trim());

        String nome = campoNome.getText().trim();

        double preco = Double.parseDouble(
                campoPreco.getText().trim().replace(",", "."));

        int quantidade = Integer.parseInt(
                campoQuantidade.getText().trim());

        if (campoTipo.getSelectedIndex() == 1) {

            String validade = campoValidade.getText().trim();

            if (validade.isEmpty()) {
                throw new IllegalArgumentException(
                        "Informe a validade do produto.");
            }

            return new ProdutoPerecivel(
                    codigo, nome, preco, quantidade, validade);
        }

        return new ProdutoComum(codigo, nome, preco, quantidade);
    }

    private void cadastrar() {

        try {

            estoque.cadastrar(criarProduto());

            atualizarTabela();
            limpar();

            JOptionPane.showMessageDialog(
                    this, "Produto cadastrado com sucesso!");

        } catch (NumberFormatException e) {

            mostrarErro("Informe valores numericos validos.");

        } catch (IllegalArgumentException e) {

            mostrarErro(e.getMessage());
        }
    }

    private void alterar() {

        try {

            estoque.alterar(criarProduto());

            atualizarTabela();
            limpar();

            JOptionPane.showMessageDialog(
                    this, "Produto alterado com sucesso!");

        } catch (NumberFormatException e) {

            mostrarErro("Informe valores numericos validos.");

        } catch (IllegalArgumentException e) {

            mostrarErro(e.getMessage());
        }
    }

    private void excluir() {

        try {

            int codigo = Integer.parseInt(
                    campoCodigo.getText().trim());

            int resposta = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja excluir este produto?",
                    "Confirmacao",
                    JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {

                estoque.excluir(codigo);

                atualizarTabela();
                limpar();

                JOptionPane.showMessageDialog(
                        this, "Produto excluido com sucesso!");
            }

        } catch (NumberFormatException e) {

            mostrarErro("Informe ou selecione um codigo valido.");

        } catch (IllegalArgumentException e) {

            mostrarErro(e.getMessage());
        }
    }

    private void movimentar(boolean entrada) {

        try {

            int codigo = Integer.parseInt(
                    campoCodigo.getText().trim());

            String valor = JOptionPane.showInputDialog(
                    this, "Informe a quantidade:");

            if (valor == null) {
                return;
            }

            int quantidade = Integer.parseInt(valor.trim());

            if (entrada) {
                estoque.entrada(codigo, quantidade);
            } else {
                estoque.saida(codigo, quantidade);
            }

            atualizarTabela();
            limpar();

            JOptionPane.showMessageDialog(
                    this, "Estoque atualizado com sucesso!");

        } catch (NumberFormatException e) {

            mostrarErro("Informe valores numericos validos.");

        } catch (IllegalArgumentException e) {

            mostrarErro(e.getMessage());
        }
    }

    private void atualizarTabela() {

        modeloTabela.setRowCount(0);

        for (Produto produto : estoque.listar()) {

            modeloTabela.addRow(new Object[]{
                    produto.getCodigo(),
                    produto.getNome(),
                    produto.getPreco(),
                    produto.getQuantidade(),
                    produto.getTipo(),
                    produto.getDetalhes()
            });
        }
    }

    private void selecionarProduto() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            return;
        }

        int codigo = (int) modeloTabela.getValueAt(linha, 0);

        Produto produto = estoque.buscar(codigo);

        if (produto == null) {
            return;
        }

        campoCodigo.setText(String.valueOf(produto.getCodigo()));
        campoCodigo.setEditable(false);

        campoNome.setText(produto.getNome());

        campoPreco.setText(String.valueOf(produto.getPreco()));

        campoQuantidade.setText(
                String.valueOf(produto.getQuantidade()));

        campoTipo.setSelectedItem(produto.getTipo());

        if (produto instanceof ProdutoPerecivel) {

            ProdutoPerecivel perecivel = (ProdutoPerecivel) produto;

            campoValidade.setText(perecivel.getValidade());

        } else {

            campoValidade.setText("");
        }
    }

    private void limpar() {

        tabela.clearSelection();

        campoCodigo.setEditable(true);
        campoCodigo.setText("");
        campoNome.setText("");
        campoPreco.setText("");
        campoQuantidade.setText("");
        campoTipo.setSelectedIndex(0);
        campoValidade.setText("");

        campoCodigo.requestFocus();
    }

    private void mostrarErro(String mensagem) {

        JOptionPane.showMessageDialog(
                this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TelaEstoque tela = new TelaEstoque();
            tela.setVisible(true);
        });
    }
}
