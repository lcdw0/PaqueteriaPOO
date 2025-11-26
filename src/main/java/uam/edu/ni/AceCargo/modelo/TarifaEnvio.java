package uam.edu.ni.AceCargo.modelo;

import org.openxava.annotations.*;
import org.openxava.model.Identifiable;

import javax.persistence.*;

@Entity
@Tab(properties = "tipoEnvio, precioPorLibraUSD")
@View(members =
        "Datos de la tarifa[" +
                "tipoEnvio, precioPorLibraUSD;" +
                "descripcion;" +
                "]"
)
public class TarifaEnvio extends Identifiable {

    @Required
    @Enumerated(EnumType.STRING)
    private PaqueteCliente.TipoEnvio tipoEnvio; // AEREO / MARITIMO

    @Required
    @Column(precision = 10, scale = 2)
    private Double precioPorLibraUSD;          // Ej: 3.00, 7.00

    @Stereotype("MEMO")
    private String descripcion;

    // GETTERS y SETTERS

    public PaqueteCliente.TipoEnvio getTipoEnvio() {
        return tipoEnvio;
    }

    public void setTipoEnvio(PaqueteCliente.TipoEnvio tipoEnvio) {
        this.tipoEnvio = tipoEnvio;
    }

    public Double getPrecioPorLibraUSD() {
        return precioPorLibraUSD;
    }

    public void setPrecioPorLibraUSD(Double precioPorLibraUSD) {
        this.precioPorLibraUSD = precioPorLibraUSD;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
