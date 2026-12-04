package com.ada.proyecto.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity 
@Table(name = "trabajador")
public class Trabajador {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_trabajador")
    private int idTrabajador;

    @Column(name ="DNI", length = 20 ,unique = true, nullable = false)
    private String dni;

    @Column(name ="nombre", length = 100, nullable =false)
    private String nombre;

    @Column(name ="apellidos", length =150, nullable =false)
    private String apellidos;

    @Column(name ="rol", length=50, nullable =false)
    private String rol;

    @Column(name ="turno", length=20)
    private String turno; // 'Mañana', 'Tarde', 'Noche'
    
    @Column(name ="F_insercion")
    private LocalDate fInsercion;
    
    @Column(name ="F_nacimiento", nullable =false)
    private LocalDate fNacimiento;
    
    @Column(name ="telefono", length =20)
    private String telefono;
    
    @Column(name ="residencia", length =200)
    private String residencia;
    
    @Column(name ="correo", length = 100)
    private String correo;

    // Lado inverso (1:N): mappedBy apunta al atributo "trabajador" en Almacen
    @OneToMany(mappedBy = "trabajador", cascade = CascadeType.ALL)
    @JsonManagedReference 
    private Set<Almacen> almacenes= new HashSet<>();


    public Trabajador() {
    }

    public Trabajador(int idTrabajador, String dni, String nombre, String apellidos, String rol,
                      String turno, LocalDate fInsercion, LocalDate fNacimiento,
                      String telefono, String residencia, String correo) {
        this.idTrabajador = idTrabajador;
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.rol = rol;
        this.turno = turno;
        this.fInsercion = fInsercion;
        this.fNacimiento = fNacimiento;
        this.telefono = telefono;
        this.residencia = residencia;
        this.correo = correo;
    }

    public int getIdTrabajador() { return idTrabajador; }
    public void setIdTrabajador(int idTrabajador) { this.idTrabajador = idTrabajador; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }

    public LocalDate getFInsercion() { return fInsercion; }
    public void setFInsercion(LocalDate fInsercion) { this.fInsercion = fInsercion; }

    public LocalDate getFNacimiento() { return fNacimiento; }
    public void setFNacimiento(LocalDate fNacimiento) { this.fNacimiento = fNacimiento; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getResidencia() { return residencia; }
    public void setResidencia(String residencia) { this.residencia = residencia; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
