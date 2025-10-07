package org.example.proyectosistemascontables.modelos;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import org.example.proyectosistemascontables.Conexion.ConexionDB;
import org.mindrot.jbcrypt.BCrypt;

import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioModel {
    private Integer id_usuario;
    private String nombre;
    private String apellido;
    private String email;
    private String usuario;
    private String password;
    private String rol;

    public UsuarioModel() {
    }

    public UsuarioModel(Integer id_usuario, String nombre, String apellido, String email, String usuario, String password, String rol, Boolean activo) {
        this.id_usuario = id_usuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
        this.activo = activo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public Boolean getActivo() {
        return activo;
    }
    

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    private Boolean activo;

    public boolean desencriptarContraseña(String contraseña, String contraseñadb) {
        try{
            return BCrypt.checkpw(contraseña, contraseñadb);  // Devuelve true si las contraseñas coinciden
        } catch (Exception e) {
              //Alert alert = new Alert(Alert.AlertType.ERROR, "Credenciales Incorreptas");
              //alert.setTitle("ERROR al ingresar");
            // alert.show();

            return false;
        }

    }

    public Boolean Ingresar(String user,String pass){
        Boolean existe = false;
        String contra="";
        int id = 0;
        Connection connection = ConexionDB.connection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("Select password,id_usuario from tblUsuarios WHERE usuario = ?");
            preparedStatement.setString(1, user);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                contra = resultSet.getString("password");
                id = resultSet.getInt("id_usuario");
                existe = desencriptarContraseña(pass, contra);
            }

            return existe;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public int recogerID(String user){
        Connection connection = ConexionDB.connection();
        String passs;
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("Select id_usuario from tblUsuarios WHERE usuario = ?");
            preparedStatement.setString(1, user);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return resultSet.getInt("id_usuario");
            }
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public String recogerRol(int id){
        Connection connection = ConexionDB.connection();
        String passs;
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("Select rol from tblUsuarios WHERE id_usuario = ?");
            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return resultSet.getString("rol");
            }
            return "";
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    public static ObservableList<UsuarioModel> getUsuario(int id){
        Connection connection = ConexionDB.connection();
        ObservableList<UsuarioModel> usuario = FXCollections.observableArrayList();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM tblUsuarios WHERE id_usuario = ?");
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                UsuarioModel usuarioModel = new UsuarioModel(
                        resultSet.getInt("id_usuario"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("email"),
                        resultSet.getString("usuario"),
                        resultSet.getString("password"),
                        resultSet.getString("rol"),
                        resultSet.getBoolean("activo")
                );
                usuario.add(usuarioModel);
            }
            return usuario;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static ObservableList<UsuarioModel> getUsuarios(){
        Connection connection = ConexionDB.connection();
        ObservableList<UsuarioModel> usuarios = FXCollections.observableArrayList();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM tblUsuarios");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                UsuarioModel usuariosmodel = new UsuarioModel(
                        resultSet.getInt("id_usuario"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("email"),
                        resultSet.getString("usuario"),
                        resultSet.getString("password"),
                        resultSet.getString("rol"),
                        resultSet.getBoolean("activo")
                );
                usuarios.add(usuariosmodel);
            }
            return usuarios;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int updateUsuario(int id){
        Connection connection= ConexionDB.connection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE tblUsuarios " +
                    "SET nombre=?, apellido=?, email=?, usuario=?, password=?, rol=?, activo=? WHERE id_usuario=?;");
            try {
                preparedStatement.setString(1, this.nombre);
                preparedStatement.setString(2, this.apellido);
                preparedStatement.setString(3, this.email);
                preparedStatement.setString(4, this.usuario);
                preparedStatement.setString(5, this.password);
                preparedStatement.setString(6, this.rol);
                preparedStatement.setBoolean(7, this.activo);
                preparedStatement.setInt(8, id);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

//    public int updateEmpleadoSinfoto(int id){
//        Connection connection= ConexionDB.connection();
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement("UPDATE tbl_empleados " +
//                    "SET nombre=?, telefono=?, correo=?, cargo=? WHERE empleado_id=?;");
//            preparedStatement.setString(1, this.nombre);
//            preparedStatement.setString(2, this.telefono);
//            preparedStatement.setString(3, this.correo);
//            preparedStatement.setString(4, this.cargo);
//            preparedStatement.setInt(5, id);
//
//            return preparedStatement.executeUpdate();
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//    }
//    public Image cargarImagen(int id){
//        Connection connection = ConexionDB.connection();
//        try {
//            PreparedStatement preparedStatement = connection.prepareStatement("SELECT foto FROM tbl_empleados WHERE empleado_id = ?");
//            preparedStatement.setInt(1, id);
//            ResultSet resultSet = preparedStatement.executeQuery();
//            if(resultSet.next()){
//                byte[] imagen = resultSet.getBytes("foto");
//                if (imagen != null){
//                    InputStream inputStream = new ByteArrayInputStream(imagen);
//                    return new Image(inputStream);
//                }else{
//                    return null;
//                }
//            }else{
//                return null;
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//
//    }
    public int InsertarUsuario(){
        Connection connection= ConexionDB.connection();
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO " +
                    "tblUsuarios(nombre, apellido, email, usuario, password, rol)" +
                    "VALUES (?, ?, ?, ?, ?, ?);");
            try {
                preparedStatement.setString(1, this.nombre);
                preparedStatement.setString(2, this.apellido);
                preparedStatement.setString(3, this.email);
                preparedStatement.setString(4, this.usuario);
                preparedStatement.setString(5, this.password);
                preparedStatement.setString(6, this.rol);
//                preparedStatement.setBoolean(7, this.activo);


//                FileInputStream file =  new FileInputStream(this.foto);
//                try {
//                    byte[] imagen = file.readAllBytes();
//                    preparedStatement.setBytes(7, imagen);
//                } catch (IOException e) {
//                    throw new RuntimeException(e);
//                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static ObservableList<UsuarioModel> buscarUsuarios(String filtro) {
        Connection connection = ConexionDB.connection();
        ObservableList<UsuarioModel> usuarios = FXCollections.observableArrayList();
        String sql = "SELECT * FROM tblUsuarios WHERE usuario LIKE ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            String likeFiltro = "%" + filtro + "%";
//            preparedStatement.setInt(1, Integer.valueOf(likeFiltro));
            preparedStatement.setString(1, likeFiltro);
//            preparedStatement.setString(3, likeFiltro);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                UsuarioModel usuariosModel = new UsuarioModel(
                        resultSet.getInt("id_usuario"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("email"),
                        resultSet.getString("usuario"),
                        resultSet.getString("password"),
                        resultSet.getString("rol"),
                        resultSet.getBoolean("activo")
                );
                usuarios.add(usuariosModel);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }

}
