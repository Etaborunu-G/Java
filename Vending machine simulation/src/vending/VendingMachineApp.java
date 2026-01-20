package vending;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class VendingMachineApp {

    private static final int ROWS = 5;
    private static final int COLS = 6;

    private JFrame frame;
    private JTable table;

    private JLabel selectedLabel;
    private JLabel priceLabel;

    private JTextField paymentField;
    private JButton payButton;
    private JButton clearButton;

    private Item selectedItem;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VendingMachineApp().start());
    }

    private void start() {
        frame = new JFrame("Vending Machine Simulator");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(12, 12));

        frame.add(buildHeader(), BorderLayout.NORTH);
        frame.add(buildCenterGrid(), BorderLayout.CENTER);
        frame.add(buildCheckoutPanel(), BorderLayout.SOUTH);

        frame.setMinimumSize(new Dimension(1050, 700));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        JOptionPane.showMessageDialog(
                frame,
                "Welcome! Select an item, enter your payment amount, then click Pay.",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private JComponent buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(12, 12, 0, 12));

        JLabel title = new JLabel("Welcome to the Vending Machine");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));

        JLabel subtitle = new JLabel("Select an item from the table below (5 × 6).");
        subtitle.setFont(subtitle.getFont().deriveFont(Font.PLAIN, 13f));

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setOpaque(false);
        text.add(title);
        text.add(Box.createVerticalStrut(4));
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);
        return header;
    }

    private JComponent buildCenterGrid() {
        Item[][] items = createItemsGrid();

        ItemTableModel model = new ItemTableModel(items);
        table = new JTable(model);

        table.setRowHeight(110);
        table.setCellSelectionEnabled(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setDefaultRenderer(Item.class, new ItemCellRenderer());
        table.setShowGrid(true);
        table.setGridColor(new Color(230, 230, 230));

        // Make columns a reasonable width
        for (int c = 0; c < COLS; c++) {
            table.getColumnModel().getColumn(c).setPreferredWidth(160);
        }

        table.getSelectionModel().addListSelectionListener(e -> updateSelectionFromTable());
        table.getColumnModel().getSelectionModel().addListSelectionListener(e -> updateSelectionFromTable());

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));

        return scrollPane;
    }

    private JComponent buildCheckoutPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        selectedLabel = new JLabel("Selected: (none)");
        priceLabel = new JLabel("Price: —");

        paymentField = new JTextField();
        paymentField.setToolTipText("Enter payment amount like 2.50");

        payButton = new JButton("Pay");
        clearButton = new JButton("Clear");

        payButton.addActionListener(e -> handlePay());
        clearButton.addActionListener(e -> clearSelectionAndPayment());

        // Row 0: Selected + Price
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 1;
        panel.add(selectedLabel, gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.4;
        panel.add(priceLabel, gbc);

        // Row 1: Payment field + buttons
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 1;
        panel.add(labeled("Payment ($):", paymentField), gbc);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.add(clearButton);
        buttons.add(payButton);

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.4;
        panel.add(buttons, gbc);

        return panel;
    }

    private JPanel labeled(String label, JComponent field) {
        JPanel p = new JPanel(new BorderLayout(8, 0));
        p.add(new JLabel(label), BorderLayout.WEST);
        p.add(field, BorderLayout.CENTER);
        return p;
    }

    private void updateSelectionFromTable() {
        int row = table.getSelectedRow();
        int col = table.getSelectedColumn();
        if (row < 0 || col < 0) return;

        Object v = table.getValueAt(row, col);
        if (v instanceof Item item) {
            selectedItem = item;
            selectedLabel.setText("Selected: " + item.getCode() + " - " + item.getName());
            priceLabel.setText("Price: " + item.getPriceString());
        }
    }

    private void handlePay() {
        if (selectedItem == null) {
            JOptionPane.showMessageDialog(frame, "Please select an item first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String text = paymentField.getText().trim();
        if (text.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please enter a payment amount.", "Missing Payment", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int paidCents;
        try {
            // Allow user to type dollars and cents like 2.50
            double paid = Double.parseDouble(text);
            if (paid < 0) throw new NumberFormatException();
            paidCents = (int) Math.round(paid * 100.0);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Enter a valid amount like 1.00 or 2.50", "Invalid Payment", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int price = selectedItem.getPriceCents();

        if (paidCents < price) {
            int shortCents = price - paidCents;
            JOptionPane.showMessageDialog(
                    frame,
                    "Insufficient funds.\nYou are short by: " + formatMoney(shortCents),
                    "Payment Failed",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int change = paidCents - price;

        JOptionPane.showMessageDialog(
                frame,
                "Dispensing: " + selectedItem.getCode() + " - " + selectedItem.getName() + "\n"
                        + "Paid: " + formatMoney(paidCents) + "\n"
                        + "Price: " + selectedItem.getPriceString() + "\n"
                        + "Change: " + formatMoney(change),
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

        // After success, clear payment but keep selection (nice UX)
        paymentField.setText("");
        paymentField.requestFocusInWindow();
    }

    private void clearSelectionAndPayment() {
        selectedItem = null;
        table.clearSelection();
        selectedLabel.setText("Selected: (none)");
        priceLabel.setText("Price: —");
        paymentField.setText("");
    }

    private Item[][] createItemsGrid() {
        ImageIcon baseIcon = loadAndScaleIcon("/item.png", 72, 72);

        Item[][] grid = new Item[ROWS][COLS];

        // Simple labels A1..E6 and some sample prices
        // You can replace names/prices later easily.
        String[] rowLetters = {"A", "B", "C", "D", "E"};

        int idx = 0;
        int[] samplePrices = {
                150, 200, 250, 175, 225, 300,
                125, 180, 260, 210, 240, 320,
                140, 190, 270, 220, 245, 330,
                160, 205, 255, 185, 235, 310,
                130, 170, 265, 215, 250, 340
        };

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                String code = rowLetters[r] + (c + 1);
                String name = "Item " + code;
                int priceCents = samplePrices[idx % samplePrices.length];
                idx++;

                // Use the same image for now (you said you'll change later)
                grid[r][c] = new Item(code, name, priceCents, baseIcon);
            }
        }

        return grid;
    }

    private ImageIcon loadAndScaleIcon(String resourcePath, int w, int h) {
        URL url = getClass().getResource(resourcePath);
        if (url == null) {
            // Fallback: blank placeholder if resource missing
            Image img = new BufferedImageSafe(w, h).getImage();
            return new ImageIcon(img);
        }

        ImageIcon raw = new ImageIcon(url);
        Image scaled = raw.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private String formatMoney(int cents) {
        return String.format("$%.2f", cents / 100.0);
    }

    /**
     * Tiny helper to avoid extra files: creates a safe blank image for missing icon resource.
     */
    private static class BufferedImageSafe {
        private final Image image;

        BufferedImageSafe(int w, int h) {
            java.awt.image.BufferedImage bi =
                    new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = bi.createGraphics();
            g.setColor(new Color(245, 245, 245));
            g.fillRect(0, 0, w, h);
            g.setColor(new Color(200, 200, 200));
            g.drawRect(0, 0, w - 1, h - 1);
            g.setColor(new Color(120, 120, 120));
            g.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g.drawString("No Image", 10, h / 2);
            g.dispose();
            this.image = bi;
        }

        public Image getImage() {
            return image;
        }
    }
}
