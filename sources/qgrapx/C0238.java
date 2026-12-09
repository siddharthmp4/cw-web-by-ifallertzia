package qgrapx;

import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: renamed from: qgrapx.ۦۤۖ, reason: contains not printable characters */
/* JADX INFO: compiled from: RequestNetworkController.java */
/* JADX INFO: loaded from: classes9.dex */
class C0238 implements Callback {

    /* JADX INFO: renamed from: ۥۤۤۥ, reason: contains not printable characters */
    private final /* synthetic */ C0230 f932;

    /* JADX INFO: renamed from: ۦۖۥۥ, reason: contains not printable characters */
    private final /* synthetic */ String f933;

    /* JADX INFO: renamed from: ۦۖۦۥ, reason: contains not printable characters */
    final /* synthetic */ C0229 f934;

    /* JADX INFO: renamed from: ۦۧۧۥ, reason: contains not printable characters */
    private final /* synthetic */ InterfaceC0228 f935;

    C0238(C0229 c0229, C0230 c0230, InterfaceC0228 interfaceC0228, String str) {
        this.f934 = c0229;
        this.f932 = c0230;
        this.f935 = interfaceC0228;
        this.f933 = str;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        this.f932.m2433().runOnUiThread(new RunnableC0239(this, this.f935, this.f933, iOException));
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        this.f932.m2433().runOnUiThread(new RunnableC0244(this, response, this.f935, this.f933, response.body().string().trim()));
    }
}
