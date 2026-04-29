package tugas.tree;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

public class AppTest {
    
    @Test
    public void testAppExists() {
        // Test sederhana untuk memastikan App class bisa diinstansiasi
        assertNotNull(new App());
    }
    
    @Test
    public void testBuildFigure1Tree() {
        SimpleTree tree = App.buildFigure1Tree();
        assertNotNull(tree);
    }
    
    @Test
    public void testBuildLinearChainTree() {
        SimpleTree tree = App.buildLinearChainTree();
        assertNotNull(tree);
    }
}