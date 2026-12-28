public class R1_Flatten_IntoLL {

    static class Node {
        int val;
        Node left;
        Node right;

        Node(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }


    }


    public static void main(String[] args) {

        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);

        a.left = b;
        a.right = c;


        b.left = d;
        b.right = e;

        c.left = f;
        c.right = g;
        // Flatten the tree
        flatten(a);

        // Print flattened tree
        Node temp = a;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.right;
        }

        System.out.println("null");
    }

    public static void flatten(Node root) {

        if (root == null) return;

        Node leftTree = root.left;
        Node rightTree = root.right;

        root.left = null;
        root.right = null;


        /// flaten krke laao magic se recusion ke


        flatten(leftTree);
        flatten(rightTree);


        /// now 3in part hain abb

        ///root  ->  connect to the left treee ->  right tree se

        root.right = leftTree;
        //left k last node ko connect kareneg right wale se
        Node last = root; /// use karenge left trree ka last tak traverse krr reh hain

        while (last.right != null) last = last.right;

        last.right = rightTree;


    }


    static Node prev = null;

    /// / to ye change nahi hoga

    public static void flatten_(Node root) {

        if (root == null) {
            return;
        }

        // Step 1: Right subtree first
        flatten_(root.right);

        // Step 2: Left subtree
        flatten_(root.left);

        // Step 3: Connect current node
        root.right = prev;
        root.left = null;

        // Step 4: Update prev
        prev = root;
    }
}








