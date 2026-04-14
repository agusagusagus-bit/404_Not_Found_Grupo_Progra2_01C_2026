package ejercicio3_cola_prioridad;

import ejercicio3_cola_prioridad.implementacion.ColaPrioridadDinamica;
import ejercicio3_cola_prioridad.interfaces.ColaPrioridadTDA;

public class Main {

    public static void main(String[] args) {
        ColaPrioridadTDA guardia = new ColaPrioridadDinamica();
        guardia.InicializarColaPrioridad();

        System.out.println("Pacientes que ingresan a la guardia:");
        System.out.println("Paciente 1 - Raspon leve       (prioridad 1)");
        System.out.println("Paciente 2 - Fractura de brazo (prioridad 50)");
        System.out.println("Paciente 3 - Paro cardiaco     (prioridad 100)");
        System.out.println();

        guardia.AcolarPrioridad(1, 1);
        guardia.AcolarPrioridad(2, 50);
        guardia.AcolarPrioridad(3, 100);

        System.out.println("Orden de atencion segun triage:");
        int turno = 1;
        while (!guardia.ColaVacia()) {
            System.out.println(turno + ". Paciente #" + guardia.Primero() + " - prioridad " + guardia.Prioridad());
            guardia.Desacolar();
            turno++;
        }
    }
}
