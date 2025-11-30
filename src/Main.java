import view.InventoryView;
import controller.InventoryController;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            InventoryView view = new InventoryView();
            new InventoryController(view);
        });
    }
}
