class Car{
    private String model;
    private int year;
    public Car(String model, int year){
        this.model=model;
        this.year=year;
    }
    public void setModel(String model){
        this.model=model;
    }
    public void setYear(int year){
        this.year=year;
    }
    public String getModel(){
        return model;
    }
    public int getYear(){
        return year;
    }
}
class scratch{
    public static void main(String args[]){
        Car c=new Car("Civic", 2020);
        System.out.println(c.getModel()+" "+c.getYear());
        c.setModel("Accord");
        c.setYear(2024);
        System.out.println(c.getModel()+" "+c.getYear());
    }
}