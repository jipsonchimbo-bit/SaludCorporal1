package ec.edu.espoch.saludcorporal.model.data;

import ec.edu.espoch.saludcorporal.model.acces.InterfazCalculo;
import ec.edu.espoch.saludcorporal.model.object.Persona;
import java.util.Locale;

public class CalculoIMC implements InterfazCalculo {

    @Override
    public String calcularImc(Persona persona) {

        double peso = persona.getPeso();
        double estatura = persona.getEstatura();
        double imc = peso / (estatura * estatura);

        if (!Double.isFinite(imc) || imc <= 0) {
            throw new IllegalArgumentException("IMC no válido");
        }

        String clasificacion;

        if (imc < 18.5) {
            clasificacion = "Bajo peso";
        } else if (imc < 25) {
            clasificacion = "Peso normal";
        } else if (imc < 30) {
            clasificacion = "Sobrepeso";
        } else {
            clasificacion = "Obesidad";
        }

        return String.format(Locale.ROOT, "%.2f", imc) + ";" + clasificacion;
    }
}