package Exercicio2;

import java.time.LocalDate;

public class TestaBiblioteca {
    public static void main(String[] args) {

        Leitor leitor = new Leitor(1, "Carlos");
        Livro livro = new Livro(1, "Clean Code", "Robert C. Martin");

        LocalDate dataEmprestimo = LocalDate.now();
        LocalDate dataDevolucao = dataEmprestimo.plusDays(7);

        Emprestimo emprestimo = new Emprestimo(dataEmprestimo, dataDevolucao, leitor, livro);

        System.out.println(emprestimo);
    }
}