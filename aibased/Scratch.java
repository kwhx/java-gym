class Scratch{
    public static void main(String args[]){
        int num= 42;
        Integer boxed=num;
        int unboxed=boxed;
        String text="125";
        System.out.println(boxed);
        System.out.println(unboxed);
        System.out.println(Integer.parseInt(text)+10);
    }
}