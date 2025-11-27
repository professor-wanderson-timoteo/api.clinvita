package br.com.wandersontimoteo.api.clinvita.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "MedicalProcedure")
@EqualsAndHashCode(of = "id")
public class MedicalProcedure {

        @Id
        private int id;

        @Column(nullable = false)
        private Date date;

        @ManyToOne
        @JoinColumn(name = "procedureTypeId", nullable = false)
        private ProcedureType type;

        @ManyToOne
        @JoinColumn(name = "patientCpf", nullable = false)
        private Patient patient;

        @ManyToMany(mappedBy = "procedures")
        private List<Doctor> doctors;

        @ManyToMany(mappedBy = "procedures")
        private List<Assistant> assistants;
}
