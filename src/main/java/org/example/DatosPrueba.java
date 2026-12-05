package org.example;

import javax.persistence.*;
import java.time.LocalDate;

/** Inserta datos de ejemplo en la base de datos. */
public class DatosPrueba {

    /** Borra todos los datos y vuelve a cargar los de ejemplo. */
    public static void cargar(GestorBD gestor) {
        EntityManager em = gestor.crearEntityManager();
        try {
            em.getTransaction().begin();

            // Limpieza para poder ejecutar el programa varias veces
            em.createQuery("DELETE FROM Visita").executeUpdate();
            em.createQuery("DELETE FROM Mascota").executeUpdate();
            em.createQuery("DELETE FROM Propietario").executeUpdate();

            // Propietario con 2 mascotas y visitas
            Propietario ana = new Propietario("Ana López", "600111222");
            Mascota toby = new Mascota("Toby", "Perro", 5, 12.5);
            Mascota luna = new Mascota("Luna", "Gato", 3, 4.2);
            toby.addVisita(new Visita(LocalDate.of(2026, 1, 10), "Vacuna", 35.0));
            toby.addVisita(new Visita(LocalDate.of(2026, 3, 2), "Revisión", 25.0));
            luna.addVisita(new Visita(LocalDate.of(2026, 2, 14), "Esterilización", 120.0));
            ana.addMascota(toby);
            ana.addMascota(luna);

            // Propietario con 1 mascota y una visita
            Propietario carlos = new Propietario("Carlos Ruiz", "611333444");
            Mascota rex = new Mascota("Rex", "Perro", 9, 30.0);
            rex.addVisita(new Visita(LocalDate.of(2026, 4, 5), "Dolor articular", 60.0));
            carlos.addMascota(rex);

            // Propietario con 2 mascotas, una sin visitas
            Propietario marta = new Propietario("Marta Gil", "622555666");
            Mascota kiwi = new Mascota("Kiwi", "Ave", 2, 0.1);
            Mascota nube = new Mascota("Nube", "Conejo", 4, 2.3);
            nube.addVisita(new Visita(LocalDate.of(2026, 5, 20), "Revisión dental", 40.0));
            marta.addMascota(kiwi);
            marta.addMascota(nube);

            // Objeto simple, sin relaciones
            Propietario sinMascotas = new Propietario("Pedro Sanz", "633777888");

            // Cascada PERSIST: guardar el propietario guarda mascotas y visitas
            em.persist(ana);
            em.persist(carlos);
            em.persist(marta);
            em.persist(sinMascotas);

            em.getTransaction().commit();
            System.out.println("[DatosPrueba] Datos cargados correctamente");
        } catch (PersistenceException e) {
            System.err.println("[DatosPrueba] Error: " + e.getMessage());
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }
}