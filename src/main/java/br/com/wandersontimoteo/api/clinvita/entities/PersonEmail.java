package br.com.wandersontimoteo.api.clinvita.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonEmail {

    @EmbeddedId
    private PersonEmailId id;

    @ManyToOne
    @MapsId("personCpf")
    @JoinColumn(name = "personCpf")
    private Person person;
}

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
class PersonEmailId implements Serializable {
    private Long personCpf;
    private String email;
}
