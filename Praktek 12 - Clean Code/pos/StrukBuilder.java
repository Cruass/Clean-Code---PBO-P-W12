package pos;

public class StrukBuilder {

    private StrukBuilder() {
        throw new IllegalStateException("Utility class");
    }

    public static String buat(Keranjang keranjang) {
        StringBuilder sb = new StringBuilder();
        sb.append("===== POIN OFF-SALES =====\n");
        sb.append("Toko:Toko Rere\n");
        sb.append("================================\n");
        sb.append("ID    Nama           Qty  Subtotal\n");
        sb.append("--------------------------------\n");

        for (ItemKeranjang item : keranjang.getItems()) {
            Produk p = item.getProduk();
            sb.append(p.getId()).append("  ")
              .append(p.getNama()).append("   ")
              .append(item.getQty()).append("  ")
              .append(FormatUtil.rupiah(item.getSubtotal())).append("\n");
        }

        sb.append("--------------------------------\n");
        sb.append("TOTAL:        ").append(FormatUtil.rupiah(keranjang.getTotal())).append("\n");
        sb.append("POINTS DIDAPAT: ").append(keranjang.getPoints()).append(" (1 point per Rp 1000)\n");
        sb.append("================================\n");
        sb.append("Terima kasih! Silakan kunjungi kembali.\n");
        return sb.toString();
    }
}
