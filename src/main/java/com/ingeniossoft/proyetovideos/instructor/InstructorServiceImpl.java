package com.ingeniossoft.proyetovideos.instructor;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    @Override
    public List<Instructor> obtenerTodos() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor obtenerPorId(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor no encontrado con ID: " + id));
    }

    @Override
    public Instructor crearInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    @Override
    public Instructor actualizarInstructor(Long id, Instructor instructor) {
        Instructor existente = obtenerPorId(id);
        existente.setNombre(instructor.getNombre());
        existente.setBio(instructor.getBio());
        existente.setEspecialidad(instructor.getEspecialidad());
        return instructorRepository.save(existente);
    }

    @Override
    public void eliminarInstructor(Long id) {
        Instructor existente = obtenerPorId(id);
        instructorRepository.delete(existente);
    }
}
