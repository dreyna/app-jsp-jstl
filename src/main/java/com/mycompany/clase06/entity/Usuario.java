
package com.mycompany.clase06.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author Docente
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Usuario {
    private int id;
    private String nombre;
    private String email;
}
