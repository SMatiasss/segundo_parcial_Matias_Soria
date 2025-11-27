package Utils;

import javafx.scene.control.Alert;

public class controllerUtils {
    public static void mostrarAlerta(Alert.AlertType tipo, String titulo, String encabezado, String contenido){
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(encabezado);
        alert.setContentText(contenido);
        alert.showAndWait();
    }
}
