package cl.portafolio.excelvalidation.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
/**
 * Representa un error detectado durante la validación de una celda.
 *
 * Permite identificar la ubicación, el valor recibido y el motivo
 * por el cual el registro fue considerado incorrecto.
 */

@Getter
@Setter
@AllArgsConstructor
    public class ErrorValidacion {

        private int numeroFila;
        private String nombreColumna;
        private String valor;
        private String descripcion;
}