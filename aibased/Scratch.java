class Score{
    private String name;
    private int sub1;
    private int sub2;
    private int sub3;
    private int sub4;
    private double average;
    private char grade;
    public Score(String name, int sub1,int sub2,int sub3,int sub4){
        this.name=name;
        this.sub1=sub1;
        this.sub2=sub2;
        this.sub3=sub3;
        this.sub4=sub4;
        average=((double)sub1+(double)sub2+(double)sub3+(double)sub4)/4;
        if(average>=90.0){
            grade='A';
        }else if(average>=80.0){
            grade='B';
        }else if(average>=70.0){
            grade='C';
        }else{
            grade='D';
        }
    }
    public String getName(){
        return name;
    }
    public double getAverage(){
        return average;
    }
    public char getGrade(){
        return grade;
    }
}
class scratch{
    public static void main(String args[]){
        Score s1=new Score("nikhil", 78, 85, 90, 82);
        Score s2=new Score("priya", 92, 88, 95, 91);
        Score s3=new Score("sam", 64, 70, 58, 72);
        Score scores[]={s1,s2,s3};
        for(int i=0; i<scores.length;i++){
            System.out.println(scores[i].getName()+" | "+scores[i].getAverage()+" | "+scores[i].getGrade());
        }
        if((s1.getAverage()>s2.getAverage())&&(s1.getAverage()>s3.getAverage())){
            System.out.println("Top: "+s1.getName()+"("+s1.getAverage()+")");
        }else if((s2.getAverage()>s1.getAverage())&&(s2.getAverage()>s3.getAverage())){
            System.out.println("Top: "+s2.getName()+"("+s2.getAverage()+")");
        }else{
            System.out.println("Top: "+s3.getName()+"("+s3.getAverage()+")");
        }
    }
}