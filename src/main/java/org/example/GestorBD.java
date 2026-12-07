package org.example;

import javax.persistence.*;

/**
 * Gestiona la apertura y cierre de la base de datos ObjectDB.
 * Si el fichero .odb no existe, se crea automáticamente.
 */
public class GestorBD {
    /** Nombre de la unidad de persistencia definida en META-INF/persistence.xml. */
    private static final String UNIDAD = "clinica";
    private static final String RUTA = "objectdb:clinica.odb";
    private EntityManagerFactory emf;

    /** Abre (o crea) la base de datos. */
    public void abrir() {
        try {
            emf = Persistence.createEntityManagerFactory(UNIDAD);
            System.out.println("[BD] Base de datos abierta: " + RUTA);
        } catch (PersistenceException e) {
            System.err.println("[BD] Error al abrir la base de datos: " + e.getMessage());
            throw e;
        }
    }

    /** Devuelve un nuevo EntityManager. Quien lo pida debe cerrarlo. */
    public EntityManager crearEntityManager() {
        if (emf == null || !emf.isOpen()) {
            throw new IllegalStateException("La base de datos no está abierta");
        }
        return emf.createEntityManager();
    }

    /** Cierra la base de datos. */
    public void cerrar() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("[BD] Base de datos cerrada");
        }
    }
}