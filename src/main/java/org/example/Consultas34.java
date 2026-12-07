package org.example;

import javax.persistence.*;
import java.util.List;

/** Consultas 3 y 4: navegación entre objetos relacionados y filtros combinados. */
public class Consultas34 {

    /**
     * Consulta 3: visitas cuyo coste supera una cantidad mínima (parametrizada).
     * Navegamos desde Visita hasta el nombre de la Mascota (v.mascota.nombre)
     * sin necesidad de hacer JOIN explícito, aprovechando el modelo orientado a objetos.
     */
    public static void consulta3(EntityManager em, double costeMinimo) {
        try {
            List<Visita> lista = em.createQuery(
                            "SELECT v FROM Visita v WHERE v.coste > :minimo ORDER BY v.coste DESC", Visita.class)
                    .setParameter("minimo", costeMinimo)
                    .getResultList();
            System.out.println("\n--- Consulta 3: visitas con coste superior a " + costeMinimo + "€ ---");
            for (Visita v : lista) {
                System.out.println(v + " -> Mascota: " + v.getMascota().getNombre());
            }
        } catch (PersistenceException e) {
            System.err.println("Error en consulta 3: " + e.getMessage());
        }
    }

    /**
     * Consulta 4: mascotas mayores de cierta edad que pertenecen a un propietario concreto.
     * Usamos navegación por punto (m.propietario.nombre) y dos parámetros combinados con AND.
     */
    public static void consulta4(EntityManager em, String nombrePropietario, int edadMinima) {
        try {
            List<Mascota> lista = em.createQuery(
                            "SELECT m FROM Mascota m WHERE m.propietario.nombre = :prop AND m.edad >= :edad", Mascota.class)
                    .setParameter("prop", nombrePropietario)
                    .setParameter("edad", edadMinima)
                    .getResultList();
            System.out.println("\n--- Consulta 4: mascotas de " + nombrePropietario + " con " + edadMinima + " años o más ---");
            lista.forEach(System.out::println);
        } catch (PersistenceException e) {
            System.err.println("Error en consulta 4: " + e.getMessage());
        }
    }
}