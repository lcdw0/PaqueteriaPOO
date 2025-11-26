package uam.edu.ni.AceCargo.modelo;

import javax.persistence.*;
import org.openxava.annotations.*;
import org.openxava.model.Identifiable;
import java.time.LocalDate;
import org.openxava.annotations.OnChange;
import uam.edu.ni.AceCargo.acciones.CalcularCostoEnvioAction;

@Entity
@View(members=
        "Datos Generales[" +
                "trackingExterno, tienda;" +
                "cliente;" +
                "tipoEnvio, estado;" +
                "]" +
                "Fechas[" +
                "fechaCreacion;" +
                "fechaMarcadoEntregadoPorTienda;" +
                "fechaRecepcionMiami;" +
                "fechaSalidaMiami;" +
                "fechaLlegadaNicaragua;" +
                "fechaDisponibleParaRetiro;" +
                "fechaRetiro;" +
                "]" +
                "Datos Logísticos[" +
                "pesoLibras, costoEnvioUSD;" +
                "sucursalRetiro;" +
                "]" +
                "Observaciones[" +
                "observaciones;" +
                "]"
)
@Tab(properties=
        "trackingExterno, cliente.nombreCompleto, tienda, tipoEnvio, estado, " +
                "fechaRecepcionMiami, fechaLlegadaNicaragua, fechaDisponibleParaRetiro, " +
                " pesoLibras, costoEnvioUSD")

public class PaqueteCliente extends Identifiable {

    // ------- DATOS GENERALES --------

    @Required
    @Column(length = 50)
    private String trackingExterno;   // Tracking que el cliente manda por WhatsApp

    @Column(length = 40)
    private String tienda;            // Amazon, Shein, eBay, etc.

    @Required
    @ManyToOne
    @ReferenceView("Simple")
    private Cliente cliente;

    @Required
    @Enumerated(EnumType.STRING)
    @OnChange(CalcularCostoEnvioAction.class)
    private TipoEnvio tipoEnvio;

    @Required
    @Enumerated(EnumType.STRING)
    private EstadoPaquete estado;     // Estados del flujo Miami -> NI

    // ------- FECHAS --------

    private LocalDate fechaCreacion;                  // Se crea cuando el cliente manda el tracking
    private LocalDate fechaMarcadoEntregadoPorTienda; // Cuando la tienda marca "delivered"
    private LocalDate fechaRecepcionMiami;            // Fecha en que sí se recibe en bodega Miami
    private LocalDate fechaSalidaMiami;               // Fecha en que salió el contenedor/avión
    private LocalDate fechaLlegadaNicaragua;          // Llegada al país
    private LocalDate fechaDisponibleParaRetiro;      // Cuando ya está listo para entregar
    private LocalDate fechaRetiro;                    // El cliente lo retiró

    // ------- DATOS LOGÍSTICOS --------

    @OnChange(CalcularCostoEnvioAction.class)
    private Double pesoLibras;

    private Double costoEnvioUSD;

    @ManyToOne
    @DescriptionsList
    private Sucursal sucursalRetiro;

    // ------- OBSERVACIONES --------

    @Stereotype("MEMO")
    private String observaciones;

    // ============================================================
    // ENUMS
    // ============================================================

    public enum TipoEnvio {
        AEREO, MARITIMO
    }

    public enum EstadoPaquete {
        PREALERTADO,
        MARCADO_ENTREGADO_POR_TIENDA,
        RECIBIDO_MIAMI,
        EN_BODEGA_MIAMI,
        ASIGNADO_A_CONTENEDOR,
        EN_TRANSITO_HACIA_NI,
        EN_ADUANA_NI,
        EN_OFICINA_NI,
        LISTO_PARA_RETIRO,
        RETIRADO,
        INCIDENCIA
    }

    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

    public String getTrackingExterno() { return trackingExterno; }
    public void setTrackingExterno(String trackingExterno) { this.trackingExterno = trackingExterno; }

    public String getTienda() { return tienda; }
    public void setTienda(String tienda) { this.tienda = tienda; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public TipoEnvio getTipoEnvio() { return tipoEnvio; }
    public void setTipoEnvio(TipoEnvio tipoEnvio) { this.tipoEnvio = tipoEnvio; }

    public EstadoPaquete getEstado() { return estado; }
    public void setEstado(EstadoPaquete estado) { this.estado = estado; }

    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDate fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDate getFechaMarcadoEntregadoPorTienda() { return fechaMarcadoEntregadoPorTienda; }
    public void setFechaMarcadoEntregadoPorTienda(LocalDate fechaMarcadoEntregadoPorTienda) {
        this.fechaMarcadoEntregadoPorTienda = fechaMarcadoEntregadoPorTienda;
    }

    public LocalDate getFechaRecepcionMiami() { return fechaRecepcionMiami; }
    public void setFechaRecepcionMiami(LocalDate fechaRecepcionMiami) { this.fechaRecepcionMiami = fechaRecepcionMiami; }

    public LocalDate getFechaSalidaMiami() { return fechaSalidaMiami; }
    public void setFechaSalidaMiami(LocalDate fechaSalidaMiami) { this.fechaSalidaMiami = fechaSalidaMiami; }

    public LocalDate getFechaLlegadaNicaragua() { return fechaLlegadaNicaragua; }
    public void setFechaLlegadaNicaragua(LocalDate fechaLlegadaNicaragua) { this.fechaLlegadaNicaragua = fechaLlegadaNicaragua; }

    public LocalDate getFechaDisponibleParaRetiro() { return fechaDisponibleParaRetiro; }
    public void setFechaDisponibleParaRetiro(LocalDate fechaDisponibleParaRetiro) {
        this.fechaDisponibleParaRetiro = fechaDisponibleParaRetiro;
    }

    public LocalDate getFechaRetiro() { return fechaRetiro; }
    public void setFechaRetiro(LocalDate fechaRetiro) { this.fechaRetiro = fechaRetiro; }

    public Double getPesoLibras() { return pesoLibras; }
    public void setPesoLibras(Double pesoLibras) { this.pesoLibras = pesoLibras; }

    public Double getCostoEnvioUSD() { return costoEnvioUSD; }
    public void setCostoEnvioUSD(Double costoEnvioUSD) { this.costoEnvioUSD = costoEnvioUSD; }

    public Sucursal getSucursalRetiro() { return sucursalRetiro; }
    public void setSucursalRetiro(Sucursal sucursalRetiro) { this.sucursalRetiro = sucursalRetiro; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @ManyToOne
    @DescriptionsList
    private LoteEnvio loteEnvio;

    public LoteEnvio getLoteEnvio() { return loteEnvio; }
    public void setLoteEnvio(LoteEnvio loteEnvio) { this.loteEnvio = loteEnvio; }

}