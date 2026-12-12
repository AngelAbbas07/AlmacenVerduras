/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author drmen
 */
public class Zona {
    
    //Atributos 
    private String nombre;
    private double  capacidadKg;
    private double  ocupacionKg;
    private double temperaturaActual;
    private double tempIdealMin;
    private double tempIdealMax;
    private double tempAlertaMin;
    private double tempAlertaMax;

    public Zona(String nombre, double capacidadKg, double ocupacionKg, double temperaturaActual, double tempIdealMin, double tempIdealMax, 
            double tempAlertaMin, double tempAlertaMax) {
        this.nombre = nombre;
        this.capacidadKg = capacidadKg;
        this.ocupacionKg = ocupacionKg;
        this.temperaturaActual = temperaturaActual;
        this.tempIdealMin = tempIdealMin;
        this.tempIdealMax = tempIdealMax;
        this.tempAlertaMin = tempAlertaMin;
        this.tempAlertaMax = tempAlertaMax;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCapacidadKg() {
        return capacidadKg;
    }

    public void setCapacidadKg(double capacidadKg) {
        this.capacidadKg = capacidadKg;
    }

    public double getOcupacionKg() {
        return ocupacionKg;
    }

    public void setOcupacionKg(double ocupacionKg) {
        this.ocupacionKg = ocupacionKg;
    }

    public double getTemperaturaActual() {
        return temperaturaActual;
    }

    public void setTemperaturaActual(double temperaturaActual) {
        this.temperaturaActual = temperaturaActual;
    }

    public double getTempIdealMin() {
        return tempIdealMin;
    }

    public void setTempIdealMin(double tempIdealMin) {
        this.tempIdealMin = tempIdealMin;
    }

    public double getTempIdealMax() {
        return tempIdealMax;
    }

    public void setTempIdealMax(double tempIdealMax) {
        this.tempIdealMax = tempIdealMax;
    }

    public double getTempAlertaMin() {
        return tempAlertaMin;
    }

    public void setTempAlertaMin(double tempAlertaMin) {
        this.tempAlertaMin = tempAlertaMin;
    }

    public double getTempAlertaMax() {
        return tempAlertaMax;
    }

    public void setTempAlertaMax(double tempAlertaMax) {
        this.tempAlertaMax = tempAlertaMax;
    }
    
    public boolean agregarLote(Lote lote){
           if (ocupacionKg + lote.getPesoInicial() > capacidadKg) {
        return false; 
    }
    ocupacionKg += lote.getPesoInicial();
    return true;
    }

    public void liberarPeso(double kg) {
    if (kg <= 0) return;
      ocupacionKg = Math.max(0, ocupacionKg - kg);
    }//fin metodo liberar peso 

    public double porcentajeOcupacion() {
       return (ocupacionKg / capacidadKg) * 100;
     }//fin metodo del porcentake de ocupacion 

    public boolean estaFueraDeRango() {
        return temperaturaActual < tempAlertaMin || temperaturaActual > tempAlertaMax;
    }//fin del metodo  si esta fuera del tango 

   @Override
     public String toString() {
    return nombre;
   }
    
    
    
    
}//fin Class zona 
