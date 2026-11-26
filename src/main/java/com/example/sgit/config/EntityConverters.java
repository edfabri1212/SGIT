package com.example.sgit.config;
import com.example.sgit.model.*;
import com.example.sgit.repository.*;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
class CategoriaConverter implements Converter<String, Categoria> {
 private final CategoriaRepository repo;
 CategoriaConverter(CategoriaRepository repo) { this.repo=repo; }
 public Categoria convert(String id) { return (id==null || id.isBlank()) ? null : repo.findById(Long.valueOf(id)).orElse(null); }
}
@Component
class UbicacionConverter implements Converter<String, Ubicacion> {
 private final UbicacionRepository repo;
 UbicacionConverter(UbicacionRepository repo) { this.repo=repo; }
 public Ubicacion convert(String id) { return (id==null || id.isBlank()) ? null : repo.findById(Long.valueOf(id)).orElse(null); }
}
@Component
class EquipoConverter implements Converter<String, Equipo> {
 private final EquipoRepository repo;
 EquipoConverter(EquipoRepository repo) { this.repo=repo; }
 public Equipo convert(String id) { return (id==null || id.isBlank()) ? null : repo.findById(Long.valueOf(id)).orElse(null); }
}
