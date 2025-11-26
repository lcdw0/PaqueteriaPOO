package uam.edu.ni.AceCargo.modelo;

import org.openxava.annotations.*;
import org.openxava.model.Identifiable;

import javax.persistence.*;

@Entity
@View(members=
        "Datos generales[" +
                "nombre;" +
                "codigo, ciudad;" +
                "direccion;" +
                "telefono;" +
                "]" +
                "Observaciones[" +
                "observaciones;" +
                "]"
)
@Tab(properties="nombre, codigo, ciudad, telefono")
public class Sucursal extends Identifiable {

    @Required
    @Column(length = 50)
    private String nombre;          // Ej: "Miami", "Managua Central"

    @Column(length = 10)
    private String codigo;          // Ej: "MIA", "MGA-C"

    @Column(length = 40)
    private String ciudad;          // Ej: "Miami, FL", "Managua"

    @Column(length = 120)
    private String direccion;

    @Column(length = 20)
    private String telefono;

    @Stereotype("MEMO")
    private String observaciones;

    // -------- GETTERS y SETTERS --------

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}