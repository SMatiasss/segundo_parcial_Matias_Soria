package Utils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class archivoUtils {
    public static <T> List<T> cargarListaObjetos(Class<T> clase, String archivo) {
        ObjectInputStream ois = null;
        List<T> listaObjetos = null;
        try {
            FileInputStream fis = new FileInputStream(archivo);
            ois = new ObjectInputStream(fis);
            listaObjetos = (List<T>) ois.readObject();  // Deserializa la lista de objetos
            System.out.println("Lista de objetos deserializada correctamente");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al deserializar: " + e.getMessage());
        } finally {
            try {
                if (ois != null) ois.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el flujo: " + e.getMessage());
            }
        }
        return listaObjetos;
    }
    
    public static <T> void guardarListaObjetos(List<T> listaObjetos, String archivo) {
        ObjectOutputStream oos = null;
        try {
            FileOutputStream fos = new FileOutputStream(archivo);
            oos = new ObjectOutputStream(fos);
            oos.writeObject(listaObjetos);  // Serializa la lista de objetos
            System.out.println("Lista de objetos serializada correctamente");
        } catch (IOException e) {
            System.out.println("Error al serializar: " + e.getMessage());
        } finally {
            try {
                if (oos != null) oos.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el flujo: " + e.getMessage());
            }
        }
    }
    
    public static void escribirTicket(List<String> datos, String archivo, String montoTotal) {
    File archivoEscribir = new File(archivo);
    BufferedWriter bw = null;

    try {
        FileWriter fw = new FileWriter(archivoEscribir, false);
        bw = new BufferedWriter(fw);
        bw.write("Nombre Producto - Cantidad - Subtotal");
        bw.newLine();
        
        for (String dato : datos) {
            bw.write(dato);
            bw.newLine();
        }
        bw.newLine();
        bw.write("TOTAL A PAGAR: $" + montoTotal);

    } catch (IOException e) {
        System.out.println("Error al escribir en el archivo");
    } finally {
        try {
            if (bw != null) bw.close();
        } catch (IOException e) {
            System.out.println("Error al cerrar el archivo");
        }
    }
}
}
