package com.ingeniossoft.proyetovideos.notificacion;

import java.util.List;

public interface NotificacionService {
    List<Notificacion> obtenerTodos();
    List<Notificacion> obtenerPorUsuario(Long usuarioId);
    List<Notificacion> obtenerNoLeidasPorUsuario(Long usuarioId);
    Notificacion obtenerPorId(Long id);
    Notificacion crearNotificacion(Notificacion notificacion);
    Notificacion marcarComoLeida(Long id);
    void eliminarNotificacion(Long id);
}
