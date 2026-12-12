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
        String codigo = "V-" + System.currentTimeMillis(); 
        String unidadVenta = "kg";                         
        double kgPorUnidad = 1;
        ProductoPerecedero v;

         switch (tipo.toLowerCase()) {
            case "hoja":
                v= new VerduraDeHoja(true,codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_HOJA), 
                        fechaCosecha,
                        peso, precioPorKg,
                        4,                          
                        precioPorKg);               
                      break;
            case "tuberculo":
                 v= new Tuberculo(true,codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_TUBERCULO),
                        fechaCosecha,
                        peso, precioPorKg,
                        15,                         
                        precioPorKg);
                      break;
            case "legumbre":
                v= new Legumbre(true,codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_LEGUMBRE),
                        fechaCosecha,
                        peso, precioPorKg,
                        8,                          
                        precioPorKg);
                      break;
            case "organico":
                v= new Organico("Sin certificar",codigo, unidadVenta, nombre, kgPorUnidad,fechaCosecha.plusDays(Reglas.VIDA_UTIL_ORGANICO),
                        fechaCosecha,
                        peso, precioPorKg,
                        6,                         
                        precioPorKg,
                        Reglas.VIDA_UTIL_ORGANICO); 
                      break;
            default:
                throw new IllegalArgumentException(
                        "Tipo de verdura no válido: " + tipo
                        + ". Verduras disponibles: hoja, tuberculo, legumbre u organico.");
        }//fin del swith
         v.setEstrategiaMerma(new MermaPorTasa(v.getTasaMerma()));
        return v;
    }//fin de metodo estatico
 }//fin de clase FabricaVerduras
    

