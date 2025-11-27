package br.com.wandersontimoteo.api.clinvita.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Employee")
@EqualsAndHashCode(of = "cpf")
public class Employee {

        @Id
        private Long cpf;

        private int registration;

        @Column(name = "admissionDate", nullable = false)
        @Temporal(TemporalType.DATE)
        private Date admissionDate;

        @Column(nullable = false)
        private BigDecimal salary;

        @OneToOne
        @MapsId
        @JoinColumn(name = "cpf")
        private Person person;

        @OneToOne(mappedBy = "employee")
        @ToString.Exclude
        private Doctor doctor;

        @OneToOne(mappedBy = "employee")
        @ToString.Exclude
        private Assistant assistant;
}
