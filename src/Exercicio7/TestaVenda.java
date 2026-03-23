package Exercicio7;

public class TestaVenda {
    public static void main(String[] args) {

        Produto p1 = new Produto(1, "Arroz", 20);
        Produto p2 = new Produto(2, "Feijão", 10);

        Cliente c = new Cliente(1, "Rafael");

        Venda v = new Venda(c);

        v.adicionarItem(1, 2, p1);
        v.adicionarItem(2, 1, p2);

        v.mostrarVenda();
    }
}