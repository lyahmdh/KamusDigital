public class Node {
    String kata;
    String arti;
    Node left, right;

    public Node(String kata, String arti) {
        this.kata = kata.toLowerCase();
        this.arti = arti;
        this.left = null;
        this.right = null;
    }
}
