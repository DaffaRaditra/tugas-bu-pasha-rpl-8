public class TempatPenyimpanan extends Furnitur{
    private int kaki;

    public TempatPenyimpanan(){
        super();
        kaki = 4;
    }
    public TempatPenyimpanan(String n, String b, String g, String k, double h,int kaki){
        super(n,b,g,k,h);
        this.kaki = kaki;
    }
    public void dispTP(){
        System.out.println("Jumlah kaki: "+kaki);
        super.display();
    }
}
