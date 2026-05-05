/*
 Nama : Aryaeko Fathan Maryel
 Nim : 2501082016
 */
package pratikum300426;

/**
 *
 * @author LENOVO
 */
class Anjing extends Hewan {

    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + "berkata : Guk Guk");
    }
    
}
