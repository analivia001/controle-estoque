
package modelo;

public class ProdutoComum extends Produto {

    public ProdutoComum(int codigo, String nome, double preco, int quantidade) {
        super(codigo, nome, preco, quantidade);
    }

    @Override
    public String getTipo() {
        return "Comum";
    }

    @Override
    public String getDetalhes() {
        return "Produto sem controle de validade.";
    }
}
