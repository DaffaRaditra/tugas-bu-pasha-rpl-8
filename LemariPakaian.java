public class LemariPakaian extends TempatPenyimpanan{
    private int pintu;
    private boolean bercermin;

    public LemariPakaian(){
        super();
        bercermin = true;
        pintu = 2;
    }
    public LemariPakaian(String n, String b, String g, String k, double h,int ka, int ba, boolean bc){
        super(n,b,g,k,h,ka);
        this.pintu = ba;
        this.bercermin = bc;
    }
    public void dispLP(){
        System.out.println("Jumlah pintu: "+pintu);
        System.out.println("Bercermin? "+bercermin);
        super.dispTP();
    }
}
