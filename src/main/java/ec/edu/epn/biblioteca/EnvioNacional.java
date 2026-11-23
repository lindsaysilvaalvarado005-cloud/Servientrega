package ec.edu.epn.biblioteca;

public class EnvioNacional extends Envio{
    private boolean entregaDomicilio;

    public EnvioNacional(String guia, String destinatario, String ciudadDestino, double pesoKg, boolean entregaDomicilio) {
        super(guia, destinatario, ciudadDestino, pesoKg);
        this.entregaDomicilio = entregaDomicilio;
    }

    public boolean isEntregaDomicilio() {
        return entregaDomicilio;
    }

    public void setEntregaDomicilio(boolean entregaDomicilio) {
        this.entregaDomicilio = entregaDomicilio;
    }

    //Implementa a su manera el metodo abstracto que tenia su padre la clase Envio
    //El manejo basico(2.00 por kilo) ahora va a vivir en esta clase,porque la claseEnvio ya no calculo costos.
    @Override
    public double calcularCosto() {
        double costo=kilosFacturables()*2.00;
        if(entregaDomicilio){
            costo=costo*1.50;
        }
        return costo;
    }

    @Override
    public String describir() {
        String domicilio="no";
        if(entregaDomicilio){
            domicilio="si";
        }
        return super.describir()+" |Domicilio:"+domicilio;
    }
}
