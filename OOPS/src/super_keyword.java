class bankaccount
{
    String name;
    double balance;
    bankaccount(String name,double balance)
    {
        this.balance=balance;
        this.name=name;
    }
    void showSummery()
    {
        System.out.println("customer name "+name);
        System.out.println("Available Balance "+balance);
    }
}

class savings extends bankaccount
{
    int interest;
    savings(String name,double balance,int interest)
    {
        super(name,balance);
        this.interest=interest;
    }

    void showSummery()
    {
        super.showSummery();
        System.out.println("Interest Rate "+interest );
    }

}
public class super_keyword
{
    static void main()
    {
        savings s1 = new savings("vipul",15000,7);
        s1.showSummery();
    }
}
