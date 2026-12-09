package qgrapx;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: qgrapx.ۦۤۘ, reason: contains not printable characters */
/* JADX INFO: compiled from: RequestNetworkController.java */
/* JADX INFO: loaded from: classes9.dex */
class C0240 implements X509TrustManager {

    /* JADX INFO: renamed from: ۥۤۥۥ, reason: contains not printable characters */
    final /* synthetic */ C0229 f940;

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    C0240(C0229 c0229) {
        this.f940 = c0229;
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
