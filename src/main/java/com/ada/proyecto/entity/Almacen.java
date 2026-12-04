package com.ada.proyecto.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "almacen")
public class Almacen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_almacen")
    private int idAlmacen;

    @Column(name = "nombre", length = 100, unique = true, nullable = false)
    private String nombre;

    @Column(name = "descripcion", length = 200)
    private String descripcion;

    @Column(name = "dimensiones", length = 100)
    private String dimensiones;

    @Column(name = "ocupacion")
    private int ocupacion;

    @Column(name = "capacidad_de_pale")
    private int capacidadDePale;

    @Column(name = "direccion", length = 255)
    private String direccion;

    // Entidad propietaria (N:1): contiene la clave ajena id_trabajador
    @ManyToOne
    @JoinColumn(name = "id_trabajador", referencedColumnName = "id_trabajador", nullable = false)
    @JsonBackReference
    private Trabajador trabajador;

    // Lado inverso (1:N): mappedBy apunta al atributo "almacen" en Seccion
    @OneToMany(mappedBy = "almacen", cascade = CascadeType.ALL)
    @JsonManagedReference(value = "almacen-seccion")
    private Set<Seccion> secciones = new HashSet<>();

    public Almacen() {}

    public int getIdAlmacen() { return idAlmacen; }
    public void setIdAlmacen(int idAlmacen) { this.idAlmacen = idAlmacen; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getDimensiones() { return dimensiones; }
    public void setDimensiones(String dimensiones) { this.dimensiones = dimensiones; }

    public int getOcupacion() { return ocupacion; }
    public void setOcupacion(int ocupacion) { this.ocupacion = ocupacion; }

    public int getCapacidadDePale() { return capacidadDePale; }
    public void setCapacidadDePale(int capacidadDePale) { this.capacidadDePale = capacidadDePale; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Trabajador getTrabajador() { return trabajador; }
    public void setTrabajador(Trabajador trabajador) { this.trabajador = trabajador; }

    public Set<Seccion> getSecciones() { return secciones; }
    public void setSecciones(Set<Seccion> secciones) { this.secciones = secciones; }
}