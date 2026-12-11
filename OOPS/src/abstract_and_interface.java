interface watching
{
    void watch();
}

abstract class movie implements watching
{
    String name;
    movie(String name)
    {
        this.name=name;
    }
}

class actionMovie extends movie
{
    actionMovie(String name)
    {
        super(name); // getting transfered to super in which the name is getting its value
    }

    public void watch()
    {
        System.out.println("currently watching "+name);
    }
}

public class abstract_and_interface {
    static void main() {
        movie m1 = new actionMovie("Dune");
        m1.watch();

    }
}
