package com.ingeniossoft.proyetovideos.notificacion;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificacionServiceImpl implements NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    @Override
    public List<Notificacion> obtenerTodos() {
        return notificacionRepository.findAll();
    }

    @Override
    public List<Notificacion> obtenerPorUsuario(Long usuarioId) {
        return notificacionRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public List<Notificacion> obtenerNoLeidasPorUsuario(Long usuarioId) {
        return notificacionRepository.findByUsuarioIdAndLeido(usuarioId, false);
    }

    @Override
    public Notificacion obtenerPorId(Long id) {
        return notificacionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notificación no encontrada con ID: " + id));
    }

    @Override
    public Notificacion crearNotificacion(Notificacion notificacion) {
        if (notificacion.getLeido() == null) {
            notificacion.setLeido(false);
        }
        return notificacionRepository.save(notificacion);
    }

    @Override
    public Notificacion marcarComoLeida(Long id) {
        Notificacion existente = obtenerPorId(id);
        existente.setLeido(true);
        return notificacionRepository.save(existente);
    }

    @Override
    public void eliminarNotificacion(Long id) {
        Notificacion existente = obtenerPorId(id);
        notificacionRepository.delete(existente);
    }
}
