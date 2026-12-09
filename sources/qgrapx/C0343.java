package qgrapx;

import android.util.Base64;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۚ, reason: contains not printable characters */
/* JADX INFO: compiled from: StringFogImpl.java */
/* JADX INFO: loaded from: classes9.dex */
public final class C0343 {
    /* JADX INFO: renamed from: ۦۤۥ, reason: contains not printable characters */
    public static String m2530(String str) {
        return new C0343().m2531(str, "UTF-8");
    }

    /* JADX INFO: renamed from: ۦۖ۫, reason: contains not printable characters */
    public String m2531(String str, String str2) {
        try {
            return new String(m2529(Base64.decode(str, 2), str2), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new String(m2529(Base64.decode(str, 2), str2));
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private static byte[] m2529(byte[] bArr, String str) {
        int length = bArr.length;
        int length2 = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            if (i2 >= length2) {
                i2 = 0;
            }
            bArr[i] = (byte) (bArr[i] ^ str.charAt(i2));
            i++;
            i2++;
        }
        return bArr;
    }
}
