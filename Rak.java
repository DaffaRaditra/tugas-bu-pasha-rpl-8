public class Rak extends TempatPenyimpanan{
    private int baris;

    public Rak(){
        super();
        baris = 4;
    }
    public Rak(String n, String b, String g, String k, double h,int ka, int ba){
        super(n,b,g,k,h,ka);
        this.baris = ba;
    }
    public void dispR(){
        System.out.println("Jumlah baris: "+baris);
        super.dispTP();
    }
}
