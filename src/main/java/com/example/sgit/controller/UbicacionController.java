package com.example.sgit.controller;

import com.example.sgit.model.Ubicacion;
import com.example.sgit.repository.UbicacionRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ubicaciones")
public class UbicacionController {

 private final UbicacionRepository repo;

 public UbicacionController(UbicacionRepository r) {
  repo = r;
 }

 // Listar ubicaciones
 @GetMapping
 public String list(Model m) {
  m.addAttribute("items", repo.findAll());
  return "ubicaciones/list";
 }

 // Mostrar formulario para agregar
 @GetMapping("/nuevo")
 public String form(Model m) {
  m.addAttribute("item", new Ubicacion());
  return "ubicaciones/form";
 }

 // Guardar o actualizar ubicación
 @PostMapping("/guardar")
 public String save(@ModelAttribute Ubicacion item,
                    RedirectAttributes redirect) {

  repo.save(item);

  redirect.addFlashAttribute(
          "mensaje",
          "Ubicación guardada correctamente."
  );

  return "redirect:/ubicaciones";
 }

 // Mostrar formulario para editar
 @GetMapping("/editar/{id}")
 public String edit(@PathVariable Long id,
                    Model m,
                    RedirectAttributes redirect) {

  Ubicacion ubicacion = repo.findById(id).orElse(null);

  if (ubicacion == null) {
   redirect.addFlashAttribute(
           "error",
           "La ubicación que buscas no existe."
   );

   return "redirect:/ubicaciones";
  }

  m.addAttribute("item", ubicacion);

  return "ubicaciones/form";
 }

 // Eliminar ubicación
 @PostMapping("/eliminar/{id}")
 public String delete(@PathVariable Long id,
                      RedirectAttributes redirect) {

  if (!repo.existsById(id)) {
   redirect.addFlashAttribute(
           "error",
           "La ubicación no existe o ya fue eliminada."
   );

   return "redirect:/ubicaciones";
  }

  try {
   repo.deleteById(id);

   redirect.addFlashAttribute(
           "mensaje",
           "Ubicación eliminada correctamente."
   );

  } catch (Exception e) {
   redirect.addFlashAttribute(
           "error",
           "No se pudo eliminar la ubicación. "
                   + "Puede estar relacionada con equipos registrados."
   );
  }

  return "redirect:/ubicaciones";
 }
}
