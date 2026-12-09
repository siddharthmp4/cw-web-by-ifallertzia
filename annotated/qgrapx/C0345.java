package qgrapx;

import java.security.SecureRandom;
import java.util.Random;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: b.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0345 {

    /* JADX INFO: renamed from: ۦ۬ۚۥ, reason: contains not printable characters */
    private static final String f1128 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=";

    /* JADX INFO: renamed from: ۦۛۘۥ, reason: contains not printable characters */
    private static final String f1126 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_:";

    /* JADX INFO: renamed from: ۦۛۜۥ, reason: contains not printable characters */
    private static final Random f1127 = new SecureRandom();

    /* JADX INFO: renamed from: ۦۖۨ, reason: contains not printable characters */
    public static String m2533(int i) {
        StringBuilder sb = new StringBuilder(i);
        for (int i2 = 0; i2 < i; i2++) {
            String str = f1126;
            sb.append(str.charAt(f1127.nextInt(str.length())));
        }
        return sb.toString();
    }
}
