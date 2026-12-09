package qgrapx;

import java.util.HashMap;
import okhttp3.Headers;
import okhttp3.Response;

/* JADX INFO: renamed from: qgrapx.ۦۤۜ, reason: contains not printable characters */
/* JADX INFO: compiled from: RequestNetworkController.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0244 implements Runnable {

    /* JADX INFO: renamed from: ۥۤۨۥ, reason: contains not printable characters */
    private final /* synthetic */ InterfaceC0228 f944;

    /* JADX INFO: renamed from: ۦۖۜۥ, reason: contains not printable characters */
    private final /* synthetic */ String f945;

    /* JADX INFO: renamed from: ۦۖۧۥ, reason: contains not printable characters */
    final /* synthetic */ C0238 f946;

    /* JADX INFO: renamed from: ۦۧ۫ۥ, reason: contains not printable characters */
    private final /* synthetic */ String f947;

    /* JADX INFO: renamed from: ۦۧ۬ۥ, reason: contains not printable characters */
    private final /* synthetic */ Response f948;

    RunnableC0244(C0238 c0238, Response response, InterfaceC0228 interfaceC0228, String str, String str2) {
        this.f946 = c0238;
        this.f948 = response;
        this.f944 = interfaceC0228;
        this.f947 = str;
        this.f945 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Headers headers = this.f948.headers();
        HashMap<String, Object> map = new HashMap<>();
        for (String str : headers.names()) {
            map.put(str, headers.get(str) != null ? headers.get(str) : C0343.m2530("OyEqQQ=="));
        }
        this.f944.mo2168(this.f947, this.f945, map);
    }
}
