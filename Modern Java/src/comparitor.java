import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Movies(String Name, double Rating, int Year){}

public class comparitor {
    static void main() {
        List<Movies> titles=new ArrayList<>();
        titles.add(new Movies("Bajrangi Bhaijaan",4.9,2015));
        titles.add(new Movies("Bajrangi Bhaijaan",3.2,2011));
        titles.add(new Movies("Bajrangi Bhaijaan",4.1,2026));

        //
        titles.sort(Comparator.comparingDouble(Movies::Rating).reversed());
        System.out.println(titles);
        titles.sort(Comparator.comparingDouble(Movies::Year).reversed());
        System.out.println(titles);
    }
}
