public class Body extends DOMElementImpl {
    public Body(DOMElement... children) {
        super(children);
    }

    @Override
    public String toString() {
        return "<body>" + childrenToString() + "</body>";
    }
}
