package org.example.proyectosistemascontables;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import org.example.proyectosistemascontables.modelos.UsuarioModel;
import org.mindrot.jbcrypt.BCrypt;

public class RegistrarUsuarioController {
    @FXML
    private Button btnRegistrar;

    @FXML
    private TextField txtApellido;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtPassword;

    @FXML
    private ComboBox<String> txtRol;

    @FXML
    private TextField txtUsuario;

    public void initialize(){
        this.txtRol.getItems().addAll("Admin", "Contador", "Auditor");
        this.btnRegistrar.setOnAction(e->{
            registrarUsuario();
        });
    }

    public void registrarUsuario(){
        UsuarioModel usuarioModel = new UsuarioModel();
        try {
            usuarioModel.setNombre(this.txtNombre.getText());
            usuarioModel.setApellido(this.txtApellido.getText());
            usuarioModel.setEmail(this.txtEmail.getText());
            usuarioModel.setUsuario(this.txtUsuario.getText());
            usuarioModel.setPassword(encriptarContraseña(pass()));
            usuarioModel.setRol(this.txtRol.getValue());
            usuarioModel.InsertarUsuario();

        }catch (Exception e){
            System.out.println(e);
        }
    }

    public String encriptarContraseña(String contraseña) {
        String salt = BCrypt.gensalt(); // Genera una "sal" aleatoria
        String hashedPassword = BCrypt.hashpw(contraseña, salt);
        return hashedPassword;  // Esta es la contraseña encriptada que almacenarás en la DB
    }

    public String pass(){
        if (this.txtPassword.isVisible()){
            return txtPassword.getText();
        }else{
            return txtPassword.getText();
        }
    }
}
