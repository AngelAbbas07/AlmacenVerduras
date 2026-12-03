/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author drmen
 */
public class FabricaVerduras {
    
    
    public static ProductoPerecedero crear(String tipo, String nombre, LocalDate fechaCosecha, double peso, double precioPorKg){
        String codigo = "V-" + System.currentTimeMillis(); // me devuelve los milisegundos desde 1970, me sirve para que cada perdura tenga
        String unidadVenta = "kg";                         // un codigo distinto y unico pero esto es temporal despues lo cambio a algo mas personalizado
        double kgPorUnidad = 1;

         switch (tipo.toLowerCase()) {
            case "hoja":
                return new VerduraDeHoja(true,codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_HOJA), 
                        fechaCosecha,
                        peso, precioPorKg,
                        4,                          
                        precioPorKg);               

            case "tuberculo":
                return new Tuberculo(true,codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_TUBERCULO),
                        fechaCosecha,
                        peso, precioPorKg,
                        15,                         
                        precioPorKg);

            case "legumbre":
                return new Legumbre(true,codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_LEGUMBRE),
                        fechaCosecha,
                        peso, precioPorKg,
                        8,                          
                        precioPorKg);

            case "organico":
                return new Organico("Sin certificar",codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_ORGANICO),
                        fechaCosecha,
                        peso, precioPorKg,
                        6,                         
                        precioPorKg,
                        Reglas.VIDA_UTIL_ORGANICO); 

            default:
                throw new IllegalArgumentException(
                        "Tipo de verdura no válido: " + tipo
                        + ". Verduras disponibles: hoja, tuberculo, legumbre u organico.");
        }//fin del swith
    }//fin de metodo estatico
 }//fin de clase FabricaVerduras
    

