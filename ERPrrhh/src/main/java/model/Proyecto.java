
package model;

import java.util.ArrayList;
import java.util.Date;

public class Proyecto {
    private String nombre;
    private String id_proyecto;

    public Proyecto(String id_proyecto, String nombre) {
        this.nombre = nombre;
        this.id_proyecto=id_proyecto;
        
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId_proyecto() {
        return id_proyecto;
    }

    public void setId_proyecto(String id_proyecto) {
        this.id_proyecto = id_proyecto;
    }

    
}
