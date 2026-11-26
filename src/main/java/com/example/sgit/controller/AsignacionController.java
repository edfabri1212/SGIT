
package com.example.sgit.controller;

import com.example.sgit.model.Asignacion;
import com.example.sgit.repository.AsignacionRepository;
import com.example.sgit.repository.EquipoRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/asignaciones")
public class AsignacionController {

 private final AsignacionRepository repo;
 private final EquipoRepository equipos;

 public AsignacionController(
         AsignacionRepository repo,
         EquipoRepository equipos) {

  this.repo = repo;
  this.equipos = equipos;
 }

 // Listar asignaciones
 @GetMapping
 public String list(Model model) {
  model.addAttribute("items", repo.findAll());
  return "asignaciones/list";
 }

 // Mostrar formulario para agregar
 @GetMapping("/nuevo")
 public String form(Model model) {
  model.addAttribute("item", new Asignacion());
  model.addAttribute("equipos", equipos.findAll());

  return "asignaciones/form";
 }

 // Guardar asignación
 @PostMapping("/guardar")
 public String save(
         @ModelAttribute("item") Asignacion item,
         RedirectAttributes redirectAttributes) {

  repo.save(item);

  redirectAttributes.addFlashAttribute(
          "mensaje", "La asignación se guardó correctamente.");

  return "redirect:/asignaciones";
 }

 // Editar asignación
 @GetMapping("/editar/{id}")
 public String edit(
         @PathVariable Long id,
         Model model,
         RedirectAttributes redirectAttributes) {

  return repo.findById(id)
          .map(asignacion -> {
           model.addAttribute("item", asignacion);
           model.addAttribute("equipos", equipos.findAll());

           return "asignaciones/form";
          })
          .orElseGet(() -> {
           redirectAttributes.addFlashAttribute(
                   "error", "No se encontró la asignación.");

           return "redirect:/asignaciones";
          });
 }

 // Eliminar asignación
 @PostMapping("/eliminar/{id}")
 public String delete(
         @PathVariable Long id,
         RedirectAttributes redirectAttributes) {

  if (!repo.existsById(id)) {
   redirectAttributes.addFlashAttribute(
           "error", "La asignación no existe.");

   return "redirect:/asignaciones";
  }

  repo.deleteById(id);

  redirectAttributes.addFlashAttribute(
          "mensaje", "La asignación se eliminó correctamente.");

  return "redirect:/asignaciones";
 }
}

