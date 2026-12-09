package qgrapx;

import androidx.media3.common.C;
import com.google.gson.Gson;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: renamed from: qgrapx.ۦۢۡ, reason: contains not printable characters */
/* JADX INFO: compiled from: RequestNetworkController.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0229 {

    /* JADX INFO: renamed from: ۦۧۤۥ, reason: contains not printable characters */
    private static C0229 f915;

    /* JADX INFO: renamed from: ۥۤۡۥ, reason: contains not printable characters */
    protected OkHttpClient f917;

    /* JADX INFO: renamed from: ۥۤ۬ۥ, reason: contains not printable characters */
    public static final String f913 = C0343.m2530("EhES");

    /* JADX INFO: renamed from: ۦۖۤۥ, reason: contains not printable characters */
    public static final String f914 = C0343.m2530("BRsVeQ==");

    /* JADX INFO: renamed from: ۦۧۥۥ, reason: contains not printable characters */
    public static final String f916 = C0343.m2530("BQES");

    /* JADX INFO: renamed from: ۥۤۢۥ, reason: contains not printable characters */
    public static final String f912 = C0343.m2530("EREKaGwQ");

    /* JADX INFO: renamed from: ۦۗ۬, reason: contains not printable characters */
    public static synchronized C0229 m2426() {
        if (f915 == null) {
            f915 = new C0229();
        }
        return f915;
    }

    /* JADX INFO: renamed from: ۦۥۥ, reason: contains not printable characters */
    private OkHttpClient m2427() {
        if (this.f917 == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            try {
                TrustManager[] trustManagerArr = {new C0240(this)};
                SSLContext sSLContext = SSLContext.getInstance(C0343.m2530("ARgV"));
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                builder.sslSocketFactory(sSLContext.getSocketFactory(), (X509TrustManager) trustManagerArr[0]);
                builder.connectTimeout(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, TimeUnit.MILLISECONDS);
                builder.readTimeout(25000L, TimeUnit.MILLISECONDS);
                builder.writeTimeout(25000L, TimeUnit.MILLISECONDS);
                builder.hostnameVerifier(new C0241(this));
            } catch (Exception unused) {
            }
            this.f917 = builder.build();
        }
        return this.f917;
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public void m2428(C0230 c0230, String str, String str2, String str3, InterfaceC0228 interfaceC0228) {
        Request.Builder builder = new Request.Builder();
        Headers.Builder builder2 = new Headers.Builder();
        if (c0230.m2432().size() > 0) {
            for (Map.Entry<String, Object> entry : c0230.m2432().entrySet()) {
                builder2.add(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        try {
            if (c0230.m2434() == 0) {
                if (str.equals(f913)) {
                    try {
                        HttpUrl.Builder builderNewBuilder = HttpUrl.parse(str2).newBuilder();
                        if (c0230.m2435().size() > 0) {
                            for (Map.Entry<String, Object> entry2 : c0230.m2435().entrySet()) {
                                builderNewBuilder.addQueryParameter(entry2.getKey(), String.valueOf(entry2.getValue()));
                            }
                        }
                        builder.url(builderNewBuilder.build()).headers(builder2.build()).get();
                    } catch (NullPointerException unused) {
                        throw new NullPointerException(C0343.m2530("IDojVUgwNzJIXHUhNEECdQ==") + str2);
                    }
                } else {
                    FormBody.Builder builder3 = new FormBody.Builder();
                    if (c0230.m2435().size() > 0) {
                        for (Map.Entry<String, Object> entry3 : c0230.m2435().entrySet()) {
                            builder3.add(entry3.getKey(), String.valueOf(entry3.getValue()));
                        }
                    }
                    builder.url(str2).headers(builder2.build()).method(str, builder3.build());
                }
            } else {
                RequestBody requestBodyCreate = RequestBody.create(MediaType.parse(C0343.m2530("NCQ2QVE2NTJEVzt7LF5XOw==")), new Gson().toJson(c0230.m2435()));
                if (str.equals(f913)) {
                    builder.url(str2).headers(builder2.build()).get();
                } else {
                    builder.url(str2).headers(builder2.build()).method(str, requestBodyCreate);
                }
            }
            m2427().newCall(builder.build()).enqueue(new C0238(this, c0230, interfaceC0228, str3));
        } catch (Exception e) {
            interfaceC0228.mo2167(str3, e.getMessage());
        }
    }
}
