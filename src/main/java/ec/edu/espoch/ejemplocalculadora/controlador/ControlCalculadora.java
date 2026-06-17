
package ec.edu.espoch.ejemplocalculadora.controlador;


import ec.edu.espoch.ejemplocalculadora.modelo.Acceso.Calculadoras;
import ec.edu.espoch.ejemplocalculadora.modelo.Interfaces.InterCalculadora;
import ec.edu.espoch.ejemplocalculadora.modelo.Objetos.Calculadora;
import ec.edu.espoch.ejemplocalculadora.view.View;

public class ControlCalculadora {
       
private Calculadora calculadora;
private View view;
    
public ControlCalculadora(View view)  {
calculadora = new Calculadora ();
this.view = view;

}
InterCalculadora metodosCalcular=new Calculadoras();
    public void controlar (){
        try {
        double numeroUno=Double.parseDouble(view.getNumeroUno());
        double numeroDos=Double.parseDouble(view.getNumeroDos());
        calculadora.setNumeroUno(numeroUno);
        calculadora.setNumeroDos(numeroDos);
        
        double resultado=metodosCalcular.sumar(calculadora);
        view.mostrar(resultado);
      
        } catch (Exception e) {
            view.mostrarError();
        }
  
    }
           
   
}
