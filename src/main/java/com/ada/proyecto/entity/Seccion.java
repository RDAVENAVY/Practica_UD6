package com.ada.proyecto.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "seccion")
public class Seccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seccion")
    private int idSeccion;

    @Column(name = "nombre_categoria", length = 100, nullable = false)
    private String nombreCategoria;

    @Column(name = "nombre", length = 100, unique = true, nullable = false)
    private String nombre;

    @Column(name = "descripcion", length = 125)
    private String descripcion;

    @Column(name = "dimensiones")
    private int dimensiones;

    @Column(name = "ocupacion")
    private int ocupacion;

    @Column(name = "capacidad")
    private int capacidad;

    @Column(name = "capacidad_de_pale")
    private int capacidadDePale;

    // Entidad propietaria (N:1): contiene la clave ajena id_almacen
    @ManyToOne
    @JoinColumn(name = "id_almacen", referencedColumnName = "id_almacen", nullable = false)
    @JsonBackReference(value = "almacen-seccion")
    private Almacen almacen;

    public Seccion() {}

    public int getIdSeccion() { return idSeccion; }
    public void setIdSeccion(int idSeccion) { this.idSeccion = idSeccion; }

    public String getNombreCategoria() { return nombreCategoria; }
    public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getDimensiones() { return dimensiones; }
    public void setDimensiones(int dimensiones) { this.dimensiones = dimensiones; }

    public int getOcupacion() { return ocupacion; }
    public void setOcupacion(int ocupacion) { this.ocupacion = ocupacion; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public int getCapacidadDePale() { return capacidadDePale; }
    public void setCapacidadDePale(int capacidadDePale) { this.capacidadDePale = capacidadDePale; }

    public Almacen getAlmacen() { return almacen; }
    public void setAlmacen(Almacen almacen) { this.almacen = almacen; }
}
