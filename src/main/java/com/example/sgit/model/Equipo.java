package com.example.sgit.model;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity @Table(name="equipos")
public class Equipo {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String codigoInventario;
 @Column(nullable=false) private String nombre;
 private String marca; private String modelo; private String numeroSerie;
 private LocalDate fechaCompra; private Double precioCompra;
 @ManyToOne private Categoria categoria;
 @ManyToOne private Ubicacion ubicacion;
 private String estado; @Column(length=1000) private String descripcion;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getCodigoInventario(){return codigoInventario;} public void setCodigoInventario(String v){codigoInventario=v;}
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 public String getMarca(){return marca;} public void setMarca(String v){marca=v;}
 public String getModelo(){return modelo;} public void setModelo(String v){modelo=v;}
 public String getNumeroSerie(){return numeroSerie;} public void setNumeroSerie(String v){numeroSerie=v;}
 public LocalDate getFechaCompra(){return fechaCompra;} public void setFechaCompra(LocalDate v){fechaCompra=v;}
 public Double getPrecioCompra(){return precioCompra;} public void setPrecioCompra(Double v){precioCompra=v;}
 public Categoria getCategoria(){return categoria;} public void setCategoria(Categoria v){categoria=v;}
 public Ubicacion getUbicacion(){return ubicacion;} public void setUbicacion(Ubicacion v){ubicacion=v;}
 public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
 public String getDescripcion(){return descripcion;} public void setDescripcion(String v){descripcion=v;}
}
