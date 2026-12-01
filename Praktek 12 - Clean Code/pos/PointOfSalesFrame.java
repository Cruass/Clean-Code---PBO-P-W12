package pos;
import javax.swing.*;
import java.util.List;

public class PointOfSalesFrame extends JFrame {

    public PointOfSalesFrame() {
        setTitle("POIN Off-Sales - Java Swing");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setJMenuBar(buatMenu());

        List<Produk> daftarProduk = List.of(
                new Produk("P001", "Air Mineral 600ml", 3000),
                new Produk("P002", "Kopi Sachet", 5000),
                new Produk("P003", "Roti isi", 8000),
                new Produk("P004", "Snack Keripik", 6000),
                new Produk("P005", "Minuman Botol", 12000)
        );

        ProdukPanel produkPanel = new ProdukPanel(daftarProduk);
        KeranjangPanel keranjangPanel = new KeranjangPanel();

        produkPanel.setAddToCartListener(keranjangPanel::tambahItem);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                produkPanel, keranjangPanel);
        split.setDividerLocation(480);
        add(split);
    }

    private JMenuBar buatMenu() {
        JMenuBar bar = new JMenuBar();

        JMenu menuFile = new JMenu("File");
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        itemKeluar.addActionListener(e -> System.exit(0));
        menuFile.add(itemKeluar);

        JMenu menuHelp = new JMenu("Help");
        JMenuItem itemAbout = new JMenuItem("About");
        itemAbout.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "POIN Off-Sales\nAplikasi POS sederhana dengan Java Swing"));
        menuHelp.add(itemAbout);

        bar.add(menuFile);
        bar.add(menuHelp);
        return bar;
    }
}


