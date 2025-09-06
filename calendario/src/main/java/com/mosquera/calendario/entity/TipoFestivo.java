package com.mosquera.calendario.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tipo_festivo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoFestivo {
    @Id
    private Integer id;

    @Column(nullable = false)
    private String tipo;
}
