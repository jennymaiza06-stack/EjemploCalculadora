
package ec.edu.espoch.ejemplocalculadora.modelo.Acceso;

import ec.edu.espoch.ejemplocalculadora.modelo.Interfaces.InterCalculadora;
import ec.edu.espoch.ejemplocalculadora.modelo.Objetos.Calculadora;


public class Calculadoras implements InterCalculadora {

   
    public double sumar(Calculadora calculadora ){
        
        return calculadora.getNumeroUno()+ calculadora.getNumeroDos();
    }
    
}

