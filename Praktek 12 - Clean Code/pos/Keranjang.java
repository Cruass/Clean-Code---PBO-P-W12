package pos;
import java.util.ArrayList;
import java.util.List;

public class Keranjang {
    private static final int HARGA_PER_POINT = 1000; 

    private final List<ItemKeranjang> items = new ArrayList<>();

    public void tambah(Produk produk, int qty) {
        for (ItemKeranjang item : items) {
            if (item.getProduk().getId().equals(produk.getId())) {
                item.tambahQty(qty);
                return;
            }
        }
        items.add(new ItemKeranjang(produk, qty));
    }

    public double getTotal() {
        double total = 0;
        for (ItemKeranjang item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getPoints() {
        return (int) (getTotal() / HARGA_PER_POINT);
    }

    public boolean isKosong() {
        return items.isEmpty();
    }

    public void kosongkan() {
        items.clear();
    }

    public List<ItemKeranjang> getItems() {
        return items;
    }
}
