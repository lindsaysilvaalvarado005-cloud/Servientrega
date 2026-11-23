package ec.edu.epn.biblioteca;
//Clase abstracta:representa la idea general de un envio pero
//no se pueden crear objetos de la clase envio directamente,solo sus hijos
public abstract class Envio {
    private String guia;
    private String destinatario;
    private String ciudadDestino;
    private double pesoKg;

    //Una clase abstracta tiene un constructor,tambien lo pueden usar las hijas con super
    public Envio(String guia, String destinatario, String ciudadDestino, double pesoKg) {
        this.guia = guia;
        this.destinatario = destinatario;
        this.ciudadDestino = ciudadDestino;
        setPesoKg(pesoKg);
    }

    public String getGuia() {
        return guia;
    }

    public void setGuia(String guia) {
        this.guia = guia;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    //solo guarda el peso mayor que cero
    public void setPesoKg(double pesoKg) {
        if(pesoKg>0){
            this.pesoKg = pesoKg;
        }

    }

    //Metodo concreto:es igual para todos los envios por eso se implementa en el padre
    //Se cobra por kilos completos:2.3kg paga 3 kilos y 2.0 paga 2kilos
    public int kilosFacturables(){
        int kilos=(int)pesoKg;

        if(pesoKg>kilos){
            kilos++;
        }
        return kilos;
    }

    //Metodo abstracto:todo envio tiene un costo pero cada hijo lo calcula de manera distinta
    //no tiene cuerpo,cada clase esta obligada a implementarlo

    public abstract double calcularCosto();

    public String describir(){
        return "GUIA: "+guia+" | "+destinatario+" | "+ciudadDestino+" | "+pesoKg+"kg";
    }

}
