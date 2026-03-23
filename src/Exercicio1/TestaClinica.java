package Exercicio1;

import java.time.LocalDateTime;

public class TestaClinica {
    public static void main(String[] args) {

        Medico medico = new Medico(1, "Dr. João", "Cardiologia");
        Paciente paciente = new Paciente(1, "Maria", "123.456.789-00");

        LocalDateTime dataConsulta = LocalDateTime.of(2026, 5, 20, 14, 30);

        Consulta consulta = new Consulta(dataConsulta, 250.0, medico, paciente);

        System.out.println(consulta);
    }
}