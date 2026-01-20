package vending;

import javax.swing.ImageIcon;

public class Item {
    private final String code;
    private final String name;
    private final int priceCents;
    private final ImageIcon icon;

    public Item(String code, String name, int priceCents, ImageIcon icon) {
        this.code = code;
        this.name = name;
        this.priceCents = priceCents;
        this.icon = icon;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getPriceCents() {
        return priceCents;
    }

    public ImageIcon getIcon() {
        return icon;
    }

    public String getPriceString() {
        return String.format("$%.2f", priceCents / 100.0);
    }

    public String getDisplayText() {
        // Shown under the image in each cell
        return code + " - " + name + " (" + getPriceString() + ")";
    }
}
