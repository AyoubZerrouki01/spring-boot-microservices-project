package com.example.demo.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Chapitre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    @ElementCollection
    private List<String> parties;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private EntityModule module;

    @ManyToOne
    @JoinColumn(name = "plan_id")
    private Plan plan;

    @OneToMany(mappedBy = "chapitre", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Activity> activites;
}
