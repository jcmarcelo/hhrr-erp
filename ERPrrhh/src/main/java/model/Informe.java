
package model;

public class Informe {
    private String tipo;
    private String periodo;

    public Informe(String tipo, String periodo) {
        this.tipo = tipo;
        this.periodo = periodo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }
    
}
