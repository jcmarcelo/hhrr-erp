
package model;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String nombre;
    private String direccion;
    private String cif;
    private ArrayList<Proyecto> proyectos;

    
    public Empresa(String nombre, String direccion, String cif, List<Proyecto> proyectos) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.cif = cif;
        this.proyectos = new ArrayList<>();
    }
    
    /*public void agregarProyecto(Proyecto p) {
        this.proyectos.add(p);
    }
    public void eliminarProyecto(Proyecto p) {
        this.proyectos.remove(p);
    }
    public Proyecto buscarProyecto(String nombre) {
        for (Proyecto p : proyectos) {
            if (p.getNombre().equals(nombre)) {
                return p;
            }
        }
        return null; 
    } */

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCif() {
        return cif;
    }

    public void setCif(String cif) {
        this.cif = cif;
    }

    public ArrayList<Proyecto> getProyectos() {
        return proyectos;
    }

    public void setProyectos(ArrayList<Proyecto> proyectos) {
        this.proyectos = proyectos;
    }
    
}
