package qgrapx;

import java.io.IOException;

/* JADX INFO: renamed from: qgrapx.ۦۤۗ, reason: contains not printable characters */
/* JADX INFO: compiled from: RequestNetworkController.java */
/* JADX INFO: loaded from: classes9.dex */
class RunnableC0239 implements Runnable {

    /* JADX INFO: renamed from: ۥۤۦۥ, reason: contains not printable characters */
    private final /* synthetic */ IOException f936;

    /* JADX INFO: renamed from: ۥۤۧۥ, reason: contains not printable characters */
    private final /* synthetic */ InterfaceC0228 f937;

    /* JADX INFO: renamed from: ۦۖۨۥ, reason: contains not printable characters */
    private final /* synthetic */ String f938;

    /* JADX INFO: renamed from: ۦۧۦۥ, reason: contains not printable characters */
    final /* synthetic */ C0238 f939;

    RunnableC0239(C0238 c0238, InterfaceC0228 interfaceC0228, String str, IOException iOException) {
        this.f939 = c0238;
        this.f937 = interfaceC0228;
        this.f938 = str;
        this.f936 = iOException;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f937.mo2167(this.f938, this.f936.getMessage());
    }
}
