import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Compartaor {

    public static void main(String[] args) {

        ArrayList l = new ArrayList();
        l.add(1);
        l.add(6);
        l.add(76);
        l.add(8);
        l.add(9);
      //  Collections.sort(l);
       l.sort(Comparator.reverseOrder());
        System.out.println(l);



    }
}
