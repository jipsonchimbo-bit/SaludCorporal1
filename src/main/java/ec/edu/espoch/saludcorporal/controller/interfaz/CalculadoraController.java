package ec.edu.espoch.saludcorporal.controller.interfaz;

import ec.edu.espoch.saludcorporal.controller.modelo.ControladorIMC;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;

public class CalculadoraController {

    private final ControladorIMC controlador = new ControladorIMC();

    @FXML
    private TextField campoPeso;

    @FXML
    private TextField campoAltura;

    @FXML
    private Label etiquetaResultado;

    @FXML
    private Label etiquetaEstado;

    @FXML
    private void onCalcularImc(ActionEvent event) {
        try {
            String peso = campoPeso.getText();
            String estatura = campoAltura.getText();

            String respuesta = controlador.calcular(peso, estatura);
            String[] datos = respuesta.split(";");

            String imc = datos[0];
            String clasificacion = datos[1];

            etiquetaResultado.setText(imc);
            etiquetaEstado.setText(clasificacion);

        } catch (IllegalArgumentException error) {
            etiquetaResultado.setText("---");
            etiquetaEstado.setText("");
        }
    }

    @FXML
    private void onLimpiarCampos(ActionEvent event) {
        campoPeso.clear();
        campoAltura.clear();

        etiquetaResultado.setText("---");
        etiquetaEstado.setText("");

        campoPeso.requestFocus();
    }
}