public class Html extends DOMElementImpl {
    public Html(DOMElement... children) {
        super(children);
    }

    @Override
    public String toString() {
        return "<html>" + childrenToString() + "</html>";
    }
}
