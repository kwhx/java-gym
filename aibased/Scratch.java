class Account{
    private double balance;
    public void setBalance(double amount){
        balance=amount;
    }
    public double getBalance(){
        return balance;
    }
}
class scratch{
    public static void main(String args[]){
        Account acc=new Account();
        acc.setBalance(1250.50);
        System.out.println(acc.getBalance());
    }
}