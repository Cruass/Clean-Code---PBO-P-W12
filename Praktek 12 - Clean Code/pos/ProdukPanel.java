package pos;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProdukPanel extends JPanel {

    public interface AddToCartListener {
        void onAddToCart(Produk produk, int qty);
    }

    private final transient List<Produk> daftarProduk;
    private final JTable tabel;
    private final JLabel lblDipilih;
    private final JTextField txtQty;
    private transient AddToCartListener listener;
    

    public ProdukPanel(List<Produk> daftarProduk) {
        this.daftarProduk = daftarProduk;

        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createTitledBorder("Produk"));

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Nama Produk", "Harga (Rp)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        for (Produk p : daftarProduk) {
            model.addRow(new Object[]{p.getId(), p.getNama(), p.getHarga()});
        }
        tabel = new JTable(model);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanProdukDipilih();
            }
        });
        add(new JScrollPane(tabel), BorderLayout.CENTER);

        lblDipilih = new JLabel("Pilih produk dari tabel di atas");
        lblDipilih.setFont(lblDipilih.getFont().deriveFont(Font.BOLD));

        txtQty = new JTextField("1", 4);
        JButton btnAdd = new JButton("Add to Cart");
        btnAdd.addActionListener(e -> klikAddToCart());

        JPanel barisQty = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barisQty.add(new JLabel("Qty:"));
        barisQty.add(txtQty);
        barisQty.add(btnAdd);

        JPanel bawah = new JPanel(new GridLayout(2, 1));
        bawah.add(lblDipilih);
        bawah.add(barisQty);
        add(bawah, BorderLayout.SOUTH);
    }

    public void setAddToCartListener(AddToCartListener listener) {
        this.listener = listener;
    }

    private Produk getProdukDipilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            return null;
        }
        return daftarProduk.get(baris);
    }

    private void tampilkanProdukDipilih() {
        Produk p = getProdukDipilih();
        if (p != null) {
            lblDipilih.setText("Dipilih: " + p.getId() + " - " + p.getNama()
                    + " (" + FormatUtil.rupiah(p.getHarga()) + ")");
        }
    }

    private void klikAddToCart() {
        Produk p = getProdukDipilih();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "Pilih produk dulu dari tabel!");
            return;
        }

        int qty;
        try {
            qty = Integer.parseInt(txtQty.getText().trim());
        } catch (NumberFormatException _) {
            JOptionPane.showMessageDialog(this, "Qty harus berupa angka!");
            return;
        }
        if (qty <= 0) {
            JOptionPane.showMessageDialog(this, "Qty harus lebih dari 0!");
            return;
        }

        if (listener != null) {
            listener.onAddToCart(p, qty);
        }
        txtQty.setText("1");
    }
}