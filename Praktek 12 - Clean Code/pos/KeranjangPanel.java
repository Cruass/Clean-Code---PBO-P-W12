package pos;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KeranjangPanel extends JPanel {
private final transient Keranjang keranjang = new Keranjang();

    private final DefaultTableModel model;
    private final JLabel lblTotal;
    private final JLabel lblPoints;
    private final JTextArea areaStruk;

    public KeranjangPanel() {
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createTitledBorder("Keranjang"));

        model = new DefaultTableModel(
                new String[]{"ID", "Nama Produk", "Qty", "Harga", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        JScrollPane scrollTabel = new JScrollPane(new JTable(model));
        scrollTabel.setPreferredSize(new Dimension(100, 250));
        add(scrollTabel, BorderLayout.NORTH);

        lblTotal = new JLabel("Total: " + FormatUtil.rupiah(0));
        lblTotal.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblPoints = new JLabel("Points: 0");

        JButton btnCheckout = new JButton("Checkout");
        btnCheckout.addActionListener(e -> checkout());
        JButton btnCetak = new JButton("Cetak");
        btnCetak.addActionListener(e -> cetak());

        JLabel lblStruk = new JLabel("Struk:");
        lblStruk.setFont(lblStruk.getFont().deriveFont(Font.BOLD));

        areaStruk = new JTextArea(12, 30);
        areaStruk.setEditable(false);
        areaStruk.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollStruk = new JScrollPane(areaStruk);

        JPanel tengah = new JPanel();
        tengah.setLayout(new BoxLayout(tengah, BoxLayout.Y_AXIS));
        tengah.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 10));
        for (JComponent c : new JComponent[]{lblTotal, lblPoints, btnCheckout,
                btnCetak, lblStruk, scrollStruk}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        tengah.add(lblTotal);
        tengah.add(Box.createVerticalStrut(8));
        tengah.add(lblPoints);
        tengah.add(Box.createVerticalStrut(8));
        tengah.add(btnCheckout);
        tengah.add(btnCetak);
        tengah.add(Box.createVerticalStrut(10));
        tengah.add(lblStruk);
        tengah.add(scrollStruk);
        add(tengah, BorderLayout.CENTER);
    }

    public void tambahItem(Produk produk, int qty) {
        keranjang.tambah(produk, qty);
        refresh();
    }

    private void refresh() {
        model.setRowCount(0);
        for (ItemKeranjang item : keranjang.getItems()) {
            Produk p = item.getProduk();
            model.addRow(new Object[]{
                    p.getId(), p.getNama(), item.getQty(),
                    FormatUtil.rupiah(p.getHarga()),
                    FormatUtil.rupiah(item.getSubtotal())
            });
        }
        lblTotal.setText("Total: " + FormatUtil.rupiah(keranjang.getTotal()));
        lblPoints.setText("Points: " + keranjang.getPoints());
    }

    private void checkout() {
        if (keranjang.isKosong()) {
            JOptionPane.showMessageDialog(this, "Keranjang masih kosong!");
            return;
        }
        areaStruk.setText(StrukBuilder.buat(keranjang));
        areaStruk.setCaretPosition(0);

        keranjang.kosongkan();
        refresh();
    }

    private void cetak() {
        if (areaStruk.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Belum ada struk. Lakukan Checkout dulu!");
            return;
        }
        try {
            areaStruk.print(); 
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal mencetak: " + ex.getMessage());
        }
    }
}
