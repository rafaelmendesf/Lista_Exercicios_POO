package Exercicio2;

import java.time.LocalDate;

public class Emprestimo {
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private Leitor leitor;
    private Livro livro;

    public Emprestimo(LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista, Leitor leitor, Livro livro) {
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.leitor = leitor;
        this.livro = livro;
    }

    @Override
    public String toString() {
        return "Empréstimo realizado por: " + leitor.getNome() +
                "\nLivro: " + livro.getTitulo() +
                "\nData do empréstimo: " + dataEmprestimo +
                "\nDevolução prevista: " + dataDevolucaoPrevista;
    }
}