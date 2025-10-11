package org.example.proyectosistemascontables.modelos;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.proyectosistemascontables.Conexion.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DetallesPartidaModel {
    private Integer id_detalle;
    private Integer id_partida;
    private Integer id_cuenta;
    private Integer id_usuario;
    private String descripcion;
    private Double debe;
    private Double haber;
    private String fecha_creacion;

    public DetallesPartidaModel() {
    }

    public DetallesPartidaModel(Integer id_partida, String descripcion, Double debe, Double haber) {
        this.id_partida = id_partida;
        this.descripcion = descripcion;
        this.debe = debe;
        this.haber = haber;
    }

//    public static ObservableList<DetallesPartidaModel> getCuentaTabla(){
//        ObservableList<DetallesPartidaModel> detalle = FXCollections.observableArrayList();
//
//        DetallesPartidaModel detallepartida = new DetallesPartidaModel(
//
//        )
//
//
//                usuario.add(usuarioModel);
//
//            return usuario;
//
//    }

    public DetallesPartidaModel(Integer id_detalle, Integer id_partida, Integer id_cuenta, Integer id_usuario, String descripcion, Double debe, Double haber, String fecha_creacion) {
        this.id_detalle = id_detalle;
        this.id_partida = id_partida;
        this.id_cuenta = id_cuenta;
        this.id_usuario = id_usuario;
        this.descripcion = descripcion;
        this.debe = debe;
        this.haber = haber;
        this.fecha_creacion = fecha_creacion;
    }

    public Integer getId_detalle() {
        return id_detalle;
    }

    public void setId_detalle(Integer id_detalle) {
        this.id_detalle = id_detalle;
    }

    public Integer getId_partida() {
        return id_partida;
    }

    public void setId_partida(Integer id_partida) {
        this.id_partida = id_partida;
    }

    public Integer getId_cuenta() {
        return id_cuenta;
    }

    public void setId_cuenta(Integer id_cuenta) {
        this.id_cuenta = id_cuenta;
    }

    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getDebe() {
        return debe;
    }

    public void setDebe(Double debe) {
        this.debe = debe;
    }

    public Double getHaber() {
        return haber;
    }

    public void setHaber(Double haber) {
        this.haber = haber;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(String fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }
}
