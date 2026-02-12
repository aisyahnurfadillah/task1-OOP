public class Admin1 {
    
   // Attributes
    public String idAdmin;
    public String nama;
    public String username;
    public String password;
    public String statusAkun;

    public static void main(String[] args) {

        // Membuat object
        Admin1 admin1 = new Admin1();

        // Mengisi data
        admin1.idAdmin = "A001";
        admin1.nama = "Aisyah";
        admin1.username = "aisyah_admin";
        admin1.password = "12345";
        admin1.statusAkun = "Aktif";

        System.out.println("ID Admin   : " + admin1.idAdmin);
        System.out.println("Nama       : " + admin1.nama);
        System.out.println("Username   : " + admin1.username);
        System.out.println("Password   : " + admin1.password);
        System.out.println("Status     : " + admin1.statusAkun);
}


}
