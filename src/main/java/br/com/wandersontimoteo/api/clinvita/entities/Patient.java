package br.com.wandersontimoteo.api.clinvita.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Patient")
@EqualsAndHashCode(of = "cpf")
public class Patient {

        @Id
        private Long cpf;

        private int insuranceNumber;
        private String insuranceType;

        @OneToOne
        @MapsId
        @JoinColumn(name = "cpf")
        private Person person;

        @OneToMany(mappedBy = "patient")
        @ToString.Exclude
        private List<MedicalProcedure> procedures;
}
