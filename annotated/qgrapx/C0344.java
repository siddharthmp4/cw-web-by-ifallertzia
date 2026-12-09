package qgrapx;

import android.util.Base64;
import java.io.UnsupportedEncodingException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۛ, reason: contains not printable characters */
/* JADX INFO: compiled from: abda.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0344 {

    /* JADX INFO: renamed from: ۥۘۖۥ, reason: contains not printable characters */
    private static final String f1125 = "1mBD4OQnsBMBaN6oISWwTmryX1lHjkW9XLZhsirCOT0=";

    /* JADX INFO: renamed from: ۦۥ, reason: contains not printable characters */
    public static String m2532(String str) {
        try {
            byte[] bArrDecode = Base64.decode(f1125, 2);
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArrDecode, "HmacSHA256"));
            return Base64.encodeToString(mac.doFinal(str.getBytes("UTF-8")), 2);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }
}
