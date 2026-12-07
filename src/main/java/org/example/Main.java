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
                Consultas34.consulta3(em, 30.0);
                Consultas34.consulta4(em, "Ana López", 4);
                Consultas56.consulta5(em, 50.0);
                Consultas56.consulta6(em, 1);
            } finally {
                em.close();
            }
        } finally {
            gestor.cerrar();
        }
    }
}