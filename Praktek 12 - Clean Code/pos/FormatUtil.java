package pos;
import java.util.Locale;

public class FormatUtil {
    private FormatUtil() {
        throw new IllegalStateException("Utility class");
    }
    public static String rupiah(double nilai) {
        return String.format(Locale.forLanguageTag("id-ID"), "Rp%,.2f", nilai);
    }
}
