package com.ingeniossoft.proyetovideos.certificado;

import java.util.List;

public interface CertificadoService {
    List<Certificado> obtenerTodos();
    List<Certificado> obtenerPorUsuario(Long usuarioId);
    Certificado obtenerPorId(Long id);
    Certificado crearCertificado(Certificado certificado);
    void eliminarCertificado(Long id);
}
