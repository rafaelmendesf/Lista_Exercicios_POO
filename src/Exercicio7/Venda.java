package Exercicio7;

import java.util.ArrayList;

public class Venda {
    private Cliente cliente;
    private ArrayList<ItemVenda> itens;

    public Venda(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(int id, int qtd, Produto p) {
        itens.add(new ItemVenda(id, qtd, p));
    }

    public void mostrarVenda() {
        System.out.println("Cliente: " + cliente.getNome());
        for (ItemVenda i : itens) {
            System.out.println(i);
        }
    }
}