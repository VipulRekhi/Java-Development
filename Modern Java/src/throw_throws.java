class TKTnotValid extends RuntimeException
{
    TKTnotValid(String msg)
    {
        super(msg);
    }
}
class entranceSecurity
{
    static void isValid(String Movie,String Screen,String Ticket) throws TKTnotValid
    {
        if(!Ticket.startsWith("tkt"))
        {
            throw new TKTnotValid("Ticket is not in standard Format");

        }
    }
}
public class throw_throws {
    static void main() {
        try {
            entranceSecurity.isValid("Dune", "3", "tt98E");
            System.out.println("welcome to Movie");
        }catch (TKTnotValid e)
        {
            System.out.println(e.getMessage());
        }

    }
}
