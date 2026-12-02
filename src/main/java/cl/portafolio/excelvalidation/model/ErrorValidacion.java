package cl.portafolio.excelvalidation.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
    public class ErrorValidacion {

        private int numeroFila;
        private String nombreColumna;
        private String valor;
        private String descripcion;
}