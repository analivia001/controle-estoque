
package controle;

import java.util.ArrayList;
import modelo.Produto;

public class Estoque {

    private ArrayList<Produto> produtos = new ArrayList<>();

    public void cadastrar(Produto produto) {

        validar(produto);

        if (buscar(produto.getCodigo()) != null) {
            throw new IllegalArgumentException("Codigo ja cadastrado.");
        }

        produtos.add(produto);
    }

    public Produto buscar(int codigo) {

        for (Produto produto : produtos) {
            if (produto.getCodigo() == codigo) {
                return produto;
            }
        }

        return null;
    }

    public ArrayList<Produto> listar() {
        return new ArrayList<>(produtos);
    }

    public void alterar(Produto produto) {

        validar(produto);

        Produto antigo = buscar(produto.getCodigo());

        if (antigo == null) {
            throw new IllegalArgumentException("Produto nao encontrado.");
        }

        int posicao = produtos.indexOf(antigo);
        produtos.set(posicao, produto);
    }

    public void excluir(int codigo) {

        Produto produto = buscar(codigo);

        if (produto == null) {
            throw new IllegalArgumentException("Produto nao encontrado.");
        }

        produtos.remove(produto);
    }

    public void entrada(int codigo, int quantidade) {

        Produto produto = buscar(codigo);

        if (produto == null) {
            throw new IllegalArgumentException("Produto nao encontrado.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade invalida.");
        }

        produto.setQuantidade(produto.getQuantidade() + quantidade);
    }

    public void saida(int codigo, int quantidade) {

        Produto produto = buscar(codigo);

        if (produto == null) {
            throw new IllegalArgumentException("Produto nao encontrado.");
        }

        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade invalida.");
        }

        if (quantidade > produto.getQuantidade()) {
            throw new IllegalArgumentException("Estoque insuficiente.");
        }

        produto.setQuantidade(produto.getQuantidade() - quantidade);
    }

    private void validar(Produto produto) {

        if (produto.getCodigo() <= 0) {
            throw new IllegalArgumentException("Codigo invalido.");
        }

        if (produto.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do produto.");
        }

        if (!Double.isFinite(produto.getPreco()) || produto.getPreco() <= 0) {
            throw new IllegalArgumentException("Preco invalido.");
        }

        if (produto.getQuantidade() < 0) {
            throw new IllegalArgumentException("Quantidade invalida.");
        }
    }
}
