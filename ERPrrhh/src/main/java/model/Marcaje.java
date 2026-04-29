
package model;

import java.util.Date;

public class Marcaje {
    private String id;
    private String fecha;
    private String tipo_marcaje;
    private String id_usuario;

    public Marcaje(String id, String fecha, String tipo_marcaje, String id_usuario) {
        this.id = id;
        this.fecha = fecha;
        this.tipo_marcaje = tipo_marcaje;
        this.id_usuario = id_usuario;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getTipo_marcaje() {
        return tipo_marcaje;
    }

    public void setTipo_marcaje(String tipo_marcaje) {
        this.tipo_marcaje = tipo_marcaje;
    }

    public String getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(String id_usuario) {
        this.id_usuario = id_usuario;
    }

    
}
