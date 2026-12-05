package org.example;

import javax.persistence.EntityManager;

public class Main {
    public static void main(String[] args) {
        GestorBD gestor = new GestorBD();
        try {
            gestor.abrir();
            DatosPrueba.cargar(gestor);

            EntityManager em = gestor.crearEntityManager();
            try {
                Consultas12.consulta1(em);
                Consultas12.consulta2(em, "Perro");
            } finally {
                em.close();
            }
        } finally {
            gestor.cerrar();
        }
    }
}