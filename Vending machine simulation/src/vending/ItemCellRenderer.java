package vending;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class ItemCellRenderer extends JPanel implements TableCellRenderer {
    private final JLabel iconLabel = new JLabel();
    private final JLabel textLabel = new JLabel("", SwingConstants.CENTER);

    public ItemCellRenderer() {
        setLayout(new BorderLayout(6, 6));
        setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));

        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        textLabel.setFont(textLabel.getFont().deriveFont(Font.PLAIN, 12f));

        add(iconLabel, BorderLayout.CENTER);
        add(textLabel, BorderLayout.SOUTH);

        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column
    ) {
        if (value instanceof Item item) {
            iconLabel.setIcon(item.getIcon());
            textLabel.setText("<html><div style='text-align:center;'>" + item.getDisplayText() + "</div></html>");
        } else {
            iconLabel.setIcon(null);
            textLabel.setText("");
        }

        if (isSelected) {
            setBackground(new Color(200, 225, 255));
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(50, 120, 220), 2),
                    BorderFactory.createEmptyBorder(4, 4, 4, 4)
            ));
        } else {
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)
            ));
        }

        return this;
    }
}
