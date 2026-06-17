
package ec.edu.espoch.ejemplocalculadora.view;

import ec.edu.espoch.ejemplocalculadora.controlador.ControlCalculadora;


public class View {
   
    
    private ControlCalculadora controlador ;
    private String numeroUno;
    private String numeroDos;
    
    public View(){    
    controlador = new ControlCalculadora(this);    
}
    public String Enviarnumero(String Uno ){
        return Uno;
                }
    public String numeroDos(String Dos){
     return Dos;
    }
     
    public String getNumeroUno() {
        return numeroUno;
    }

    public void setNumeroUno(String numeroUno) {
        this.numeroUno = numeroUno;
    }

    public String getNumeroDos() {
        return numeroDos;
    }

    public void setNumeroDos(String numeroDos) {
        this.numeroDos = numeroDos;
    }
    
   
    public void mostrar (double resultado){
         System.out.println("El resultado es" + resultado );
    }    
    public void boton(){
    controlador.controlar();
    }
   public void mostrarError (){
       System.out.println("Error,datos incorrectos ");
   }
    
    }
         
         
     
 
    

