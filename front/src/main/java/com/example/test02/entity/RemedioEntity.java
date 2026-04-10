package com.example.test02.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RemedioEntity {
    private Long id;
    private String nombreCientifico;
    private String marca;
    private Double gramos;
    private int anio;
    private char tipo; // 'M'arca, 'B'ioequivalente, 'G'enericos
    private boolean controlado;
}
