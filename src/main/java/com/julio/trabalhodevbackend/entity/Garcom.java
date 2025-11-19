package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "garcom")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Garcom extends Usuario {

    @ManyToMany(mappedBy = "garcons", fetch = FetchType.LAZY)
    private Set<Mesa> mesas = new HashSet<>();

}
