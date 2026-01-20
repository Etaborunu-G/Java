package vending;

import javax.swing.table.AbstractTableModel;

public class ItemTableModel extends AbstractTableModel {
    private final Item[][] grid; // [rows][cols]

    public ItemTableModel(Item[][] grid) {
        this.grid = grid;
    }

    @Override
    public int getRowCount() {
        return grid.length;
    }

    @Override
    public int getColumnCount() {
        return grid[0].length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        return grid[rowIndex][columnIndex];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return Item.class;
    }

    @Override
    public String getColumnName(int column) {
        // Optional: show column headers like 1..6
        return String.valueOf(column + 1);
    }
}
