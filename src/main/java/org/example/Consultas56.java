package org.example;

import javax.persistence.*;
import java.util.List;

/**
 * Consultas 5 y 6: agregación con GROUP BY / HAVING y varias funciones de resumen.
 * Nota: ObjectDB 2.9 no soporta subconsultas en JPQL, por eso ambas se resuelven
 * con agregación en lugar de con una subconsulta.
 */
public class Consultas56 {

    /**
     * Consulta 5: gasto total por propietario, mostrando solo los que superan un
     * gasto mínimo.
     * - LEFT JOIN: cuenta todas las mascotas, aunque alguna no tenga visitas.
     * - GROUP BY p.nombre: una fila por propietario.
     * - HAVING: filtra después de agregar (a diferencia de WHERE, que filtra antes).
     * - ORDER BY SUM(...): ordena por el resultado de la agregación.
     */
    public static void consulta5(EntityManager em, double gastoMinimo) {
        try {
            List<Object[]> filas = em.createQuery(
                            "SELECT p.nombre, COUNT(DISTINCT m), COUNT(v), SUM(v.coste) " +
                            "FROM Propietario p " +
                            "LEFT JOIN p.mascotas m " +
                            "LEFT JOIN m.visitas v " +
                            "GROUP BY p.nombre " +
                            "HAVING SUM(v.coste) > :minimo " +
                            "ORDER BY SUM(v.coste) DESC",
                            Object[].class)
                    .setParameter("minimo", gastoMinimo)
                    .getResultList();

            System.out.println("\n--- Consulta 5: propietarios con gasto superior a " + gastoMinimo + "€ ---");
            for (Object[] fila : filas) {
                String nombre = (String) fila[0];
                long mascotas = ((Number) fila[1]).longValue();
                long visitas = ((Number) fila[2]).longValue();
                double total = ((Number) fila[3]).doubleValue();
                System.out.printf("%-15s %d mascota(s), %d visita(s), total: %.2f€%n",
                        nombre, mascotas, visitas, total);
            }
        } catch (PersistenceException e) {
            System.err.println("Error en consulta 5: " + e.getMessage());
        }
    }

    /**
     * Consulta 6: resumen por especie. Para cada especie calcula cuántas mascotas
     * tiene, cuántas visitas, el coste medio por visita, el coste máximo y el
     * gasto total.
     * - GROUP BY m.especie: agrupa por un atributo distinto al de la consulta 5.
     * - Varias funciones de agregación en la misma consulta (COUNT, AVG, MAX, SUM).
     * - HAVING COUNT(...) >= :min: descarta las especies con pocas mascotas.
     * - LEFT JOIN: las especies sin visitas también aparecen (con 0 visitas).
     */
    public static void consulta6(EntityManager em, int minMascotas) {
        try {
            List<Object[]> filas = em.createQuery(
                            "SELECT m.especie, COUNT(DISTINCT m), COUNT(v), AVG(v.coste), MAX(v.coste), SUM(v.coste) " +
                            "FROM Mascota m " +
                            "LEFT JOIN m.visitas v " +
                            "GROUP BY m.especie " +
                            "HAVING COUNT(DISTINCT m) >= :min " +
                            "ORDER BY COUNT(v) DESC, m.especie ASC",
                            Object[].class)
                    .setParameter("min", minMascotas)
                    .getResultList();

            System.out.println("\n--- Consulta 6: resumen por especie (mínimo " + minMascotas + " mascota/s) ---");
            for (Object[] fila : filas) {
                String especie = (String) fila[0];
                long mascotas = ((Number) fila[1]).longValue();
                long visitas = ((Number) fila[2]).longValue();
                System.out.printf("%-8s %d mascota(s), %d visita(s), coste medio %s, " +
                                "máximo %s, gasto total %s%n",
                        especie, mascotas, visitas,
                        euros(fila[3]), euros(fila[4]), euros(fila[5]));
            }
        } catch (PersistenceException e) {
            System.err.println("Error en consulta 6: " + e.getMessage());
        }
    }

    /** Formatea un agregado de coste que puede ser null (especies sin visitas). */
    private static String euros(Object valor) {
        return valor == null ? "0,00€" : String.format("%.2f€", ((Number) valor).doubleValue());
    }
}
