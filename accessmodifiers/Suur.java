package accessmodifiers;

class access{
    private int x=3;
    public String y="Blacki";
    protected  float z=1.55f;

    // In same class sab kuch can be used!!!
    // public void okkk(){
    //     System.out.println(x);
    //     System.out.println(y);
    //     System.out.println(z);
    // }
}

class Suur{
    public static void main(String[] args) {
        access A1=new access();
    //    A1.okkk();

    // PRIVATE cannot be used in th same package else can
    // System.out.println(A1.x);

    System.out.println(A1.y);
    System.out.println(A1.z);
    }

    // In different package private cannot be accessed
    // else can (public,protected)
    

}