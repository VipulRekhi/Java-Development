class animal
{
    String name;
    animal(String name)
    {
        this.name=name;
    }
    void sound()
    {
        System.out.println("Animal makes the sound");
    }
}
class dog extends animal
{
    dog(String dog)
    {
        super(dog);
    }
    void sound()
    {
        System.out.println(super.name+" says Wooff!!");
    }
}

public class inheritance_and_overridding {
    static void main() {
        dog d = new dog("murphy");
        d.sound();

    }
}
