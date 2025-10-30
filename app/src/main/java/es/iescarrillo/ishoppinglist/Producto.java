package es.iescarrillo.ishoppinglist;

import java.io.Serializable;

public class Producto implements Serializable {

    public int id;
    public String nombre;
    public String nota;
    public boolean estado;

    public Producto (){

    }
    public Producto(int id, String nombre, String nota, Boolean estado){
        this.id=id;
        this.nombre=nombre;
        this.nota=nota;
        this.estado=estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", nota='" + nota + '\'' +
                ", estado=" + estado +
                '}';
    }
}


