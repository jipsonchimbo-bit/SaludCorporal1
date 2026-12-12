module ec.edu.espoch.saludcorporal {

    requires javafx.controls;
    requires javafx.fxml;

    exports ec.edu.espoch.saludcorporal;

    opens ec.edu.espoch.saludcorporal.controller.interfaz
            to javafx.fxml;
}
    