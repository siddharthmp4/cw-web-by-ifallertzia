package qgrapx;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: g.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0342 {

    /* JADX INFO: renamed from: ۥۘۙۥ, reason: contains not printable characters */
    private static final String f1123 = "fghIJKlmnoptuvwxyzUVWXYZDEijkOPQRSqrsTabcABCdeFGHLMN";

    /* JADX INFO: renamed from: ۥۘۘۥ, reason: contains not printable characters */
    private static final String f1122 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* JADX INFO: renamed from: ۦۛۛۥ, reason: contains not printable characters */
    private static final Map<Character, Character> f1124 = new HashMap();

    static {
        for (int i = 0; i < "fghIJKlmnoptuvwxyzUVWXYZDEijkOPQRSqrsTabcABCdeFGHLMN".length(); i++) {
            f1124.put(Character.valueOf("fghIJKlmnoptuvwxyzUVWXYZDEijkOPQRSqrsTabcABCdeFGHLMN".charAt(i)), Character.valueOf("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(i)));
        }
    }

    /* JADX INFO: renamed from: ۦۖۜ, reason: contains not printable characters */
    public static String m2528(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (char cCharValue : str.toCharArray()) {
            Map<Character, Character> map = f1124;
            if (map.containsKey(Character.valueOf(cCharValue))) {
                cCharValue = map.get(Character.valueOf(cCharValue)).charValue();
            }
            sb.append(cCharValue);
        }
        return sb.toString();
    }
}
