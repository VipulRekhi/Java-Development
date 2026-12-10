class book
{
   String title;
   String Author;
   int Price;

   book()
   {
       System.out.println("this is the default constructor");
   }

   book(String title,String Author,int Price)
   {
        this.title=title;
        this.Author=Author;
        this.Price=Price;
   }
}
public class basics {
    static void main() {
        book b1=new book();
        book b2 = new book("girl in room 105","chetan bhagat",250);
        System.out.println(b2.Author);
    }
}
