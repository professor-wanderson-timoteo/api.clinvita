package br.com.wandersontimoteo.api.clinvita.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Assistant")
@EqualsAndHashCode(of = "cpf")
public class Assistant {

        @Id
        private Long cpf;

        private int coren;

        @OneToOne
        @MapsId
        @JoinColumn(name = "cpf")
        private Employee employee;

        @ManyToMany
        @JoinTable(
                name = "AssistantProcedure",
                joinColumns = @JoinColumn(name = "assistantCpf"),
                inverseJoinColumns = @JoinColumn(name = "procedureId")
        )
        @ToString.Exclude
        private List<MedicalProcedure> procedures;
}
