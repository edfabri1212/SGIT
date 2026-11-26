package com.example.sgit.controller;

import com.example.sgit.repository.EquipoRepository;
import com.example.sgit.repository.CategoriaRepository;
import com.example.sgit.repository.UbicacionRepository;
import com.example.sgit.repository.AsignacionRepository;
import com.example.sgit.repository.MantenimientoRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

 private final EquipoRepository equipos;
 private final CategoriaRepository categorias;
 private final UbicacionRepository ubicaciones;
 private final AsignacionRepository asignaciones;
 private final MantenimientoRepository mantenimientos;

 public HomeController(
         EquipoRepository equipos,
         CategoriaRepository categorias,
         UbicacionRepository ubicaciones,
         AsignacionRepository asignaciones,
         MantenimientoRepository mantenimientos) {

  this.equipos = equipos;
  this.categorias = categorias;
  this.ubicaciones = ubicaciones;
  this.asignaciones = asignaciones;
  this.mantenimientos = mantenimientos;
 }

 // Dashboard principal
 @GetMapping("/")
 public String home(Model model) {

  // Totales de registros
  model.addAttribute("totalEquipos", equipos.count());
  model.addAttribute("totalCategorias", categorias.count());
  model.addAttribute("totalUbicaciones", ubicaciones.count());
  model.addAttribute("totalAsignaciones", asignaciones.count());
  model.addAttribute("totalMantenimientos", mantenimientos.count());

  // Lista de equipos para el Dashboard
  model.addAttribute("equipos", equipos.findAll());

  return "dashboard";
 }
}