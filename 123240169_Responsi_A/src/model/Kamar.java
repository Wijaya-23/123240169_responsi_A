/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class Kamar extends ItemHotel implements Bookable{
    private String tipeKamar;
    private int kapasitasTamu;
    private boolean dibooking;
    
    public Kamar(){
        super();
        this.dibooking = false;
    }
    
    public Kamar(int id, String namaItem, int hargaPerMalam, String tipeKamar, int kapasitasTamu, boolean dibooking){
        super(id, namaItem,hargaPerMalam);
        this.tipeKamar = tipeKamar;
        this.kapasitasTamu = kapasitasTamu;
        this.dibooking = false;
    }
    
    public String getTipeKamar() {return tipeKamar;}
    public void setTipeKamar(String tipeKamar) {this.tipeKamar = tipeKamar;}
    
    public int getKapasitasTamu() {return kapasitasTamu;}
    public void setKapasitasTamu(int kapasitasTamu) {this.kapasitasTamu = kapasitasTamu;}
    
    public boolean isDibooking() {return dibooking;}
    public void setDibooking(boolean dibooking) {this.dibooking = dibooking;}
    
    @Override
    public String getTipe() {return "Kamar";}
    
    @Override
    public boolean booking(){
        if(!dibooking){
            dibooking = true;
            return true;
        }
        return false;
    }
    
    @Override
    public boolean batalBooking(){
        if(dibooking){
            dibooking = false;
            return true;
        }
        return false;
    }
    
    @Override 
    public String toString(){
        return super.toString()
                + " | tipe kamar : " + tipeKamar 
                + " | kapasitas tamu : " + kapasitasTamu;
    }
    
}
