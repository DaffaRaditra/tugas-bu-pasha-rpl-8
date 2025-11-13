public class FurniturTest {
    public static void main(String[] args) {
        Furnitur f1 = new Furnitur();
        f1.display();
        TempatPenyimpanan tp1 = new TempatPenyimpanan("Lemari GG", "Baja", "Futuristik", "Tempat Penyimpanan", 9000000, 6);
        tp1.dispTP();
        Rak r1 = new Rak();
        r1.dispR();
        KasurLantai kl1 = new KasurLantai("Kasur 777", "Kapas", "Primitif", "Tempat tidur", 100000, 3);
        kl1.dispKL();
        LemariPakaian lp1 = new LemariPakaian("Lemari Pakaian SUPER", "Kayu berkualitas tinggi", "Scandinivian", "Tempat Penyimpanan", 855000, 4, 2, true);
        lp1.dispLP();
        Tikar t1 = new Tikar("RakittikaR", "Daun pandan", "Tropis", "Tempat duduk, tempat tidur", 100000, 120, 100, "Biru");
        t1.dispT();
        System.out.println("Luas tikar RakittikaR: "+t1.luas());
    }
}