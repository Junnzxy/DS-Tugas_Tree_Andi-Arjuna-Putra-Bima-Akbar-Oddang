package tugas.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// ==================== NODE CLASS ====================
class Node {
    private final String value;
    private final boolean isDirectory;
    private final List<Node> children;
    
    public Node(String value) {
        this(value, true);
    }
    
    public Node(String value, boolean isDirectory) {
        this.value = value;
        this.isDirectory = isDirectory;
        this.children = new ArrayList<>();
    }
    
    public void addChild(Node child) {
        this.children.add(child);
    }
    
    public String getValue() { return value; }
    public List<Node> getChildren() { return children; }
    public boolean isDirectory() { return isDirectory; }
    public boolean isFile() { return !isDirectory; }
    public boolean isLeaf() { return children.isEmpty(); }
    public String toString() { return value; }
}

// ==================== SIMPLETREE CLASS ====================
class SimpleTree {
    private Node root;
    
    public SimpleTree(Node root) {
        this.root = root;
    }
    
    // 4.3e - Print Leaf Nodes
    public List<String> printLeavesLeftToRight() {
        List<String> result = new ArrayList<>();
        printLeavesRecursive(root, result);
        return result;
    }
    
    private void printLeavesRecursive(Node node, List<String> result) {
        if (node == null) return;
        if (node.isLeaf()) {
            result.add(node.getValue());
        } else {
            for (Node child : node.getChildren()) {
                printLeavesRecursive(child, result);
            }
        }
    }
    
    // 4.3f - Print Nodes at Depth
    public List<String> printNodesAtDepth(int targetDepth) {
        List<String> result = new ArrayList<>();
        printNodesAtDepthRecursive(root, 0, targetDepth, result);
        return result;
    }
    
    private void printNodesAtDepthRecursive(Node node, int currentDepth, int targetDepth, List<String> result) {
        if (node == null) return;
        if (currentDepth == targetDepth) {
            result.add(node.getValue());
            return;
        }
        if (currentDepth < targetDepth) {
            for (Node child : node.getChildren()) {
                printNodesAtDepthRecursive(child, currentDepth + 1, targetDepth, result);
            }
        }
    }
    
    // 4.3h - Check if Pre-order == BFS
    public boolean isPreOrderEqualBFS() {
        return preOrder().equals(bfs());
    }
    
    // 4.3i - Print Directories
    public List<String> printOnlyDirectories() {
        List<String> result = new ArrayList<>();
        printOnlyDirectoriesRecursive(root, result);
        return result;
    }
    
    private void printOnlyDirectoriesRecursive(Node node, List<String> result) {
        if (node == null) return;
        if (node.isDirectory()) {
            result.add(node.getValue());
        }
        for (Node child : node.getChildren()) {
            printOnlyDirectoriesRecursive(child, result);
        }
    }
    
    // 4.3i - Print Files
    public List<String> printOnlyFiles() {
        List<String> result = new ArrayList<>();
        printOnlyFilesRecursive(root, result);
        return result;
    }
    
    private void printOnlyFilesRecursive(Node node, List<String> result) {
        if (node == null) return;
        if (node.isFile()) {
            result.add(node.getValue());
        }
        for (Node child : node.getChildren()) {
            printOnlyFilesRecursive(child, result);
        }
    }
    
    public String analyzeComplexity(int N, int n) {
        return "Traversal tetap O(N) karena harus mengunjungi semua node. N ≤ 2^n = " + (N <= Math.pow(2, n));
    }
    
    // Pre-order traversal
    public List<String> preOrder() {
        List<String> result = new ArrayList<>();
        preOrderRecursive(root, result);
        return result;
    }
    
    private void preOrderRecursive(Node node, List<String> result) {
        if (node == null) return;
        result.add(node.getValue());
        for (Node child : node.getChildren()) {
            preOrderRecursive(child, result);
        }
    }
    
    // Post-order traversal
    public List<String> postOrder() {
        List<String> result = new ArrayList<>();
        postOrderRecursive(root, result);
        return result;
    }
    
    private void postOrderRecursive(Node node, List<String> result) {
        if (node == null) return;
        for (Node child : node.getChildren()) {
            postOrderRecursive(child, result);
        }
        result.add(node.getValue());
    }
    
    // BFS traversal
    public List<String> bfs() {
        if (root == null) return new ArrayList<>();
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        List<String> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            result.add(current.getValue());
            queue.addAll(current.getChildren());
        }
        return result;
    }
    
    // BFS with Max Queue Size (4.3b)
    public BFSTraversalResult bfsWithMaxQueueSize() {
        if (root == null) return new BFSTraversalResult(new ArrayList<>(), 0);
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        int maxSize = 1;
        List<String> bfsOrder = new ArrayList<>();
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            bfsOrder.add(current.getValue());
            for (Node child : current.getChildren()) {
                queue.offer(child);
            }
            maxSize = Math.max(maxSize, queue.size());
        }
        return new BFSTraversalResult(bfsOrder, maxSize);
    }
    
    public static class BFSTraversalResult {
        public List<String> order;
        public int maxQueueSize;
        public BFSTraversalResult(List<String> order, int maxQueueSize) {
            this.order = order;
            this.maxQueueSize = maxQueueSize;
        }
    }
}

// ==================== MAIN APP ====================
public class App {
    
    public static SimpleTree buildFigure1Tree() {
        Node A = new Node("A", true);
        Node B = new Node("B", true);
        Node C = new Node("C", true);
        Node D = new Node("D", true);
        Node E = new Node("E", true);
        Node H = new Node("H", true);
        Node M = new Node("M", true);
        
        Node F = new Node("F", false);
        Node G = new Node("G", false);
        Node I = new Node("I", false);
        Node J = new Node("J", false);
        Node K = new Node("K", false);
        Node L = new Node("L", false);
        Node N = new Node("N", false);
        
        A.addChild(B);
        A.addChild(C);
        A.addChild(D);
        
        B.addChild(E);
        B.addChild(F);
        
        E.addChild(G);
        
        C.addChild(H);
        
        H.addChild(I);
        H.addChild(J);
        
        D.addChild(K);
        D.addChild(L);
        D.addChild(M);
        
        M.addChild(N);
        
        return new SimpleTree(A);
    }
    
    public static SimpleTree buildLinearChainTree() {
        Node A = new Node("A");
        Node B = new Node("B");
        Node C = new Node("C");
        Node D = new Node("D");
        Node E = new Node("E");
        
        A.addChild(B);
        B.addChild(C);
        C.addChild(D);
        D.addChild(E);
        
        return new SimpleTree(A);
    }
    
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("TUGAS E2C 316 - TRAVERSAL POHON");
        System.out.println("Fokus: 4.3e, 4.3f, 4.3h, 4.3i");
        System.out.println("=".repeat(70));
        
        SimpleTree tree = buildFigure1Tree();
        
        System.out.println("\n📌 4.3e - Print Leaf Nodes (kiri ke kanan)");
        System.out.println("   Hasil : " + tree.printLeavesLeftToRight());
        
        System.out.println("\n📌 4.3f - Print Node pada Depth Tertentu");
        for (int depth = 0; depth <= 4; depth++) {
            System.out.println("   Depth " + depth + ": " + tree.printNodesAtDepth(depth));
        }
        
        System.out.println("\n📌 4.3h - Kapan Pre-order == BFS?");
        SimpleTree linearTree = buildLinearChainTree();
        System.out.println("   Pohon Figure 1 : Pre-order == BFS? " + (tree.isPreOrderEqualBFS() ? "✅ YA" : "❌ TIDAK"));
        System.out.println("   Linear Chain   : Pre-order == BFS? " + (linearTree.isPreOrderEqualBFS() ? "✅ YA" : "❌ TIDAK"));
        System.out.println("\n   Kesimpulan: Pre-order sama dengan BFS hanya jika pohon berbentuk LINEAR CHAIN");
        
        System.out.println("\n📌 4.3i - Kompleksitas Traversal pada Struktur Directory");
        System.out.println("   Directory names : " + tree.printOnlyDirectories());
        System.out.println("   File names      : " + tree.printOnlyFiles());
        System.out.println("   Analisis        : " + tree.analyzeComplexity(13, 4));
        
        System.out.println("\n📌 Tambahan - Traversal Dasar (4.3a & 4.3b)");
        System.out.println("   Pre-order  : " + tree.preOrder());
        System.out.println("   Post-order : " + tree.postOrder());
        System.out.println("   BFS        : " + tree.bfs());
        
        SimpleTree.BFSTraversalResult bfsResult = tree.bfsWithMaxQueueSize();
        System.out.println("   Max Queue Size : " + bfsResult.maxQueueSize);
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SELESAI");
        System.out.println("=".repeat(70));
    }
}