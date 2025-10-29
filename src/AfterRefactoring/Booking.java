package AfterRefactoring;

/**
 * Kelas untuk data detail booking dan menyimpan informari pesanan
 */
public class Booking {
    private int id; //atribut untuk id
    private String NamaPemesan; //atribut namapemesan
    private String Telpon;
    private String Tanggal;
    private int JamMulai;
    private int JamSelesai;
    private int idLap;
    public double Total;

    /**
     * konstruktor untuk membuat objek Booking baru.
     * @param parameterExtract isinya untuk parameter bookingan
     */
    public Booking(ParameterExtract parameterExtract) {
        this.setId(parameterExtract.id());
        this.setNamaPemesan(parameterExtract.namaPemesan());
        this.setTelpon(parameterExtract.telpon());
        this.setTanggal(parameterExtract.tanggal());
        this.setJamMulai(parameterExtract.jamMulai());
        this.setJamSelesai(parameterExtract.jamSelesai());
        this.setIdLap(parameterExtract.idLap());
        this.Total = parameterExtract.total();
    }

    /**
     * get itu buat mendapatkan (id, namapemesan, dll)
     * set itu buat mengatur (ide, namapemesan dll)
     * @return
     */
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNamaPemesan() {
        return NamaPemesan;
    }
    public void setNamaPemesan(String namaPemesan) {
        NamaPemesan = namaPemesan;
    }

    public String getTelpon() {
        return Telpon;
    }
    public void setTelpon(String telpon) {
        Telpon = telpon;
    }

    public String getTanggal() {
        return Tanggal;
    }
    public void setTanggal(String tanggal) {
        Tanggal = tanggal;
    }

    public int getJamMulai() {
        return JamMulai;
    }
    public void setJamMulai(int jamMulai) {
        JamMulai = jamMulai;
    }

    public int getJamSelesai() {
        return JamSelesai;
    }
    public void setJamSelesai(int jamSelesai) {
        JamSelesai = jamSelesai;
    }

    public int getIdLap() {
        return idLap;
    }
    public void setIdLap(int idLap) {
        this.idLap = idLap;
    }
}