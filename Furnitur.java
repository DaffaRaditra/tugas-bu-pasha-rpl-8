public class Furnitur {
    private String kategori,gaya, bahan, nama;
    private double harga;

    public Furnitur(){
        nama = "Lemari OP";
        bahan = "Kayu";
        gaya = "Minimalis";
        kategori = "Tempat penyimpanan";
        harga = 700000;
    }
    public Furnitur(String nama,String bahan, String gaya,String kategori,   double harga) {
        this.nama = nama;
        this.bahan = bahan;
        this.gaya = gaya;
        this.kategori = kategori;
        this.harga = harga;
    }

    public void display(){
        System.out.println("Kategori: "+kategori);
        System.out.println("Gaya: "+gaya);
        System.out.println("Bahan: "+bahan);
        System.out.println("Nama: "+nama);
        System.out.println("Harga: "+harga);
        System.out.println();
    }
}