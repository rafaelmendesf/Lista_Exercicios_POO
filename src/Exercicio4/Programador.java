package Exercicio4;

public class Programador {
    private int id;
    private String nome;
    private String linguagemPrincipal;

    public Programador(int id, String nome, String linguagemPrincipal) {
        this.id = id;
        this.nome = nome;
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public String toString() {
        return nome + " - " + linguagemPrincipal;
    }
}