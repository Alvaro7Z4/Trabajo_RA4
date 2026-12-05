package org.example;

import javax.persistence.*;
import java.time.LocalDate;

/** Visita de una mascota a la clínica. */
@Entity
public class Visita {
    @Id @GeneratedValue
    private Long id;
    private LocalDate fecha;
    private String motivo;
    private double coste;

    @ManyToOne
    private Mascota mascota;

    public Visita() {}

    public Visita(LocalDate fecha, String motivo, double coste) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.coste = coste;
    }

    public Long getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public String getMotivo() { return motivo; }
    public double getCoste() { return coste; }
    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota m) { this.mascota = m; }

    @Override
    public String toString() { return "Visita{" + fecha + ", " + motivo + ", " + coste + "€}"; }
}