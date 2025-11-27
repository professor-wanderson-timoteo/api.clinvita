package br.com.wandersontimoteo.api.clinvita.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Doctor")
@EqualsAndHashCode(of = "cpf")
public class Doctor {

        @Id
        private Long cpf;

        private Integer crm;

        @OneToOne
        @MapsId
        @JoinColumn(name = "cpf")
        private Employee employee;

        @ManyToMany
        @JoinTable(
                name = "DoctorProcedure",
                joinColumns = @JoinColumn(name = "doctorCpf"),
                inverseJoinColumns = @JoinColumn(name = "procedureId")
        )
        @ToString.Exclude
        private List<MedicalProcedure> procedures;

        @ManyToMany
        @JoinTable(
                name = "DoctorSpecialty",
                joinColumns = @JoinColumn(name = "doctorCpf"),
                inverseJoinColumns = @JoinColumn(name = "specialtyId")
        )
        @ToString.Exclude
        private List<Specialty> specialties;
}
