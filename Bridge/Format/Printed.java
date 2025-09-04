package Format;

public class Printed  implements IFormat {
    private String text;

    @Override
    public void setFormat(String text) {
        this.text = text;
    }

    public String getFormat() {
        return text;
    }
    
}
