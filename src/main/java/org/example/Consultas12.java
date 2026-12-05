package org.example;

import javax.persistence.*;
import java.util.List;

/** Consultas 1 y 2: listado ordenado y consulta parametrizada. */
public class Consultas12 {

    /**
     * Consulta 1: todas las mascotas ordenadas alfabéticamente.
     * SELECT m FROM Mascota m  -> "m" es un alias de la entidad Mascota (no una tabla).
     * ORDER BY m.nombre        -> ordena por el atributo "nombre" del objeto.
     */
    public static void consulta1(EntityManager em) {
        try {
            List<Mascota> lista = em.createQuery(
                            "SELECT m FROM Mascota m ORDER BY m.nombre", Mascota.class)
                    .getResultList();
            System.out.println("\n--- Consulta 1: mascotas ordenadas por nombre ---");
            lista.forEach(System.out::println);
        } catch (PersistenceException e) {
            System.err.println("Error en consulta 1: " + e.getMessage());
        }
    }

    /**
     * Consulta 2: mascotas de una especie concreta (parametrizada).
     * :esp es un parámetro con nombre; se le da valor con setParameter,
     * lo que evita concatenar cadenas y es más seguro y claro.
     */
    public static void consulta2(EntityManager em, String especie) {
        try {
            List<Mascota> lista = em.createQuery(
                            "SELECT m FROM Mascota m WHERE m.especie = :esp", Mascota.class)
                    .setParameter("esp", especie)
                    .getResultList();
            System.out.println("\n--- Consulta 2: mascotas de especie " + especie + " ---");
            lista.forEach(System.out::println);
        } catch (PersistenceException e) {
            System.err.println("Error en consulta 2: " + e.getMessage());
        }
    }
}
