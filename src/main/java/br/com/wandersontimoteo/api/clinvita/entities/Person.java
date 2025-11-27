package br.com.wandersontimoteo.api.clinvita.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Person")
@EqualsAndHashCode(of = "cpf")
public class Person {

        @Id
        private Long cpf;

        @Column(name = "name", nullable = false)
        private String name;

        @Column(name = "birthDate", nullable = false)
        @Temporal(TemporalType.DATE)
        private Date birthDate;

        private String street;
        private int number;
        private String district;
        private String city;
        private String state;

        // Relationships
        @OneToOne(mappedBy = "person", cascade = CascadeType.ALL)
        @ToString.Exclude
        private Employee employee;

        @OneToOne(mappedBy = "person", cascade = CascadeType.ALL)
        @ToString.Exclude
        private Patient patient;

        @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
        @ToString.Exclude
        private List<PersonEmail> emails;
}
