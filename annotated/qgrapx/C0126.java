package qgrapx;

import java.util.HashMap;

/* JADX INFO: renamed from: qgrapx.ۦۚۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: HeaderUtil.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0126 {
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public static HashMap<String, Object> m2279(String str, String str2, String str3, String str4) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("x-Client-Id", str);
        map.put("token", str2);
        map.put("usertype", "");
        map.put("appver", str3);
        map.put("apptype", "android");
        map.put("Connection", "keep-alive");
        map.put("Cache-Control", "no-cache");
        map.put("Content-Type", "application/json");
        return map;
    }
}
