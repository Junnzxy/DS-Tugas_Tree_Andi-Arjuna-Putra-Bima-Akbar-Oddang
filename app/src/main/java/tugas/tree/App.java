package tugas.tree;

public class App {
    
    public static SimpleTree buildFigure1Tree() {
        // Directory nodes
        Node A = new Node("A", true);
        Node B = new Node("B", true);
        Node C = new Node("C", true);
        Node D = new Node("D", true);
        Node E = new Node("E", true);
        Node H = new Node("H", true);
        Node M = new Node("M", true);
        
        // File nodes
        Node F = new Node("F", false);
        Node G = new Node("G", false);
        Node I = new Node("I", false);
        Node J = new Node("J", false);
        Node K = new Node("K", false);
        Node L = new Node("L", false);
        Node N = new Node("N", false);
        
        // Struktur pohon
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
        
        // 4.3e
        System.out.println("\n📌 4.3e - Print Leaf Nodes");
        System.out.println("   Hasil : " + tree.printLeavesLeftToRight());
        
        // 4.3f
        System.out.println("\n📌 4.3f - Print Node pada Depth Tertentu");
        for (int depth = 0; depth <= 4; depth++) {
            System.out.println("   Depth " + depth + ": " + tree.printNodesAtDepth(depth));
        }
        
        // 4.3h
        System.out.println("\n📌 4.3h - Kapan Pre-order == BFS?");
        SimpleTree linearTree = buildLinearChainTree();
        System.out.println("   Pohon Figure 1: Pre-order == BFS? " + tree.isPreOrderEqualBFS());
        System.out.println("   Linear Chain  : Pre-order == BFS? " + linearTree.isPreOrderEqualBFS());
        
        // 4.3i
        System.out.println("\n📌 4.3i - Kompleksitas Traversal");
        System.out.println("   Directory names: " + tree.printOnlyDirectories());
        System.out.println("   File names     : " + tree.printOnlyFiles());
        System.out.println("   " + tree.analyzeComplexity(13, 4));
        
        // Tambahan
        System.out.println("\n📌 Tambahan - Traversal Dasar");
        System.out.println("   Pre-order : " + tree.preOrder());
        System.out.println("   Post-order: " + tree.postOrder());
        System.out.println("   BFS       : " + tree.bfs());
        
        SimpleTree.BFSTraversalResult bfsResult = tree.bfsWithMaxQueueSize();
        System.out.println("   Max Queue Size: " + bfsResult.maxQueueSize);
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SELESAI");
    }
}