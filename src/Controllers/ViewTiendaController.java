package Controllers;

import Utils.archivoUtils;
import Utils.controllerUtils;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import modelo.Producto;

public class ViewTiendaController implements Initializable {
    
    File archivoProductos = new File("productos.dat");
    List<Producto> productos = null;
    List<String> productosComprados = new ArrayList<>();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("acá");
        if (archivoProductos.exists()){
            colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
            colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
            System.out.println("va a cargar");
            productos = archivoUtils.cargarListaObjetos(Producto.class, archivoProductos.getName());
            System.out.println("consiguió cargar");
            tablaTienda.getItems().setAll(productos);
            }
        }
    
        
    @FXML
    private Stage stage;
    
    @FXML
    private ListView<String> listaCarrito;
    
    @FXML
    private TableView<Producto> tablaTienda;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, Double> colPrecio;

    @FXML
    private TableColumn<Producto, Integer> colStock;
    
    @FXML
    private TextField cantidadElegida;
   
    public void setStage(Stage stage) {
        this.stage = stage;
        
        this.stage.setOnCloseRequest(e -> {
            archivoUtils.guardarListaObjetos(productos, archivoProductos.getName());
        });
    }
    
    public void agregar(){
        Producto seleccionado = tablaTienda.getSelectionModel().getSelectedItem();
        try{
            String numero = cantidadElegida.getText();
            int cantidad = Integer.parseInt(numero);
            try{
                if (seleccionado.getStock() > 0){
                    if(cantidad > 0 && seleccionado != null && seleccionado.getStock() >= cantidad){
                        seleccionado.setStock(seleccionado.getStock() - cantidad);
                        tablaTienda.getItems().setAll(productos);
                        ArrayList<String> productosEnCarrito = new ArrayList<>(listaCarrito.getItems());
                        
                        boolean encontrado = false;

                        for (int i = 0; i < productosEnCarrito.size(); i++){

                            String productoEnCarrito = productosEnCarrito.get(i);

                            if (productoEnCarrito.startsWith(seleccionado.getNombre())){

                                String[] partes = productoEnCarrito.split("----------------");
                                int cantidadActual = Integer.parseInt(partes[1].trim());
                                int nuevaCantidad = cantidadActual + cantidad;

                                listaCarrito.getItems().set(i, seleccionado.getNombre()+ "----------------" + Integer.toString(nuevaCantidad));
                                productosComprados.set(i, seleccionado.getNombre() + " " + nuevaCantidad +" "+ seleccionado.getPrecio());
                                encontrado = true;
                                break;
                            }
                        }
                        if (!encontrado){
                            listaCarrito.getItems().add(seleccionado.getNombre()+ "----------------" + Integer.toString(cantidad));
                            productosComprados.add(seleccionado.getNombre() + " " + numero +" "+ seleccionado.getPrecio());
                        }

                    }else{
                        System.out.println("Ingrese un número entero mayor a 0");
                        controllerUtils.mostrarAlerta(Alert.AlertType.ERROR, "ERROR", "Error al agregar:", "Ingrese un número entero mayor a 0.");
                    }
                }else{
                    controllerUtils.mostrarAlerta(Alert.AlertType.ERROR, "ERROR", "Error al agregar:", "Se acabó el stock del producto que seleccionaste.");
                }
            }catch(NullPointerException e){
                controllerUtils.mostrarAlerta(Alert.AlertType.ERROR, "ERROR", "Error al agregar:", "No has seleccionado un producto.");
            }
            
        }catch(NumberFormatException e){
            controllerUtils.mostrarAlerta(Alert.AlertType.ERROR, "ERROR", "Error al agregar:", "Ingrese la cantidad que desea comprar en 'cant:'");
        }
        System.out.println(productosComprados);
    }
    
    public void comprar(){
        File archivoTicket = new File("ticket.txt");
        double Total = 0.0;
        System.out.println("acá");
        for (String productoComprado : productosComprados){
            System.out.println("acá2");
            String[] partes = productoComprado.split(" ");
            System.out.println(partes);
            Total = Total + Integer.parseInt(partes[partes.length - 2]) * Double.parseDouble(partes[partes.length - 1]);
        }
        //String montoTotal = Double.toString(Total);
        archivoUtils.escribirTicket(productosComprados, archivoTicket.getName(), Double.toString(Total));
        System.out.println("generé");
    }
}

