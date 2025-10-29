package AfterRefactoring;

/**
 * kelas yang merepresentasikan lapangan futsal.
 * atribut nama, harga, dan tipe lapangan untuk menyimpan informasinnya.
 */

public class Lapangan {

    /**
     * atribut dengan pembungkus Private
     */
    private String Nama;
    private int Harga;
    private String Tipe;

    /**
     * konstruktor buat objek lapangan
     * @param Nama lapangan
     * @param Harga perjam
     * @param Tipe
     */
    public Lapangan(String Nama, int Harga, String Tipe) {
        this.setNama(Nama);
        this.setHarga(Harga);
        this.setTipe(Tipe);
    }

    /**
     * informasi lengkap lapangan nama, tipe, dan harga per jam
     */
    public void tampilInfo() {
        System.out.println("Nama: " + getNama());
        System.out.println("Tipe: " + getTipe());
        System.out.println("Harga: Rp " + getHarga() + "/jam");
    }

    public String getNama() {
        return Nama;
    }

    public void setNama(String nama) {
        Nama = nama;
    }

    public int getHarga() {
        return Harga;
    }

    public void setHarga(int harga) {
        Harga = harga;
    }

    public String getTipe() {
        return Tipe;
    }

    public void setTipe(String tipe) {
        Tipe = tipe;
    }
}