package tugas.tree;

import java.util.ArrayList;
import java.util.List;

public class Node {
    private final String value;
    private final boolean isDirectory;
    private final List<Node> children;
    
    // Constructor 1: untuk node biasa (default directory = true)
    public Node(String value) {
        this(value, true);
    }
    
    // Constructor 2: dengan指定 isDirectory
    public Node(String value, boolean isDirectory) {
        this.value = value;
        this.isDirectory = isDirectory;
        this.children = new ArrayList<>();
    }
    
    // Menambahkan anak
    public void addChild(Node child) {
        this.children.add(child);
    }
    
    // Getter
    public String getValue() {
        return value;
    }
    
    public List<Node> getChildren() {
        return children;
    }
    
    public boolean isDirectory() {
        return isDirectory;
    }
    
    public boolean isFile() {
        return !isDirectory;
    }
    
    // Cek apakah node adalah leaf (tidak punya anak)
    public boolean isLeaf() {
        return children.isEmpty();
    }
    
    @Override
    public String toString() {
        return value;
    }
}