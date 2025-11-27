package br.com.wandersontimoteo.api.clinvita.entities;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Specialty")
@EqualsAndHashCode(of = "id")
public class Specialty {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "description", nullable = false)
        private String description;

        @ManyToMany(mappedBy = "specialties")
        @ToString.Exclude
        private List<Doctor> doctors;
}
