package ec.edu.epn.biblioteca;

public class EnvioInternacional extends Envio {
    private double valorFobUsd;

    public EnvioInternacional(String guia, String destinatario, String ciudadDestino, double pesoKg, double valorFobUsd) {
        super(guia, destinatario, ciudadDestino, pesoKg);
        this.valorFobUsd = valorFobUsd;
    }

    public double getValorFobUsd() {
        return valorFobUsd;
    }

    public void setValorFobUsd(double valorFobUsd) {
        this.valorFobUsd = valorFobUsd;
    }

    //Regla 4x4:hasta 4kg y hasta 400 dolares de costo.Las dos condiciones a la vez
    public boolean cumple4x4(){
        return getPesoKg()<=4 && valorFobUsd<=400;
    }

    //Implementar metodo abstracto de Envio
    //6.00 por kilo facturable + 20 de arancel
    @Override
    public double calcularCosto() {
        return kilosFacturables()*6.00+20.00;
    }

    @Override
    public String describir() {
        return super.describir()+" | Valor de la compra: "+valorFobUsd+" USD";
    }
}
