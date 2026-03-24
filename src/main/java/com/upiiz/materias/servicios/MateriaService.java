package com.upiiz.materias.servicios;

import com.upiiz.materias.dto.MateriaDTO;
import com.upiiz.materias.modelos.Materia;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MateriaService {
    private List<Materia> listadomaterias = new ArrayList<>();
    private Long contadorid=3L;

    public MateriaService(){
        listadomaterias.add(new Materia(7.5f, "Matemáticas", 1L));
        listadomaterias.add(new Materia(7.2f, "Quimica", 2L));
    }

    //CRUD - Create, READ, UPDATE, DELETE
    //R - todas las materias
    public List<Materia> getListadomaterias() {
        return listadomaterias;
    }

    //R - Una materia
    public Optional<Materia> getMateriaporId(Long id){
        return listadomaterias.stream().filter(m -> m.getId().equals(id)).findFirst();
    }

    //C - crear una materia
    public Materia crearMateria(MateriaDTO materiadto){
        Materia nuevamateria = new Materia(materiadto.getCreditos(), materiadto.getNombre(), contadorid);
        listadomaterias.add(nuevamateria);
        contadorid++;
        return nuevamateria;
    }

    //U - editar una materia
    public Optional<Materia> editarMateria(Long id, MateriaDTO materiadto){
        Optional<Materia> materiaUpdate=getMateriaporId(id);
        if(materiaUpdate.isPresent()) {
            Materia materiaActual = materiaUpdate.get();
            materiaActual.setCreditos(materiadto.getCreditos());
            materiaActual.setNombre(materiadto.getNombre());
            return Optional.of(materiaActual);
        }
            return Optional.empty();
    }

    //D - eliminar una materia
    public boolean eliminarMateria(Long id){
        return listadomaterias.removeIf(Materia -> Materia.getId().equals(id));
    }
}
