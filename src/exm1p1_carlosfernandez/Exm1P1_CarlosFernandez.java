/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exm1p1_carlosfernandez;

import java.util.Scanner;

/**
 *
 * @author cdfer
 */
public class Exm1P1_CarlosFernandez {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;
        do {
            opcion = MenudeOpciones(entrada);
             switch(opcion){
                case 1 -> {
                    System.out.println("BIENVENIDO AL CONVERTIDOR DE BINARIO A DECIMAL");
                    boolean EsValida = false;
                    String CadenaIngresada = "";
                    entrada.nextLine();
                    System.out.print("Ingrese una cadena binaria (8 caracteres y solo 0s y 1s ): ");
                    CadenaIngresada = entrada.nextLine();
                    if ( Tiene8caracteres(CadenaIngresada) && EsCodigoBinario(CadenaIngresada) ) {
                        EsValida=true;
                        System.out.println("Muy Bien su codigo binario es valido");
                        
                    }else{
                        if (!Tiene8caracteres(CadenaIngresada)) {
                            System.out.println("ERROR: Su cadena debe de tener 8 caracteres exactos ");
                            
                        }//FIN error no tiene 8 caracteres
                        
                        if (!EsCodigoBinario(CadenaIngresada)) {
                            System.out.println("ERROR: Su cadena no es binaria ");
                        }// FIN ERROR cadena no binaria 
                    }//FIN del else 
                    
                   
                    System.out.println("Su cadena Binaria es : "+CadenaIngresada +" Decimal-> "+BinarioADecimal(CadenaIngresada) );
                   
                }//FIN del Case 1
                case 2 -> {
                    System.out.println("Ingrese la cadena principal: ");
                    String CadenaPrincipal = entrada.nextLine();
                    System.out.println("Ingrese la cadena a buscar: ");
                    String CadenaBuscar = entrada.nextLine();
                }// FIN del case 2
                case 3 ->{
                    
                }// FIN del case 3
                case 4 -> {
                    System.out.println("Cheque bro");
                }
                
                default -> System.out.println("Opcion invalida bro");
            }//FIN del switch 
        } while (opcion != 4);
            //MenudeOpciones(entrada);
           
            
        
       
        
      
        
    }//FIN del main 
    
    public static boolean Tiene8caracteres(String cadena){
        boolean Valida = false;
        if (cadena.length()==8) {
            Valida = true;
        }
        
        return Valida;
        
        
    
    }// FIN de verificacion de si tiene 8 caracteres 
    
    public static boolean EsCodigoBinario (String cadena){
        boolean Valida = true;
        for (int i = 0; i < cadena.length(); i++) {
            char texto = cadena.charAt(i);
            if (texto != '1' && texto != '0') {
              Valida = false;  
              break;
            }// FIN del if verifica si 
        }//FIN del for para recorrer la palabra
        return Valida;
    }
    
    public static int  MenudeOpciones(Scanner lector){
        int opcion = 0;
        System.out.println("=====MENU====");
        System.out.println("1. Binario a Decimal ");
        System.out.println("2. Replace Manual ");
        System.out.println("3. Reemplazo de Palabras ");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opcion: ");
        
        opcion = lector.nextInt();
        
        
        return opcion;
         
        
    }// FIN Del metodo Menu 
    
    public static int BinarioADecimal(String cadena){
        int Decimal = 0;
        int Potencia = 1;// SI siempre comenzamos en la posicion 0 cualquier numero elevado a la 0 es 1
        
        for (int i = cadena.length()-1 ; i >= 0; i--) {// La leemos de atras hacia adelante para poder seguir el patron 
            char c = cadena.charAt(i);
            if (c=='1') {
                Decimal += Potencia;
            }
            Potencia *=2;
            
        }//
        return Decimal;
        
        
    }
//
//    public static boolean ContainsManual (String TextoCompleto, String Buscar){
//        
//        if (Buscar.length() > TextoCompleto.length()) {
//            return false;
//        }
//        
//        for (int i = 0; i < 10; i++) {
//            
//        }
//        
//    }

    
}// FIN de la clase 
