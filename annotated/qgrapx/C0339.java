package qgrapx;

/* JADX INFO: renamed from: qgrapx.ۦ۫ۖ, reason: contains not printable characters */
/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0339 {
    /* JADX INFO: renamed from: ۦۖ۟, reason: contains not printable characters */
    public static String m2521(String str) {
        String strReplaceAll = str.replaceAll("[\\/:*?\"<>|]", "_");
        return strReplaceAll.length() > 251 ? strReplaceAll.substring(0, 251) : strReplaceAll;
    }
}
