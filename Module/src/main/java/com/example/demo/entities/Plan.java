package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "module_id")
    private EntityModule module;

    @OneToMany(mappedBy = "plan", cascade = CascadeType.ALL)
    private List<Chapitre> chapitres;
}