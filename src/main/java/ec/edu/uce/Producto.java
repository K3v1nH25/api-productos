package ec.edu.uce;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Producto extends PanacheEntity {
    public String nombre;
    public String descripcion;
    public Double precio;
    public Integer stock;
    public String categoria;
}