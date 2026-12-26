class Badge{
    private String name;
    private static int counter;
    public Badge(String name){
        this.name=name;
        counter++;
    }
    public static int getCount(){
        return counter;
    }
}
class scratch{
    public static void main(String args[]){
        Badge b1=new Badge("alpha");
        Badge b2=new Badge("beta");
        Badge b3=new Badge("gaama");
        System.out.println(Badge.getCount());
    }
}