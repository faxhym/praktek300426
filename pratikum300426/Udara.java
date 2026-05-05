/*
Nama : Aryaeko Fathan Maryel
Nim : 2501082016
 */
package pratikum300426;

/**
 *
 * @author LENOVO
 */
public class Udara extends Kendaraan {
    private boolean mesin;
    
    public Udara(){
        super();
    }
    
    public Udara(String nama,int thnProduksi, boolean mesin){
        super(nama,thnProduksi);
        this.mesin=mesin;
    }
    public boolean getMesin(){
    return mesin;
    } 
    public void  setMesin(boolean mesin){
        this.mesin=mesin;
    }
    
    
    @Override
    public void cetak(){
    super.cetak();
    System.out.println("Menggunakan Mesin: " + (mesin ? "Ya" : "Tidak"));
    }
            
   
}