package org.example.proyectosistemascontables;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import org.example.proyectosistemascontables.modelos.UsuarioModel;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.util.Optional;

public class UsuariosController {
    @FXML
    private ToggleGroup activo;

    @FXML
    private Button btnActualizar;

    @FXML
    private Button btnregistrar;

    @FXML
    private RadioButton rbFalse;

    @FXML
    private RadioButton rbTrue;

    @FXML
    private TableColumn<UsuarioModel, Boolean> tcActivo;

    @FXML
    private TableColumn<UsuarioModel, Button> tcEditar;

    @FXML
    private TableColumn<UsuarioModel, Button> tcEliminar;

    @FXML
    private TableColumn<UsuarioModel, Integer> tcID;

    @FXML
    private TableColumn<UsuarioModel, String> tcPassword;

    @FXML
    private TableColumn<UsuarioModel, String> tcRol;

    @FXML
    private TableColumn<UsuarioModel, String> tcUsuario;

    @FXML
    private TableView<UsuarioModel> tvUsuarios;

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPassword;

    @FXML
    private TextField txtRol;

    @FXML
    private Button btnbuscar;

    @FXML
    private TextField txtBuscar;

    @FXML
    private TextField txtUsuario;

    @FXML
    private AnchorPane anchorform;
    @FXML
    private AnchorPane anchorUsuarios;


    public void initialize(){

        txtBuscar.textProperty().addListener((observable, oldValue, newValue) -> {
            tvUsuarios.setItems(UsuarioModel.buscarUsuarios(newValue));
        });

        ToggleGroup group = new ToggleGroup();
        rbTrue.setToggleGroup(group);
        rbFalse.setToggleGroup(group);
//        this.btnregistrar.setOnAction(e->{
//            try {
//                FXMLLoader loader = new FXMLLoader(getClass().getResource("RegistrarUsuarios.fxml"));
//                Parent vista = loader.load();
//
//                // Pasar datos al controlador del nuevo FXML
//                RegistrarUsuarioController controlador = loader.getController();
////                controlador.recibirID(Id);
//
//                // Reemplazar el contenido del AnchorPane
//                anchorUsuarios.getChildren().setAll(vista);
//
//                // Opcional: Anclar la vista cargada a todos los bordes
//                AnchorPane.setTopAnchor(vista, 0.0);
//                AnchorPane.setBottomAnchor(vista, 0.0);
//                AnchorPane.setLeftAnchor(vista, 0.0);
//                AnchorPane.setRightAnchor(vista, 0.0);
//
//            } catch (IOException exception) {
//                exception.printStackTrace();
//            }
//        });

        this.tcID.setCellValueFactory(new PropertyValueFactory<>("id_usuario"));
        this.tcUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        this.tcPassword.setCellValueFactory(new PropertyValueFactory<>("password"));
        this.tcRol.setCellValueFactory(new PropertyValueFactory<>("rol"));
        this.tcActivo.setCellValueFactory(new PropertyValueFactory<>("activo"));

        this.tcEditar.setCellFactory(e-> new TableCell<>(){
            @Override
            protected void updateItem(Button button, boolean b) {
                super.updateItem(button, b);
                // Cargar la imagen
                Image image = new Image(getClass().getResourceAsStream("/org/example/proyectosistemascontables/img/editar.png"));
                // Crear un ImageView y asignar la imagen al ImageView
                ImageView imageView = new ImageView(image);

                // Establecer el tamaño de la imagen (opcional)
                imageView.setFitWidth(24);  // Ancho
                imageView.setFitHeight(24); // Alto
                imageView.setPreserveRatio(true); // Mantener la relación de aspecto de la imagen

                // Establecer la imagen en el botón
                Button btneditar = new Button("",imageView);
                btneditar.setStyle("-fx-background-color: transparent;");
                btneditar.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
                btneditar.setAlignment(Pos.CENTER);

                if (b){
                    setGraphic(null);
                }else {
                    btneditar.setOnAction(e->{

                        anchorform.setVisible(true);
                        UsuarioModel usuarioModel = getTableView().getItems().get(getIndex());
//                        lblID.setText(String.valueOf(serviciosModel.getServicio_id()));
                        txtNombre.setText(usuarioModel.getNombre());
                        txtApellido.setText(usuarioModel.getApellido());
                        txtEmail.setText(String.valueOf(usuarioModel.getEmail()));
                        txtUsuario.setText(String.valueOf(usuarioModel.getUsuario()));
                        txtPassword.setText(String.valueOf(usuarioModel.getPassword()));
                        txtRol.setText(String.valueOf(usuarioModel.getRol()));
                        boolean activo = usuarioModel.getActivo();
                        if (activo){
                            rbTrue.setSelected(true);
                            rbFalse.setSelected(false);
                        }else {
                            rbFalse.setSelected(true);
                            rbTrue.setSelected(false);
                        }
                    });
                    setGraphic(btneditar);
                }
            }
        });

        this.tcEliminar.setCellFactory(e-> new TableCell<>(){
            @Override
            protected void updateItem(Button button, boolean b) {
                super.updateItem(button, b);
                // Cargar la imagen
                Image image = new Image(getClass().getResourceAsStream("/org/example/proyectosistemascontables/img/borrar.png"));
                // Crear un ImageView y asignar la imagen al ImageView
                ImageView imageView = new ImageView(image);

                // Establecer el tamaño de la imagen (opcional)
                imageView.setFitWidth(24);  // Ancho
                imageView.setFitHeight(24); // Alto
                imageView.setPreserveRatio(true); // Mantener la relación de aspecto de la imagen

                // Establecer la imagen en el botón
                Button btnEliminar = new Button("",imageView);
                btnEliminar.setStyle("-fx-background-color: transparent;");
                btnEliminar.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
                btnEliminar.setAlignment(Pos.CENTER);
                if (b){
                    setGraphic(null);
                }else {
                    btnEliminar.setOnAction(e->{

                        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Desea eliminar este servicio?");
                        Optional<ButtonType> respuesta = alert.showAndWait();
//                        if (respuesta.get() == ButtonType.OK){
//                            ServiciosModel serviciosModel = getTableView().getItems().get(getIndex());
//                            serviciosModel.delete(serviciosModel.getServicio_id());
//                            cargarDatos();
//                        }
                    });

                    setGraphic(btnEliminar);
                }
            }
        });

        cargarDatos();
    }

    public void cargarDatos(){
        UsuarioModel usuarioModel = new UsuarioModel();
        this.tvUsuarios.setItems(UsuarioModel.getUsuarios());
    }

//    public void buscarUsuario(){
//        String filtro = txtBuscar.getText();
//
//        this.tvUsuarios.setItems(UsuarioModel.buscarUsuarios(filtro));
//    }

}
