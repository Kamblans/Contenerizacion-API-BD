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
@Table(name = "tipo_dia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoDia {
    @Id
    private Integer id;    // 1 laboral, 2 fin semana, 3 festivo

    @Column(nullable = false)
    private String tipo;
}
