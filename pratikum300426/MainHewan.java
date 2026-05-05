/*
 Nama : Aryaeko Fathan Maryel
 Nim : 2501082016
 */
package pratikum300426;

/**
 *
 * @author LENOVO
 */
public class MainHewan {
    public static void main(String[] args) {
        Hewan hewanUmum = new Hewan("Makhluk");
        Kucing kucingku = new Kucing("Kuciang");
        Anjing anjingku = new Anjing("Guguk");
        
        hewanUmum.tampilkanNama();
        hewanUmum.bersuara();

        System.out.println();
        
        kucingku.tampilkanNama();
        kucingku.bersuara();
        
        anjingku.tampilkanNama();
        anjingku.bersuara();
    }
}
