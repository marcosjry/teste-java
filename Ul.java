public class Ul extends DOMElementImpl {
    public Ul(DOMElement... children) {
        super(children);
    }

    @Override
    public String toString() {
        return "<ul>" + childrenToString() + "</ul>";
    }
}
