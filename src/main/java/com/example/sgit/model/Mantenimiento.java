package com.example.sgit.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="mantenimientos")
public class Mantenimiento {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private Equipo equipo;
 private String tipo; private LocalDate fecha;
 @Column(length=1000) private String descripcion;
 private String tecnico; private Double costo; private String estado;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public Equipo getEquipo(){return equipo;} public void setEquipo(Equipo v){equipo=v;}
 public String getTipo(){return tipo;} public void setTipo(String v){tipo=v;}
 public LocalDate getFecha(){return fecha;} public void setFecha(LocalDate v){fecha=v;}
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
 public String getTecnico(){return tecnico;} public void setTecnico(String v){tecnico=v;}
 public Double getCosto(){return costo;} public void setCosto(Double v){costo=v;}
 public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
}
