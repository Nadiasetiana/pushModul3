package AfterRefactoring;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * kelas utama untuk mengelola sistem booking lapangan futsal
 * bisa melihat lapangan dan harga, booking, dan lihat daftar yang sudah dibooking
 * @author nadia
 */
public class SistemBookingFutsal {

    public static final int HARGA1 = 100000; //harga per jam untuk lapangan A
    public static final int HARGA2 = 150000; //harga per jam untuk lapangan B
    public static final int HARGA3 = 120000; //harga per jam untuk lapangan C
    public static final double Diskon = 0.1; //persentase diskon kalau lebih dari 3 jam
    static ArrayList<Lapangan> lapanganList = new ArrayList<>();
    static ArrayList<Booking> bookingList = new ArrayList<>();
    static int counterBookingId = 1;
    static Scanner sc = new Scanner(System.in);

    /**
     * data awal lapangan dengan tipe dan harga yang berbeda
     */
    static void initData() {
        lapanganList.add(new Lapangan("Lapangan A", HARGA1, "Vinyl"));
        lapanganList.add(new Lapangan("Lapangan B", HARGA2, "Rumput Sintetis"));
        lapanganList.add(new Lapangan("Lapangan C", HARGA3, "Vinyl"));
    }

    /**
     * menampilkan semua daftar lapangan yang ada
     */
    static void lihatLapangan() {
        System.out.println("\n--- DAFTAR LAPANGAN ---");
        for (int i = 0; i < lapanganList.size(); i++) {
            System.out.println("ID: " + (i + 1));
            lapanganList.get(i).tampilInfo();
        }
    }

    /**
     * Membuat booking
     * user diminta memilih lapangan, mengisi data pemesanan, tanggal, dan jam booking.
     * Menghitung total biaya dan dapat diskon kalau booking lebih dari 3 jam.
     */
    static void buatBooking() {
        System.out.println("\n---BOOKING LAPANGAN---");
        lihatLapangan();
        System.out.print("\nPilih ID Lapangan: ");
        int idLap = sc.nextInt();
        sc.nextLine();

        if (idLap < 1 || idLap > lapanganList.size()) {
            System.out.println("Lapangan tidak ada!");
            return;
        }

        System.out.print("Nama Pemesan: ");
        String nama = sc.nextLine();
        System.out.print("No Telp: ");
        String telp = sc.nextLine();
        System.out.print("Tanggal (DD-MM-YYYY): ");
        String tgl = sc.nextLine();
        System.out.print("Jam Mulai (08-22): ");
        int jamMulai = sc.nextInt();
        System.out.print("Jam Selesai (08-22): ");
        int jamSelesai = sc.nextInt();
        sc.nextLine();

        ExtractMethod ExtractMethod = getExtractMethod(jamMulai, jamSelesai, idLap);
        if (ExtractMethod == null) return;

        Booking b = new Booking(
                new ParameterExtract(counterBookingId, nama, telp, tgl, jamMulai, jamSelesai, idLap, ExtractMethod.harga()));
        bookingList.add(b);

        System.out.println("\n✓ Booking Berhasil!");
        System.out.println("ID Booking: " + counterBookingId);
        System.out.println("Lapangan: " + ExtractMethod.lap().getNama());
        System.out.println("Tanggal: " + tgl);
        System.out.println("Jam: " + jamMulai + ":00 - " + jamSelesai + ":00");
        System.out.println("Total Bayar: Rp " + ExtractMethod.harga());

        counterBookingId++;
    }

    /**
     * Menghitung total harga (jam dan tipe) dan memberikan diskon 10%
     * @param jamMulai
     * @param jamSelesai
     * @param idLap
     * @return
     */
    private static ExtractMethod getExtractMethod(int jamMulai, int jamSelesai, int idLap) {
        if (jamMulai < 8 || jamSelesai > 22 || jamMulai >= jamSelesai) {
            System.out.println("Jam tidak valid! Operasional: 08:00-22:00");
            return null;
        }

        Lapangan lap = lapanganList.get(idLap - 1);
        int durasi = jamSelesai - jamMulai;
        double harga = lap.getHarga() * durasi;

        if (durasi >= 3) {
            harga = harga - (harga * Diskon);
            System.out.println("Dapat diskon 10%!");
        }
        ExtractMethod ExtractMethod = new ExtractMethod(lap, harga);
        return ExtractMethod;
    }
    private record ExtractMethod(Lapangan lap, double harga) {
    }

    /**
     * menampilakn semua daftar bokingan yang sudah dibuat secara detail
     */
    static void lihatBooking() {
        System.out.println("\n--- DAFTAR BOOKING ---");
        if (bookingList.isEmpty()) {
            System.out.println("Belum ada booking");
            return;
        }

        for (Booking b : bookingList) {
            Lapangan lap = lapanganList.get(b.getIdLap() - 1);
            System.out.println("\nID Booking: " + b.getId());
            System.out.println("Pemesan: " + b.getNamaPemesan());
            System.out.println("Telp: " + b.getTelpon());
            System.out.println("Lapangan: " + lap.getNama());
            System.out.println("Tanggal: " + b.getTanggal());
            System.out.println("Jam: " + b.getJamMulai() + ":00 - " + b.getJamSelesai() + ":00");
            System.out.println("Total: Rp " + b.Total);
            System.out.println("------------------------");
        }
    }
}