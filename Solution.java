/**
 * DO NOT CHANGE THIS CLASS
 */
public class Solution {

    public static void main(String[] args) {

        Li lastLi = new Li("Option 4");

        assertEquals(
                "<html><body><h1>Hello world!</h1><ul><li>Option 1</li><li>Option 2</li><li>Option 3</li><li>Option 4</li></ul></body></html>",
                new Html(
                        new Body(
                                new H1("Hello world!"),
                                new Ul(
                                        new Li("Option 1"),
                                        new Li("Option 2"),
                                        new Li("Option 2"), // this is intentionally duplicated
                                        new Li("Option 3"),
                                        lastLi))).toString());

        assertEquals("Ul", lastLi.getParent().getClass().getSimpleName());
        assertEquals("Body", lastLi.getParent().getParent().getClass().getSimpleName());
        assertEquals("Html", lastLi.getParent().getParent().getParent().getClass().getSimpleName());

        System.out.println("Success");

    }

    static void assertEquals(String expected, String actual) {
        if (!expected.equals(actual)) {
            throw new RuntimeException("Expected: " + expected + " but was: " + actual);
        }
    }
}