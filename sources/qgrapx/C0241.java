package qgrapx;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: qgrapx.ۦۤۙ, reason: contains not printable characters */
/* JADX INFO: compiled from: RequestNetworkController.java */
/* JADX INFO: loaded from: classes9.dex */
class C0241 implements HostnameVerifier {

    /* JADX INFO: renamed from: ۦۧۨۥ, reason: contains not printable characters */
    final /* synthetic */ C0229 f941;

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return true;
    }

    C0241(C0229 c0229) {
        this.f941 = c0229;
    }
}
