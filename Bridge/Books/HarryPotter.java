package Books;
import Prices.*;
import Format.*;

public class HarryPotter extends Book {


    public HarryPotter(IFormat format) {
        this.title = "Harry Potter and the Philosopher's Stone";
        this.author = "J.K. Rowling";
        this.format = format;
        this.price = new Expensive();
    }

    @Override
    public void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("format: " + format.getClass().getSimpleName());
        System.out.println("Price: " + price.getClass().getSimpleName());
        
    }
    @Override
    public void discount(String text) {

        if (this.format.equals(Digital.class)){
            this.price.discountPrice();
        }

    }
    
}
