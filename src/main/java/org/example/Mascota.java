package org.example;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/** Animal atendido en la clínica. */
@Entity
public class Mascota {
    @Id @GeneratedValue
    private Long id;
    private String nombre;
    private String especie;
    private int edad;
    private double peso;

    @ManyToOne
    private Propietario propietario;

    @OneToMany(mappedBy = "mascota", cascade = CascadeType.PERSIST)
    private List<Visita> visitas = new ArrayList<>();

    public Mascota() {}

    public Mascota(String nombre, String especie, int edad, double peso) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
    }

    public void addVisita(Visita v) {
        visitas.add(v);
        v.setMascota(this);
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public Propietario getPropietario() { return propietario; }
    public void setPropietario(Propietario p) { this.propietario = p; }
    public List<Visita> getVisitas() { return visitas; }

    @Override
    public String toString() {
        return "Mascota{" + nombre + ", " + especie + ", " + edad + " años, " + peso + " kg}";
    }
}