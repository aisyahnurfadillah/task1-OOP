public class Admin {

    // Attributes
    public String idAdmin;
    public String nama;
    public String username;
    public String password;
    public String statusAkun;

    // Method untuk menampilkan data admin
    public void tampilkanData() {
        System.out.println("ID Admin   : " + idAdmin);
        System.out.println("Nama       : " + nama);
        System.out.println("Username   : " + username);
        System.out.println("Password   : " + password);
        System.out.println("Status     : " + statusAkun);
    }
}
