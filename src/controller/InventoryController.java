package controller;

import model.InventoryItem;
import view.InventoryView;

import javax.swing.*;
import java.util.ArrayList;

public class InventoryController {

    private ArrayList<InventoryItem> inventoryList;
    private InventoryView view;

    public InventoryController(InventoryView view) {
        this.view = view;
        inventoryList = new ArrayList<>();

        // Listeners
        this.view.addButton.addActionListener(e -> addItem());
        this.view.updateButton.addActionListener(e -> updateItem());
        this.view.deleteButton.addActionListener(e -> deleteItem());
        this.view.clearButton.addActionListener(e -> clearFields());
        this.view.table.getSelectionModel().addListSelectionListener(e -> fillFieldsFromTable());
    }

    // ADD ITEM
    private void addItem() {
        try {
            String name = view.nameField.getText().trim();
            int qty = Integer.parseInt(view.quantityField.getText().trim());
            double price = Double.parseDouble(view.priceField.getText().trim());

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Item name cannot be empty!");
                return;
            }

            InventoryItem item = new InventoryItem(name, qty, price);
            inventoryList.add(item);

            view.tableModel.addRow(new Object[]{name, qty, price});
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Invalid input! Please enter numbers for quantity and price.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    // DELETE ITEM
    private void deleteItem() {
        int selectedRow = view.table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Please select a row to delete.");
            return;
        }

        inventoryList.remove(selectedRow);
        view.tableModel.removeRow(selectedRow);
        clearFields();
    }

    // UPDATE EXISTING ITEM
    private void updateItem() {
        int selectedRow = view.table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Please select a row to update.");
            return;
        }

        try {
            String name = view.nameField.getText().trim();
            int qty = Integer.parseInt(view.quantityField.getText().trim());
            double price = Double.parseDouble(view.priceField.getText().trim());

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Item name cannot be empty!");
                return;
            }

            InventoryItem item = inventoryList.get(selectedRow);
            item.setName(name);
            item.setQuantity(qty);
            item.setPrice(price);

            view.tableModel.setValueAt(name, selectedRow, 0);
            view.tableModel.setValueAt(qty, selectedRow, 1);
            view.tableModel.setValueAt(price, selectedRow, 2);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Invalid input! Enter valid numbers.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Error: " + ex.getMessage());
        }
    }

    // FILL FIELDS WHEN USER CLICKS A ROW
    private void fillFieldsFromTable() {
        int row = view.table.getSelectedRow();
        if (row != -1) {
            view.nameField.setText(view.tableModel.getValueAt(row, 0).toString());
            view.quantityField.setText(view.tableModel.getValueAt(row, 1).toString());
            view.priceField.setText(view.tableModel.getValueAt(row, 2).toString());
        }
    }

    // CLEAR FIELDS
    private void clearFields() {
        view.nameField.setText("");
        view.quantityField.setText("");
        view.priceField.setText("");
        view.table.clearSelection();
    }
}
