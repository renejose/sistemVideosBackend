package com.ingeniossoft.proyetovideos.pregunta;

import com.ingeniossoft.proyetovideos.examen.Examen;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "preguntas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String enunciado;

    @Column(columnDefinition = "TEXT")
    private String opciones; // Guardado como formato JSON o separado por comas

    @Column(nullable = false)
    private String respuestaCorrecta;

    @ManyToOne
    @JoinColumn(name = "examen_id")
    private Examen examen;
}
