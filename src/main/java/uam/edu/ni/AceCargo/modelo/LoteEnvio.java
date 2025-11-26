package uam.edu.ni.AceCargo.modelo;

import org.openxava.annotations.*;
import org.openxava.model.Identifiable;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Collection;

@Entity
@View(members=
        "Datos del Lote[" +
                "codigoLote;" +
                "tipoEnvio, estado;" +
                "fechaSalidaMiami, fechaEstimadaLlegada, fechaLlegadaReal;" +
                "]" +
                "Paquetes en este lote[" +
                "paquetes;" +
                "]" +
                "Observaciones[" +
                "observaciones;" +
                "]"
)
@Tab(properties=
        "codigoLote, tipoEnvio, estado, " +
                "fechaSalidaMiami, fechaEstimadaLlegada, fechaLlegadaReal"
)
public class LoteEnvio extends Identifiable {

    @Required
    @Column(length = 40)
    private String codigoLote;   // Ej: AEREO-2025-03-15-A

    @Required
    @Enumerated(EnumType.STRING)
    private PaqueteCliente.TipoEnvio tipoEnvio; // AEREO / MARITIMO (reutilizamos el enum)

    @Required
    @Enumerated(EnumType.STRING)
    private EstadoLote estado;   // Estado global del lote

    private LocalDate fechaSalidaMiami;
    private LocalDate fechaEstimadaLlegada;
    private LocalDate fechaLlegadaReal;

    @OneToMany(mappedBy = "loteEnvio")
    @ListProperties("trackingExterno, cliente.nombreCompleto, tipoEnvio, estado, pesoLibras, costoEnvioUSD")
    private Collection<PaqueteCliente> paquetes;

    @Stereotype("MEMO")
    private String observaciones;

    // ------- ENUM ESTADO LOTE --------
    public enum EstadoLote {
        CREADO,
        EN_PREPARACION,
        EN_TRANSITO,
        LLEGADO,
        CERRADO
    }

    // ------- GETTERS Y SETTERS -------

    public String getCodigoLote() { return codigoLote; }
    public void setCodigoLote(String codigoLote) { this.codigoLote = codigoLote; }

    public PaqueteCliente.TipoEnvio getTipoEnvio() { return tipoEnvio; }
    public void setTipoEnvio(PaqueteCliente.TipoEnvio tipoEnvio) { this.tipoEnvio = tipoEnvio; }

    public EstadoLote getEstado() { return estado; }
    public void setEstado(EstadoLote estado) { this.estado = estado; }

    public LocalDate getFechaSalidaMiami() { return fechaSalidaMiami; }
    public void setFechaSalidaMiami(LocalDate fechaSalidaMiami) { this.fechaSalidaMiami = fechaSalidaMiami; }

    public LocalDate getFechaEstimadaLlegada() { return fechaEstimadaLlegada; }
    public void setFechaEstimadaLlegada(LocalDate fechaEstimadaLlegada) {
        this.fechaEstimadaLlegada = fechaEstimadaLlegada;
    }

    public LocalDate getFechaLlegadaReal() { return fechaLlegadaReal; }
    public void setFechaLlegadaReal(LocalDate fechaLlegadaReal) { this.fechaLlegadaReal = fechaLlegadaReal; }

    public Collection<PaqueteCliente> getPaquetes() { return paquetes; }
    public void setPaquetes(Collection<PaqueteCliente> paquetes) { this.paquetes = paquetes; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}