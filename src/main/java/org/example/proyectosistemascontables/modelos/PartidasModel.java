package org.example.proyectosistemascontables.modelos;

public class PartidasModel {
    private Integer id_partida;
    private Integer id_usuario;
    private Integer numero_partida;
    private String fecha;
    private String concepto;

    public PartidasModel() {
    }

    public PartidasModel(Integer id_partida, Integer id_usuario, Integer numero_partida, String fecha, String concepto) {
        this.id_partida = id_partida;
        this.id_usuario = id_usuario;
        this.numero_partida = numero_partida;
        this.fecha = fecha;
        this.concepto = concepto;
    }

    public Integer getId_partida() {
        return id_partida;
    }

    public void setId_partida(Integer id_partida) {
        this.id_partida = id_partida;
    }

    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Integer getNumero_partida() {
        return numero_partida;
    }

    public void setNumero_partida(Integer numero_partida) {
        this.numero_partida = numero_partida;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }
}
