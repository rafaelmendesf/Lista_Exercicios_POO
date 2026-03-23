package Exercicio6;

public class TestaEdificio {
    public static void main(String[] args) {

        Edificio ed = new Edificio("Residencial Sol", "Rua A");

        ed.construirApartamento(101, 1);
        ed.construirApartamento(202, 2);

        ed.listarApartamentos();
    }
}