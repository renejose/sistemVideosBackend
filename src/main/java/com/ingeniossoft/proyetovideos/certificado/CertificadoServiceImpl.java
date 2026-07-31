package com.ingeniossoft.proyetovideos.certificado;

import com.ingeniossoft.proyetovideos.common.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CertificadoServiceImpl implements CertificadoService {

    @Autowired
    private CertificadoRepository certificadoRepository;

    @Override
    public List<Certificado> obtenerTodos() {
        return certificadoRepository.findAll();
    }

    @Override
    public List<Certificado> obtenerPorUsuario(Long usuarioId) {
        return certificadoRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public Certificado obtenerPorId(Long id) {
        return certificadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificado no encontrado con ID: " + id));
    }

    @Override
    public Certificado crearCertificado(Certificado certificado) {
        if (certificado.getFechaEmision() == null) {
            certificado.setFechaEmision(java.time.LocalDateTime.now());
        }
        return certificadoRepository.save(certificado);
    }

    @Override
    public void eliminarCertificado(Long id) {
        Certificado existente = obtenerPorId(id);
        certificadoRepository.delete(existente);
    }
}
