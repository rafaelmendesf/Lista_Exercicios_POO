package Exercicio4;

public class TestaProjeto {
    public static void main(String[] args) {

        Programador p1 = new Programador(1, "Rafael", "Java");
        Programador p2 = new Programador(2, "Ana", "Python");

        Projeto projeto = new Projeto(1, "Sistema Web");

        projeto.adicionarProgramador(p1);
        projeto.adicionarProgramador(p2);

        projeto.listarProgramadores();
    }
}