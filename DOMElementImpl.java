import java.util.*;
import java.util.stream.Collectors;

public class DOMElementImpl implements DOMElement{

    protected DOMElement parent;
    protected Set<DOMElement> children = new LinkedHashSet<>();

    public DOMElementImpl(DOMElement... children) {
        Arrays.stream(children).forEach(child -> {
            child.setParent(this);
            this.children.add(child);
        });
    }

    @Override
    public void setParent(DOMElement parent) {
        this.parent = parent;
    }

    @Override
    public DOMElement getParent() {
        return this.parent;
    }

    protected String childrenToString() {
        return children.stream()
                .map(Object::toString)
                .collect(Collectors.joining(""));
    }
}
