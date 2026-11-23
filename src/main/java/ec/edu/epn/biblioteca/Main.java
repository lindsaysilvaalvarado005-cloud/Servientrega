package ec.edu.epn.biblioteca;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        HashMap <String,Envio> enTransito=new HashMap<>();
        ArrayList<Envio> entregados=new ArrayList<>();
        int contador=1001;
        int opcion=0;

        while(opcion!=5){
            System.out.println("---------------------");
            System.out.println("Bienvenido al sistema de envios de Servientrega");
            System.out.println("1.Registrar Envio");
            System.out.println("2.Consultar Envios");
            System.out.println("3.Entregar Envio");
            System.out.println("4.Listar Entregados");
            System.out.println("5.Salir");
            System.out.print("Opcion: ");
            opcion=Integer.parseInt(sc.nextLine());

            if(opcion==1){
                System.out.print("Tipo de servicio: (1.Nacional,2.Express,3.Internacional: ");
                int tipo=Integer.parseInt(sc.nextLine());
                System.out.print("Destinatario: ");
                String destinatario=sc.nextLine();
                System.out.print("Ciudad Destino: ");
                String ciudadDestino=sc.nextLine();
                System.out.print("Peso en kilos: ");
                double peso=Double.parseDouble(sc.nextLine());

                if(peso<=0){
                    System.out.println("El peso debe ser mnayor a cero.No se registra el envio");
                }else{
                    Envio envio=null;

                    if(tipo==1){
                        System.out.print("Entrega a domicilio(S/N): ");
                        boolean domicilio=sc.nextLine().equalsIgnoreCase("S");
                        String guia="NAC"+String.valueOf(contador);
                        envio=new EnvioNacional(guia,destinatario,ciudadDestino,peso,domicilio);
                    }else if(tipo==2){
                        System.out.print("Entrega a domicilio(S/N): ");
                        boolean domicilio=sc.nextLine().equalsIgnoreCase("S");
                        System.out.print("El cliente eligio entrega en 24h? (S/N): ");
                        boolean en24Horas=sc.nextLine().equalsIgnoreCase("S");
                        String guia="EXP"+String.valueOf(contador);

                        if(en24Horas){
                            envio=new EnvioExpress(guia,destinatario,ciudadDestino,peso,domicilio,24);
                        }else{
                            envio=new EnvioExpress(guia,destinatario,ciudadDestino,peso,domicilio);
                        }
                    } else if (tipo==3) {
                        System.out.print("Valor de la compra en dolares: ");
                        double valor=Double.parseDouble(sc.nextLine());
                        String guia="INT"+String.valueOf(contador);
                        EnvioInternacional internacional=new EnvioInternacional(guia,destinatario,ciudadDestino,peso,valor);

                        if(internacional.cumple4x4()){
                            envio=internacional;
                        }else {
                            System.out.println("Envio Rechazado no cumple la regla 4x4 de la aduana");
                        }
                    }else{
                        System.out.println("Tipo de servicio invalido");
                    }

                    if(envio!=null){
                        enTransito.put(envio.getGuia(),envio);
                        contador++;
                        System.out.println("Envio registrado: Guia "+envio.getGuia());
                        System.out.println("Costo: "+envio.calcularCosto());
                    }
                }
            } else if (opcion==2) {
                System.out.print("Ingrese la guia: ");
                String guia=sc.nextLine();
                if(enTransito.containsKey(guia)){
                    Envio envio=enTransito.get(guia);
                    System.out.println(envio.describir());
                    System.out.println("Costo: "+envio.calcularCosto());
                }else{
                    System.out.println("No existe un envio en transito con esa guia");
                }
            } else if (opcion==3) {
                System.out.print("Ingrese la guia: ");
                String guia=sc.nextLine();
                if(enTransito.containsKey(guia)){
                    Envio envio=enTransito.remove(guia);
                    entregados.add(envio);
                    System.out.println("Envio "+guia+" entregado");
                }else{
                    System.out.println("No existe un envio en transito con esa guia");
                }
            } else if (opcion==4) {
                if(entregados.isEmpty()){
                    System.out.println("Todavia no hay envios entregados.Todos estan en transito");
                }else{
                    double total=0;
                    //recorrer la lista entregados,para calcular el costo total
                    for(Envio e:entregados){
                        System.out.println(e.describir());
                        total+=e.calcularCosto();
                    }
                    System.out.println("Costo total: "+total);
                }
            } else if (opcion==5) {
                System.out.println("Saliendo del sistema.");
            }else{
                System.out.println("Opcion invalida");
            }
        }
    }
}