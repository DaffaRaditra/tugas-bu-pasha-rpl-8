public class Tikar extends Furnitur{
    private double panjang, lebar;
    private String warna;

    public Tikar(){
        super();
        panjang = 120;
        lebar = 90;
        warna = "Merah";
    }
    public Tikar(String n, String b, String g, String k, double h,double p, double l, String w){
        super(n,b,g,k,h);
        this.panjang = p;
        this.lebar = l;
        this.warna = w;
    }
    public void dispT(){
        System.out.println("Warna: "+warna);
        System.out.println("Panjang&Lebar: "+panjang+"cm x "+lebar+"cm");
        System.out.println("Luas: "+(panjang*lebar)+"cm2");
        super.display();
    }
    public String luas(){
        return panjang*lebar+"cm2";
    }
}
