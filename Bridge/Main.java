import Format.*;
import Books.*;

public class Main {

    public static void main(String[] args) {
        HarryPotter hpPrinted = new HarryPotter(new Printed()); 
        hpPrinted.display();
    }
}
