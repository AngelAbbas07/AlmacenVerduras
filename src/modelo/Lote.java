/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author drmen
 */
public class Lote {
    
    //Atributos
  
     private int codigo;
     private String producto;
     private Proveedor proveedor;
     private Zona zona;
     private LocalDate fechaIngreso;
     private int pesoInicial;
     private List<Merma> historialMermas;

    public Lote( int codigo, String producto, Proveedor proveedor, Zona zona, LocalDate fechaIngreso, 
            int pesoInicial, String historialMermas) {
        this.codigo = codigo;
        this.producto = producto;
        this.proveedor = proveedor;
        this.zona = zona;
        this.fechaIngreso = fechaIngreso;
        this.pesoInicial = pesoInicial;
        this.historialMermas = new ArrayList<>();
    }
     
       public void registrarMerma(double kg, LocalDate fecha) {
        if (kg <= 0) {
            throw new IllegalArgumentException("La merma debe ser mayor a 0");
        }
        if (getMermaTotal() + kg > pesoInicial) {
            throw new IllegalArgumentException("La merma excede el peso del lote");
        }
        historialMermas.add(new Merma(kg, fecha));
    }//fin  de metodo registrar Mermas

    

    public double porcentajeMerma() {
        return (getMermaTotal() / pesoInicial) * 100;
    }//fin  del  metodo porcentaje de la merma 

    public boolean esDefectuoso() {
        return porcentajeMerma() > 20;
    }//fin del metodo es defectuoso

    
   
    //Getters  y Setters
    
    
    public double getMermaTotal() {
        double total = 0;
        for (Merma m : historialMermas) {
            total += m.getKg();
        }//fin  del for 
        return total;
    }//fin del get merma

   

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Zona getZona() {
        return zona;
    }

    public void setZona(Zona zona) {
        this.zona = zona;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public int getPesoInicial() {
        return pesoInicial;
    }

    public void setPesoInicial(int pesoInicial) {
        this.pesoInicial = pesoInicial;
    }

   public List<Merma> getHistorial() {
        return new ArrayList<>(historialMermas); 
    }// fin del metodo del array  list

  
    
    
    
}
