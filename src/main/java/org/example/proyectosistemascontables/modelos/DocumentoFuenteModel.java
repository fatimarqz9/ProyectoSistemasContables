package org.example.proyectosistemascontables.modelos;

public class DocumentoFuenteModel {
    private Integer id_documento;
    private Integer id_partida;
    private String nombre_documento;
    private String fecha_documento;
    private String descripcion;
    private String tipo_documento;
    private String fecha_creacion;

    public DocumentoFuenteModel() {
    }

    public DocumentoFuenteModel(Integer id_documento, Integer id_partida, String nombre_documento, String fecha_documento, String descripcion, String tipo_documento, String fecha_creacion) {
        this.id_documento = id_documento;
        this.id_partida = id_partida;
        this.nombre_documento = nombre_documento;
        this.fecha_documento = fecha_documento;
        this.descripcion = descripcion;
        this.tipo_documento = tipo_documento;
        this.fecha_creacion = fecha_creacion;
    }

    public Integer getId_documento() {
        return id_documento;
    }

    public void setId_documento(Integer id_documento) {
        this.id_documento = id_documento;
    }

    public Integer getId_partida() {
        return id_partida;
    }

    public void setId_partida(Integer id_partida) {
        this.id_partida = id_partida;
    }

    public String getNombre_documento() {
        return nombre_documento;
    }

    public void setNombre_documento(String nombre_documento) {
        this.nombre_documento = nombre_documento;
    }

    public String getFecha_documento() {
        return fecha_documento;
    }

    public void setFecha_documento(String fecha_documento) {
        this.fecha_documento = fecha_documento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo_documento() {
        return tipo_documento;
    }

    public void setTipo_documento(String tipo_documento) {
        this.tipo_documento = tipo_documento;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(String fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }
}
