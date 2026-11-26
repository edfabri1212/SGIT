package com.example.sgit.config;

import com.example.sgit.model.Categoria;
import com.example.sgit.model.Ubicacion;
import com.example.sgit.repository.CategoriaRepository;
import com.example.sgit.repository.UbicacionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final CategoriaRepository categorias;
    private final UbicacionRepository ubicaciones;

    public DataInitializer(CategoriaRepository categorias, UbicacionRepository ubicaciones) {
        this.categorias = categorias;
        this.ubicaciones = ubicaciones;
    }

    @Override
    public void run(String... args) {
        if (categorias.count() == 0) {
            crearCategoria("Computadoras", "Laptops y computadoras de escritorio");
            crearCategoria("Periféricos", "Teclados, mouse, monitores y accesorios");
            crearCategoria("Impresoras", "Impresoras y escáneres");
            crearCategoria("Redes", "Routers, switches y dispositivos de red");
        }
        if (ubicaciones.count() == 0) {
            crearUbicacion("Laboratorio 1", "Informática", "Laboratorio de computación");
            crearUbicacion("Oficina administrativa", "Administración", "Oficinas administrativas");
            crearUbicacion("Departamento de informática", "Informática", "Área de soporte técnico");
        }
    }

    private void crearCategoria(String nombre, String descripcion) {
        Categoria c = new Categoria(); c.setNombre(nombre); c.setDescripcion(descripcion); categorias.save(c);
    }
    private void crearUbicacion(String nombre, String departamento, String descripcion) {
        Ubicacion u = new Ubicacion(); u.setNombre(nombre); u.setDepartamento(departamento); u.setDescripcion(descripcion); ubicaciones.save(u);
    }
}
