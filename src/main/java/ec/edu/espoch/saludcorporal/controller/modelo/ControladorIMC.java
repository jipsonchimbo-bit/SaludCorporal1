package ec.edu.espoch.saludcorporal.controller.modelo;

import ec.edu.espoch.saludcorporal.model.object.Persona;
import ec.edu.espoch.saludcorporal.model.acces.InterfazCalculo;
import ec.edu.espoch.saludcorporal.model.data.CalculoIMC;

public class ControladorIMC {

    public String calcular(String textoPeso, String textoEstatura) {

        double peso = Double.parseDouble(textoPeso.trim().replace(",", "."));
        double estatura = Double.parseDouble(textoEstatura.trim().replace(",", "."));

        if (!Double.isFinite(peso) || !Double.isFinite(estatura)
                || peso <= 0 || estatura <= 0) {
            throw new IllegalArgumentException("Ingrese valores válidos mayores a cero");
        }

        Persona persona = new Persona(peso, estatura);
        InterfazCalculo operacion = new CalculoIMC();

        return operacion.calcularImc(persona);
    }
}