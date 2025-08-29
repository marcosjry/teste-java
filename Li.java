import java.util.Objects;

public class Li extends DOMElementImpl {
    private final String text;

    public Li(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "<li>" + this.text + "</li>";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Li li = (Li) o;
        return Objects.equals(text, li.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text);
    }
}
