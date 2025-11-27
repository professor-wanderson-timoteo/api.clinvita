package br.com.wandersontimoteo.api.clinvita.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ProcedureType")
@EqualsAndHashCode(of = "id")
public class ProcedureType {

        @Id
        private int id;

        @Column(name = "description", nullable = false)
        private String description;

        @Column(name = "patientValue", nullable = false)
        private float patientValue;

        @Column(name = "doctorPercentage", nullable = false)
        private float doctorPercentage;

        @OneToMany(mappedBy = "type")
        private List<MedicalProcedure> procedures;
}
