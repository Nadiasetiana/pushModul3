package AfterRefactoring;

/**
 * Kelas main buat menjalankan sistem programnnya
 * buat nerima inputan user dan menampilkan menu menunya
 */
public class Main {
    /**
     * method utama buat jalankan program
     * menampilkan ke output menu dan menerima inputan user
     * @param args
     */
    public static void main(String[] args) {
        SistemBookingFutsal.initData();

        while (true) {
            System.out.println("Perubahan");
            System.out.println("\n=== SISTEM BOOKING FUTSAL ===");
            System.out.println("1. Lihat Lapangan");
            System.out.println("2. Booking Lapangan");
            System.out.println("3. Lihat Booking");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            int pilih = SistemBookingFutsal.sc.nextInt();
            SistemBookingFutsal.sc.nextLine();

            if (pilih == 1) {
                SistemBookingFutsal.lihatLapangan();
            } else if (pilih == 2) {
                SistemBookingFutsal.buatBooking();
            } else if (pilih == 3) {
                SistemBookingFutsal.lihatBooking();
            } else if (pilih == 4) {
                System.out.println("Terima kasih!");
                break;
            }
        }
    }
}
