# 🧃 Java Vending Machine Simulator (GUI)

A **desktop-based Java application** that simulates a real-world vending machine using a **graphical user interface (GUI)** built with **Java Swing**.  
Users can browse items displayed in a **5 × 6 grid**, select a product, insert payment, and receive change — all without using the command line.

---

## 📌 Features

- ✅ Modern **Java Swing GUI** (no CLI)
- ✅ **5 rows × 6 columns** vending grid (30 items)
- ✅ Image-based item display (single placeholder image for now)
- ✅ Item labels and prices per slot
- ✅ Interactive item selection
- ✅ User payment input
- ✅ Automatic change calculation
- ✅ Validation for insufficient funds and invalid input
- ✅ Clean, modular, and extensible architecture

---

## 🖥️ Application Workflow

1. Application launches with a **welcome dialog**
2. Items are displayed in a vending-machine-style grid
3. User selects an item
4. User enters a payment amount
5. System:
   - Dispenses item if payment is sufficient
   - Returns change if overpaid
   - Displays error messages if input is invalid

---

## 🗂️ Project Structure

```
VendingMachineApp/
│
├── src/
│   └── vending/
│       ├── VendingMachineApp.java     # Main GUI application
│       ├── Item.java                  # Item data model
│       ├── ItemTableModel.java         # JTable data model
│       └── ItemCellRenderer.java       # Custom renderer (image + label)
│
└── resources/
    └── item.png                       # Placeholder image for all items
```

---

## 🧱 Technologies Used

- Java SE
- Java Swing (JFrame, JTable, JPanel)
- MVC-style separation
- Event-driven programming

---

## ▶️ How to Run

### IntelliJ IDEA (Recommended)

1. Create a new **Java Project**
2. Copy the `src/vending` folder into your project
3. Create a `resources/` folder and add:
   ```
   item.png
   ```
4. Mark `resources/` as **Resources Root**
5. Run:
   ```
   VendingMachineApp.java
   ```

---

## 🧪 Sample Pricing Logic

- Prices are stored internally in **cents** (e.g., 250 = $2.50)
- User input is accepted in **dollars**
- Change is calculated and returned automatically

---

## 🔧 Customization & Extensions

This project is designed to be easily extended. Possible upgrades include:

- Individual images per item
- Stock quantities and restocking system
- Coin and bill denomination handling
- Admin panel for price updates
- Touchscreen-style numeric keypad
- Persistent inventory storage (files or database)

---

## ⚠️ Notes

- All items currently use the same placeholder image
- This is a **simulation**, not connected to real hardware
- Intended for **educational and demonstration purposes**

---

## 📄 License

This project is open for educational use.  
You are free to modify, extend, and adapt it for coursework or personal projects.

---

## 👤 Author

Developed as a **Java GUI application project** to demonstrate:
- Object-Oriented Design
- GUI development
- User interaction handling
- Real-world system simulation
