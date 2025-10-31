import javax.swing.*;

public class BinarySearchTree {
    Node root;

    public void insert(String kata, String arti) {
        root = insertRec(root, kata, arti);
    }

    private Node insertRec(Node root, String kata, String arti) {
        if (root == null) {
            return new Node(kata, arti);
        }

        if (kata.compareTo(root.kata) < 0)
            root.left = insertRec(root.left, kata, arti);
        else if (kata.compareTo(root.kata) > 0)
            root.right = insertRec(root.right, kata, arti);
        else
            JOptionPane.showMessageDialog(null, "Kata \"" + kata + "\" sudah ada dalam kamus.");

        return root;
    }

    public Node cari(String kata) {
        return cariRec(root, kata.toLowerCase());
    }

    private Node cariRec(Node root, String kata) {
        if (root == null || root.kata.equals(kata))
            return root;
        if (kata.compareTo(root.kata) < 0)
            return cariRec(root.left, kata);
        else
            return cariRec(root.right, kata);
    }

    public String tampilkanKamus() {
        StringBuilder sb = new StringBuilder();
        inorderRec(root, sb);
        return sb.toString();
    }

    private void inorderRec(Node root, StringBuilder sb) {
        if (root != null) {
            inorderRec(root.left, sb);
            sb.append(root.kata).append(" = ").append(root.arti).append("\n");
            inorderRec(root.right, sb);
        }
    }

    public String cariAwalan(String prefix) {
        StringBuilder sb = new StringBuilder();
        prefix = prefix.toLowerCase();
        cariAwalanRec(root, prefix, sb);
        if (sb.length() == 0)
            sb.append("Tidak ada kata dengan awalan \"" + prefix + "\".");
        return sb.toString();
    }

    private void cariAwalanRec(Node root, String prefix, StringBuilder sb) {
        if (root != null) {
            cariAwalanRec(root.left, prefix, sb);
            if (root.kata.startsWith(prefix))
                sb.append(root.kata).append(" = ").append(root.arti).append("\n");
            cariAwalanRec(root.right, prefix, sb);
        }
    }
}
