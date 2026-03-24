package com.upiiz.materias.controllers;

import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.modelos.Materia;
import com.upiiz.materias.servicios.MateriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.engine.AttributeName;

import javax.management.Attribute;
import java.util.Optional;

@Controller
@RequestMapping("/materias")
public class MateriaController {
    @Autowired
    private MateriaService materiaService;

    //listar materias
    //http://localhost:8080/materias
    @GetMapping
    public String listarmaterias(Model model){
        model.addAttribute("materias", materiaService.getListadomaterias());
        return "listado";
    }
    //eliminar materias
    //http://localhost:8080/materias/1
    @GetMapping("/eliminar/{id}")
    public String eliminarmaterias(@PathVariable Long id){
        materiaService.eliminarMateria(id);
        return "redirect:/materias";
    }


    //Mostrar el formulario para guardar
    @GetMapping("/nueva")
    public String mostarformulario(Model model){
        model.addAttribute("materia", new MateriaDTO());
        return "formulario-crear";
    }

    //Mostrar formulario para actualizar
    @GetMapping("/actualizar/{id}")
    public String mostrarformularioeditar(@PathVariable Long id, Model model){
        Optional<Materia> materia = materiaService.getMateriaporId(id);
        if(materia.isPresent())
        {
            model.addAttribute("materia", materia.get());
            return "formulario-editar";
        }
        return "listado";
    }

    @PostMapping("/editar")
    public String editarmateria(@ModelAttribute Materia materia){
        MateriaDTO materiaDTO = new MateriaDTO(materia.getNombre(), materia.getCreditos());
        materiaService.editarMateria(materia.getId(), materiaDTO);
        return "redirect:/materias";
    }

    //Guardar materia por metodo post
    @PostMapping
    public String guardarmateria(@ModelAttribute MateriaDTO materiaDTO){
        materiaService.crearMateria(materiaDTO);
        return "redirect:/materias";
    }


}
