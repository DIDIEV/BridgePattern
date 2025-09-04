package Books;

import Prices.*;
import Format.*;

public abstract class Book {
    String title;
    String author;
    IFormat format;
    IPrice price;

    public abstract void display();
    public abstract void discount(String text);
}
