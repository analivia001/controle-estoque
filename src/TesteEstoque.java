
import controle.Estoque;
import modelo.Produto;
import modelo.ProdutoComum;
import modelo.ProdutoPerecivel;

public class TesteEstoque {

    public static void main(String[] args) {

        Estoque estoque = new Estoque();

        Produto p1 = new ProdutoComum(1, "Caderno", 15.0, 10);
        Produto p2 = new ProdutoPerecivel(2, "Leite", 5.0, 20, "20/12/2026");

        estoque.cadastrar(p1);
        estoque.cadastrar(p2);

        System.out.println("Produtos cadastrados:");

        for (Produto p : estoque.listar()) {
            System.out.println(p.getNome() + " - " + p.getDetalhes());
        }

        estoque.entrada(1, 5);
        System.out.println("Quantidade apos entrada: " + p1.getQuantidade());

        estoque.saida(1, 3);
        System.out.println("Quantidade apos saida: " + p1.getQuantidade());

        p1.setPreco(18.0);
        estoque.alterar(p1);
        System.out.println("Novo preco: " + estoque.buscar(1).getPreco());

        estoque.excluir(2);
        System.out.println("Produtos restantes: " + estoque.listar().size());

        try {
            estoque.saida(1, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
