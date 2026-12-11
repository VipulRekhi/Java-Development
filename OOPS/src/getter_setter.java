class shelf
{
    private int noOfBooks=15;
    private String librarian="vipul rekhi";

    public int getNoOfBooks() {
        return noOfBooks;
    }

    public String getLibrarian() {
        return librarian;
    }
}
public class getter_setter {
    static void main() {
    shelf s1 = new shelf();
    s1.getLibrarian();
    s1.getNoOfBooks();
}}
