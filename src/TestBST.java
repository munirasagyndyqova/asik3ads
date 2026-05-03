public class TestBST {
    public static void main(String[] args) {

        BST<Integer, String> tree = new BST<>();

        tree.put(5, "A");
        tree.put(2, "B");
        tree.put(8, "C");
        tree.put(1, "D");

        for (var e : tree) {
            System.out.println("key is " + e.getKey() +
                    " and value is " + e.getValue());
        }

        System.out.println("Size: " + tree.size());
    }
}
