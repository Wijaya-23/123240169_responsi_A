/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Lab Informatika
 */
public class RuangMeeting extends ItemHotel implements Bookable{
    private int kapasitasOrang;
    private String fasilitas;
    private boolean dibooking;
    
    public RuangMeeting(){
        super();
        this.dibooking = false;
    }
    
    public RuangMeeting(int id, String namaItem, int hargaPerMalam, int kapasitasOrang, String fasilitas){
        super(id, namaItem, hargaPerMalam);
        this.kapasitasOrang = kapasitasOrang;
        this.fasilitas = fasilitas;
        this.dibooking = false;
    }
    
    public int getKapasitasOrang() {return kapasitasOrang;}
    public void setKapasitasOrang(int kapasitasOrang) {this.kapasitasOrang = kapasitasOrang;}
    
    public String getFasilitas() {return fasilitas;}
    public void setFasilitas(String fasilitas) {this.fasilitas = fasilitas;}
    
    public boolean isDibooking() {return dibooking;}
    public void setDibooking(boolean dibooking) {this.dibooking = dibooking;}
    
    @Override
    public String getTipe() {return "Ruang Meeting";}
    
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
                +" | kapasitas orang : " + kapasitasOrang 
                +" | fasilitas : " + fasilitas;
    }
}
