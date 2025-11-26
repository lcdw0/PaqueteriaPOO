package uam.edu.ni.AceCargo.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import org.openxava.model.Identifiable;

@Entity
@View(name="Simple", members="nombreCompleto")
@View(members=
        "DatosPersonales[" +
                "nombreCompleto;" +
                "telefonoWhatsApp, email;" +
                "direccion;" +
                "observaciones" +
                "]"
)
@Tab(properties ="nombreCompleto, telefonoWhatsApp, email")
public class Cliente extends Identifiable {

    @Required
    @Column(length = 80)
    private String nombreCompleto;

    @Column(length = 20)
    private String telefonoWhatsApp;

    @Column(length = 80)
    private String email;

    @Column(length = 150)
    @Stereotype("MEMO")
    private String direccion;

    @Stereotype("MEMO")
    private String observaciones;

    // Getters y setters

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefonoWhatsApp() {
        return telefonoWhatsApp;
    }

    public void setTelefonoWhatsApp(String telefonoWhatsApp) {
        this.telefonoWhatsApp = telefonoWhatsApp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
