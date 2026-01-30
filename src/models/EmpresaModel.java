package models;

public class EmpresaModel {
    private int id;
    private String nombre;

    public EmpresaModel(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return this.nombre; 
    }
}