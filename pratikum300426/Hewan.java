/*
Nama : Aryaeko Fathan Maryel
Nim : 2501082016
 */
package pratikum300426;

/**
 *
 * @author LENOVO
 */
// Superclass
class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void bersuara() {
        System.out.println("Hewan bersuara...");
    }

    public void tampilkanNama() {
        System.out.println("Nama Hewan : " + nama);
    }
}
