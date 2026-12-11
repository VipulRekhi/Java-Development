import java.sql.SQLOutput;

class coffeeShop
{
    final String shopName="Cafe Estansia & Co.";
    private String Name;
    private static int orderCount;

    coffeeShop(String Name)
    {
        this.Name=Name;
        orderCount+=1;
    }

    void printBill()
    {
        System.out.println(Name+" ordered from "+shopName);
    }
    static void getOrderCount()
    {
        System.out.println(orderCount);
    }
}
public class Static_keyword {
    static void main() {
        coffeeShop mocha = new coffeeShop("mocha");
        coffeeShop latte = new coffeeShop("latte");
        latte.printBill();
        mocha.printBill();
        coffeeShop.getOrderCount();
    }

}
