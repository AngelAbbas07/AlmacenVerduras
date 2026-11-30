/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author drmen
 */
public abstract class ProductoPerecedero extends Producto {
    
    //Atributos
    private LocalDate fechaCaducidad;
    private LocalDate fechaCosecha;
    
    private double pesoDisponible;
    private double precioPorkg;
    private double temperaturaAlmacenamiento;
    private EstrategiaMerma estrategiaMerma;
    
    public ProductoPerecedero(String codigo, String unidadVenta, String nombre, double kgPorUnidad,
    LocalDate fechaCaducidad, LocalDate fechaCosecha, double pesoDisponible, double precioPorKg, double temperaturaAlmacemiento) {
        super(codigo, unidadVenta, nombre, kgPorUnidad);
        this.fechaCaducidad = fechaCaducidad;
        this.fechaCosecha = fechaCosecha;
        this.pesoDisponible = pesoDisponible;
        this.precioPorkg = precioPorKg;
        this.temperaturaAlmacenamiento  = temperaturaAlmacemiento;
        
        if(fechaCaducidad == null  || fechaCosecha == null){
            System.out.println("las fechas de caducidad y cosecha no pueden estar vacias");
            
        }
        if(fechaCaducidad.isBefore(fechaCosecha)){
            System.out.println("La fecha de caducidad debe ser anterior a la cosecha ");
        }
     
    }

    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    public LocalDate getFechaCosecha() {
        return fechaCosecha;
    }

    public double getPesoDisponible() {
        return pesoDisponible;
    }

    public double getPrecioPorkg() {
        return precioPorkg;
    }

    public double getTemperaturaAlmacenamiento() {
        return temperaturaAlmacenamiento;
    }

    public EstrategiaMerma getEstrategiaMerma() {
        return estrategiaMerma;
    }

    public void setFechaCosecha(LocalDate fechaCosecha) {
        this.fechaCosecha = fechaCosecha;
    }

    public void setPrecioPorkg(double precioPorkg) {
        this.precioPorkg = precioPorkg;
    }

    public void setTemperaturaAlmacenamiento(double temperaturaAlmacenamiento) {
        this.temperaturaAlmacenamiento = temperaturaAlmacenamiento;
    }
    
    
    
    
    
    public void registrarEntrada(double kg){
        if(kg<=0){
      throw new IllegalArgumentException(
            "El peso debe ser mayor a 0, se recibio:"+ kg+"Kg");
        }
        pesoDisponible +=kg;
        }
        
    public void descontarMerma(double kg ){
        if(kg<=0){
            throw new IllegalArgumentException(
            "El peso no puede ser menor o igual a 0, se recibio:"+kg+"kg");
                    
        }
        pesoDisponible -=kg;
    }//fin metodo descontarMerma
    
    public long diasParaCaducar() {
    return ChronoUnit.DAYS.between(LocalDate.now(), fechaCaducidad);
    
}//fin metodo diasParaCaducar
    
   

public void setEstrategiaMerma(EstrategiaMerma estrategiaMerma) {
    if (estrategiaMerma == null) {
        throw new IllegalArgumentException("La estrategia de merma no puede estar en blanco");
    }
    this.estrategiaMerma = estrategiaMerma;
}

public double calcularMerma(int dias) {
    if (dias < 0) {
        System.out.println("Los días no pueden ser negativos");
    }
    if (estrategiaMerma == null) {
        System.out.println("No se ha asignado una estrategia de merma");
    }
    return estrategiaMerma.calcular(pesoDisponible, dias);
}//fin metodo calcularMerma

public abstract double aplicarDescuentoPorCercania();



    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    }
    

