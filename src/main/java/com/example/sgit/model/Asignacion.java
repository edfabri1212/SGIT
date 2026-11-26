package com.example.sgit.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="asignaciones")
public class Asignacion {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Equipo equipo;
 @Column(nullable=false) private String responsable;
 private LocalDate fechaAsignacion; private LocalDate fechaDevolucion;
 private String observacion; private String estado;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Equipo getEquipo(){return equipo;} public void setEquipo(Equipo v){equipo=v;}
 public String getResponsable(){return responsable;} public void setResponsable(String v){responsable=v;}
 public LocalDate getFechaAsignacion(){return fechaAsignacion;} public void setFechaAsignacion(LocalDate v){fechaAsignacion=v;}
 public LocalDate getFechaDevolucion(){return fechaDevolucion;} public void setFechaDevolucion(LocalDate v){fechaDevolucion=v;}
 public String getObservacion(){return observacion;} public void setObservacion(String v){observacion=v;}
 public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
}
