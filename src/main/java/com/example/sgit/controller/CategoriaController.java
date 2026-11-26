
package com.example.sgit.controller;

import com.example.sgit.model.Categoria;
import com.example.sgit.repository.CategoriaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

 private final CategoriaRepository repo;

 public CategoriaController(CategoriaRepository repo) {
  this.repo = repo;
 }

 // Listar categorías
 @GetMapping
 public String list(Model model) {
  model.addAttribute("items", repo.findAll());
  return "categorias/list";
 }

 // Mostrar formulario para agregar
 @GetMapping("/nuevo")
 public String form(Model model) {
  model.addAttribute("item", new Categoria());
  return "categorias/form";
 }

 // Guardar categoría
 @PostMapping("/guardar")
 public String save(
         @ModelAttribute("item") Categoria item,
         RedirectAttributes redirectAttributes) {

  repo.save(item);

  redirectAttributes.addFlashAttribute(
          "mensaje", "La categoría se guardó correctamente.");

  return "redirect:/categorias";
 }

 // Editar categoría
 @GetMapping("/editar/{id}")
 public String edit(
         @PathVariable Long id,
         Model model,
         RedirectAttributes redirectAttributes) {

  return repo.findById(id)
          .map(categoria -> {
           model.addAttribute("item", categoria);
           return "categorias/form";
          })
          .orElseGet(() -> {
           redirectAttributes.addFlashAttribute(
                   "error", "No se encontró la categoría.");

           return "redirect:/categorias";
          });
 }

 // Eliminar categoría
 @PostMapping("/eliminar/{id}")
 public String delete(
         @PathVariable Long id,
         RedirectAttributes redirectAttributes) {

  if (!repo.existsById(id)) {
   redirectAttributes.addFlashAttribute(
           "error", "La categoría no existe.");

   return "redirect:/categorias";
  }

  repo.deleteById(id);

  redirectAttributes.addFlashAttribute(
          "mensaje", "La categoría se eliminó correctamente.");

  return "redirect:/categorias";
 }
}
