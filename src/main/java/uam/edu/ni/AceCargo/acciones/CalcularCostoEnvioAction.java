package uam.edu.ni.AceCargo.acciones;

import uam.edu.ni.AceCargo.modelo.PaqueteCliente;
import uam.edu.ni.AceCargo.modelo.TarifaEnvio;
import org.openxava.actions.OnChangePropertyBaseAction;
import org.openxava.jpa.XPersistence;

import java.util.List;

public class CalcularCostoEnvioAction extends OnChangePropertyBaseAction {

    @Override
    public void execute() throws Exception {

        // Leemos valor de peso y tipo desde la vista
        Object pesoObj = getView().getValue("pesoLibras");
        Object tipoObj = getView().getValue("tipoEnvio");

        if (pesoObj == null || tipoObj == null) return;

        // Peso a double aunque venga como BigDecimal/String
        double peso;
        if (pesoObj instanceof Number) {
            peso = ((Number) pesoObj).doubleValue();
        } else {
            peso = Double.parseDouble(pesoObj.toString());
        }

        // Tipo a enum
        PaqueteCliente.TipoEnvio tipo =
                PaqueteCliente.TipoEnvio.valueOf(tipoObj.toString());

        // Buscar tarifa en BD
        Double tarifa = obtenerTarifaPorLibra(tipo);
        if (tarifa == null) {
            // Defaults por si no hay registros en TarifaEnvio
            switch (tipo) {
                case MARITIMO: tarifa = 3.0; break;
                case AEREO:    tarifa = 7.0; break;
                default:       tarifa = 0.0;
            }
        }

        double costo = peso * tarifa;

        // Poner el valor calculado en el campo costoEnvioUSD
        getView().setValue("costoEnvioUSD", costo);
    }

    private Double obtenerTarifaPorLibra(PaqueteCliente.TipoEnvio tipo) {
        List<TarifaEnvio> tarifas = XPersistence.getManager()
                .createQuery("from TarifaEnvio t where t.tipoEnvio = :tipo", TarifaEnvio.class)
                .setParameter("tipo", tipo)
                .getResultList();

        if (tarifas.isEmpty()) return null;
        return tarifas.get(0).getPrecioPorLibraUSD();
    }
}
