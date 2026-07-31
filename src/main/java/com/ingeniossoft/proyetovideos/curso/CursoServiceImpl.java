package com.ingeniossoft.proyetovideos.curso;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoServiceImpl implements CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Override
    public List<Curso> obtenerTodos() {
        return cursoRepository.findAll();
    }

    @Override
    public Curso obtenerPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado con ID: " + id));
    }

    @Override
    public Curso crearCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Override
    public Curso actualizarCurso(Long id, Curso curso) {
        Curso existente = obtenerPorId(id);
        existente.setTitulo(curso.getTitulo());
        existente.setDescripcion(curso.getDescripcion());
        existente.setCategoria(curso.getCategoria());
        existente.setInstructor(curso.getInstructor());
        return cursoRepository.save(existente);
    }

    @Override
    public void eliminarCurso(Long id) {
        Curso existente = obtenerPorId(id);
        cursoRepository.delete(existente);
    }
}
