package com.ingeniossoft.proyetovideos.video;

import com.ingeniossoft.proyetovideos.leccion.Leccion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String url;

    private Integer duracionSegundos;

    @OneToOne
    @JoinColumn(name = "leccion_id", unique = true)
    private Leccion leccion;
}
