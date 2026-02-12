public class MainApp {
    public static void main(String[] args) {

        // Membuat object
        Admin admin1 = new Admin();

        // Mengisi data
        admin1.idAdmin = "A001";
        admin1.nama = "Aisyah";
        admin1.username = "aisyah_admin";
        admin1.password = "12345";
        admin1.statusAkun = "Aktif";

        // Menampilkan data
        admin1.tampilkanData();
    }
}
