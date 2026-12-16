package cl.portafolio.excelvalidation.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
/**
 * Controlador encargado de mostrar la página principal.
 *
 * No contiene lógica de validación; solamente resuelve la vista inicial.
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String mostrarInicio() {
        return "index";
    }

    @GetMapping("/ayuda")
    public String mostrarAyuda() {
        return "ayuda";
    }
}