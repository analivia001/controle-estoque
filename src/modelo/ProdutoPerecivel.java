
package modelo;

public class ProdutoPerecivel extends Produto {

    private String validade;

    public ProdutoPerecivel(int codigo, String nome, double preco,
                            int quantidade, String validade) {
        super(codigo, nome, preco, quantidade);
        this.validade = validade;
    }

    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    @Override
    public String getTipo() {
        return "Perecivel";
    }

    @Override
    public String getDetalhes() {
        return "Validade: " + validade;
    }
}
