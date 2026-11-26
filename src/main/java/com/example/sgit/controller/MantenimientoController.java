package com.example.sgit.controller;

import com.example.sgit.model.Mantenimiento;
import com.example.sgit.repository.MantenimientoRepository;
import com.example.sgit.repository.EquipoRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/mantenimientos")
public class MantenimientoController {

 private final MantenimientoRepository repo;
 private final EquipoRepository equipos;

 public MantenimientoController(
         MantenimientoRepository repo,
         EquipoRepository equipos) {

  this.repo = repo;
  this.equipos = equipos;
 }

 // Listar mantenimientos
 @GetMapping
 public String list(Model model) {
  model.addAttribute("items", repo.findAll());
  return "mantenimientos/list";
 }

 // Mostrar formulario para agregar
 @GetMapping("/nuevo")
 public String form(Model model) {
  model.addAttribute("item", new Mantenimiento());
  model.addAttribute("equipos", equipos.findAll());

  return "mantenimientos/form";
 }

 // Guardar mantenimiento
 @PostMapping("/guardar")
 public String save(
         @ModelAttribute("item") Mantenimiento item,
         RedirectAttributes redirectAttributes) {

  repo.save(item);

  redirectAttributes.addFlashAttribute(
          "mensaje", "El mantenimiento se guardó correctamente.");

  return "redirect:/mantenimientos";
 }

 // Editar mantenimiento
 @GetMapping("/editar/{id}")
 public String edit(
         @PathVariable Long id,
         Model model,
         RedirectAttributes redirectAttributes) {

  return repo.findById(id)
          .map(mantenimiento -> {
           model.addAttribute("item", mantenimiento);
           model.addAttribute("equipos", equipos.findAll());

           return "mantenimientos/form";
          })
          .orElseGet(() -> {
           redirectAttributes.addFlashAttribute(
                   "error", "No se encontró el mantenimiento.");

           return "redirect:/mantenimientos";
          });
 }

 // Eliminar mantenimiento
 @PostMapping("/eliminar/{id}")
 public String delete(
         @PathVariable Long id,
         RedirectAttributes redirectAttributes) {

  if (!repo.existsById(id)) {
   redirectAttributes.addFlashAttribute(
           "error", "El mantenimiento no existe.");

   return "redirect:/mantenimientos";
  }

  repo.deleteById(id);

  redirectAttributes.addFlashAttribute(
          "mensaje", "El mantenimiento se eliminó correctamente.");

  return "redirect:/mantenimientos";
 }
}

