package com.ingeniossoft.proyetovideos.modulo;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ModuloServiceImpl implements ModuloService {

    @Autowired
    private ModuloRepository moduloRepository;

    @Override
    public List<Modulo> obtenerTodos() {
        return moduloRepository.findAll();
    }

    @Override
    public List<Modulo> obtenerPorCurso(Long cursoId) {
        return moduloRepository.findByCursoId(cursoId);
    }

    @Override
    public Modulo obtenerPorId(Long id) {
        return moduloRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Módulo no encontrado con ID: " + id));
    }

    @Override
    public Modulo crearModulo(Modulo modulo) {
        return moduloRepository.save(modulo);
    }

    @Override
    public Modulo actualizarModulo(Long id, Modulo modulo) {
        Modulo existente = obtenerPorId(id);
        existente.setTitulo(modulo.getTitulo());
        existente.setCurso(modulo.getCurso());
        return moduloRepository.save(existente);
    }

    @Override
    public void eliminarModulo(Long id) {
        Modulo existente = obtenerPorId(id);
        moduloRepository.delete(existente);
    }
}
