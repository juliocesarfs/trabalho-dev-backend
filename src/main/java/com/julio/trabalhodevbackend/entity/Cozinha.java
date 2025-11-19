package com.julio.trabalhodevbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cozinha")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cozinha extends Usuario {

}
