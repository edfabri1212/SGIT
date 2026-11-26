package com.example.sgit.controller;

import com.example.sgit.model.Equipo;
import com.example.sgit.repository.EquipoRepository;
import com.example.sgit.repository.CategoriaRepository;
import com.example.sgit.repository.UbicacionRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/equipos")
public class EquipoController {

 private final EquipoRepository repo;
 private final CategoriaRepository cats;
 private final UbicacionRepository locs;

 public EquipoController(
         EquipoRepository repo,
         CategoriaRepository cats,
         UbicacionRepository locs) {

  this.repo = repo;
  this.cats = cats;
  this.locs = locs;
 }

 // Cargar categorías y ubicaciones
 private void fill(Model model) {
  model.addAttribute("categorias", cats.findAll());
  model.addAttribute("ubicaciones", locs.findAll());
 }

 // Listar equipos
 @GetMapping
 public String list(Model model) {
  model.addAttribute("items", repo.findAll());
  return "equipos/list";
 }

 // Mostrar formulario para agregar
 @GetMapping("/nuevo")
 public String form(Model model) {
  model.addAttribute("item", new Equipo());
  fill(model);
  return "equipos/form";
 }

 // Guardar equipo
 @PostMapping("/guardar")
 public String save(
         @ModelAttribute("item") Equipo item,
         RedirectAttributes redirectAttributes) {

  repo.save(item);

  redirectAttributes.addFlashAttribute(
          "mensaje", "El equipo se guardó correctamente.");

  return "redirect:/equipos";
 }

 // Mostrar formulario para editar
 @GetMapping("/editar/{id}")
 public String edit(
         @PathVariable Long id,
         Model model,
         RedirectAttributes redirectAttributes) {

  return repo.findById(id)
          .map(equipo -> {
           model.addAttribute("item", equipo);
           fill(model);
           return "equipos/form";
          })
          .orElseGet(() -> {
           redirectAttributes.addFlashAttribute(
                   "error", "No se encontró el equipo solicitado.");
           return "redirect:/equipos";
          });
 }

 // Eliminar equipo
 @PostMapping("/eliminar/{id}")
 public String delete(
         @PathVariable Long id,
         RedirectAttributes redirectAttributes) {

  if (!repo.existsById(id)) {
   redirectAttributes.addFlashAttribute(
           "error", "El equipo que intentas eliminar no existe.");
   return "redirect:/equipos";
  }

  repo.deleteById(id);

  redirectAttributes.addFlashAttribute(
          "mensaje", "El equipo se eliminó correctamente.");

  return "redirect:/equipos";
 }
}
