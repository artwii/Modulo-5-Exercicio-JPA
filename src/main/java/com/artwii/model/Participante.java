package com.artwii.model;

import java.util.List;

import javax.persistence.*;

@Entity 
public class Participante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;

    @OneToMany(mappedBy = "participante", cascade = CascadeType.ALL)
    private List<Inscricao> inscricaoList;
}
