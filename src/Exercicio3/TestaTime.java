package Exercicio3;

public class TestaTime {
    public static void main(String[] args) {

        Atleta atleta1 = new Atleta(1, "Lucas", "Armador");
        Atleta atleta2 = new Atleta(2, "Pedro", "Pivô");

        Time time = new Time(1, "Franca Basquete", "Helinho");

        time.contratarAtleta(atleta1);
        time.contratarAtleta(atleta2);

        System.out.println("Atletas no time:");
        time.listarAtletas();

        time = null;

        System.out.println("\nTime foi deletado!");
        System.out.println("Atleta ainda existe:");

        System.out.println(atleta1);
    }
}