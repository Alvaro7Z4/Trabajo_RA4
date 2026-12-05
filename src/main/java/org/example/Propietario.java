package org.example;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/** Dueño de una o varias mascotas. */
@Entity
public class Propietario {
    @Id @GeneratedValue
    private Long id;
    private String nombre;
    private String telefono;

    // mappedBy: el lado "dueño" de la relación es Mascota.propietario
    @OneToMany(mappedBy = "propietario", cascade = CascadeType.PERSIST)
    private List<Mascota> mascotas = new ArrayList<>();

    public Propietario() {}  // obligatorio en JPA

    public Propietario(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    /** Mantiene coherentes los dos lados de la relación. */
    public void addMascota(Mascota m) {
        mascotas.add(m);
        m.setPropietario(this);
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public List<Mascota> getMascotas() { return mascotas; }

    @Override
    public String toString() { return "Propietario{" + nombre + ", tel=" + telefono + "}"; }
}