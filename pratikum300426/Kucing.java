/*
 Nama : Aryaeko Fathan Maryel
 Nim : 2501082016
 */
package pratikum300426;

/**
 *
 * @author LENOVO
 */
class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + "berkata : Meong Meong");
    }
}
