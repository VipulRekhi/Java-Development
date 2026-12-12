@FunctionalInterface
interface shareAction
{
    void share(Sharefile file);
}

class Sharefile
{
    String name;
    Sharefile(String name)
    {
        this.name=name;
    }

    String getName()
    {
        return name;
    }
}

public class func_interfaceand_lambda_func {

    static void shareOption(Sharefile file,shareAction platform)
    {
        System.out.println("share button clicked");
        platform.share(file);
    }

    static void main() {
        Sharefile photo = new Sharefile("vipul.png");

        shareAction instagram = (file) ->{
            System.out.println("uploading "+ file.getName()+" via instagram");
        };
        shareAction whatsapp = (file) ->{
            System.out.println("uploading "+ file.getName()+" via whatsapp");
        };
        shareAction email = (file) ->{
            System.out.println("uploading "+ file.getName()+" via email");
        };

        shareOption(photo,instagram);
        shareOption(photo,whatsapp);
        shareOption(photo,whatsapp);

    }

}
