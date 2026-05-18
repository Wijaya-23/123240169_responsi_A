/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public abstract class ItemHotel {
    private int id;
    private String namaItem;
    private int hargaPerMalam;
    
    public ItemHotel(){}
    
    public ItemHotel(int id, String namaItem, int hargaPerMalam){
        this.id = id;
        this.namaItem = namaItem;
        this.hargaPerMalam = hargaPerMalam;
    }
    
    public int getID() {return id;}
    public void setID(int id) {this.id = id;}
    
    public String getNamaItem() {return namaItem;}
    public void setNamaItem(String namaItem) {this.namaItem = namaItem;}
    
    public int getHargaPerMalam() {return hargaPerMalam;}
    public void setHargaPerMalam(int hargaPerMalam) {this.hargaPerMalam = hargaPerMalam;}
    
    public abstract String getTipe();
    
    @Override
    public String toString(){
        return "[" + getTipe() + "] " + namaItem + " (" + hargaPerMalam + ")";
    }
    
}
