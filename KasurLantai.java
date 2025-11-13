public class KasurLantai extends Furnitur{
    private int maksOrang;

    public KasurLantai(){
        super();
        maksOrang = 2;
    }
    public KasurLantai(String n, String b, String g, String k, double h,int maksOrang){
        super(n,b,g,k,h);
        this.maksOrang = maksOrang;
    }
    public void dispKL(){
        System.out.println("Kapasitas orang: "+maksOrang);
        super.display();
    }
}
