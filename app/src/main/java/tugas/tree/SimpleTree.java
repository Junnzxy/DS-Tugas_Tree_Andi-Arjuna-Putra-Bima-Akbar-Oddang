package tugas.tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class SimpleTree {
    private Node root;
    
    public SimpleTree(Node root) {
        this.root = root;
    }
    
    public Node getRoot() {
        return root;
    }
    
    // ==================== 4.3e ====================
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
    
    // ==================== 4.3f ====================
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
    
    // ==================== 4.3h ====================
    public boolean isPreOrderEqualBFS() {
        return preOrder().equals(bfs());
    }
    
    public boolean isLinearChain() {
        return isLinearChainRecursive(root);
    }
    
    private boolean isLinearChainRecursive(Node node) {
        if (node == null) return true;
        
        if (node.getChildren().size() > 1) {
            return false;
        }
        
        if (node.getChildren().size() == 1) {
            return isLinearChainRecursive(node.getChildren().get(0));
        }
        
        return true;
    }
    
    // ==================== 4.3i ====================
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
    
    // ==================== TRAVERSAL DASAR ====================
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
    
    public BFSTraversalResult bfsWithMaxQueueSize() {
        if (root == null) {
            return new BFSTraversalResult(new ArrayList<>(), 0);
        }
        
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