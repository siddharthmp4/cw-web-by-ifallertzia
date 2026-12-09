package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase_messaging.zzj;
import com.google.android.gms.internal.firebase_messaging.zzk;
import com.google.android.gms.internal.firebase_messaging.zzn;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class zzd implements Closeable {
    private final URL url;
    private Task<Bitmap> zzea;
    private volatile InputStream zzeb;

    public static zzd zzo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new zzd(new URL(str));
        } catch (MalformedURLException e) {
            String strValueOf = String.valueOf(str);
            Log.w("FirebaseMessaging", strValueOf.length() != 0 ? "Not downloading image, bad URL: ".concat(strValueOf) : new String("Not downloading image, bad URL: "));
            return null;
        }
    }

    private zzd(URL url) {
        this.url = url;
    }

    public final void zza(Executor executor) {
        this.zzea = Tasks.call(executor, new Callable(this) { // from class: com.google.firebase.messaging.zze
            private final zzd zzed;

            {
                this.zzed = this;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zzed.zzat();
            }
        });
    }

    public final Task<Bitmap> getTask() {
        return (Task) Preconditions.checkNotNull(this.zzea);
    }

    public final Bitmap zzat() throws IOException {
        String strValueOf = String.valueOf(this.url);
        Log.i("FirebaseMessaging", new StringBuilder(String.valueOf(strValueOf).length() + 22).append("Starting download of: ").append(strValueOf).toString());
        try {
            InputStream inputStream = this.url.openConnection().getInputStream();
            try {
                InputStream inputStreamZza = zzj.zza(inputStream, 1048576L);
                try {
                    this.zzeb = inputStream;
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamZza);
                    if (bitmapDecodeStream == null) {
                        String strValueOf2 = String.valueOf(this.url);
                        String string = new StringBuilder(String.valueOf(strValueOf2).length() + 24).append("Failed to decode image: ").append(strValueOf2).toString();
                        Log.w("FirebaseMessaging", string);
                        throw new IOException(string);
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        String strValueOf3 = String.valueOf(this.url);
                        Log.d("FirebaseMessaging", new StringBuilder(String.valueOf(strValueOf3).length() + 31).append("Successfully downloaded image: ").append(strValueOf3).toString());
                    }
                    zza(null, inputStreamZza);
                    if (inputStream != null) {
                        zza(null, inputStream);
                    }
                    return bitmapDecodeStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        zza(th, inputStreamZza);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    if (inputStream != null) {
                        zza(th3, inputStream);
                    }
                    throw th4;
                }
            }
        } catch (IOException e) {
            String strValueOf4 = String.valueOf(this.url);
            Log.w("FirebaseMessaging", new StringBuilder(String.valueOf(strValueOf4).length() + 26).append("Failed to download image: ").append(strValueOf4).toString());
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        zzk.zza(this.zzeb);
    }

    private static /* synthetic */ void zza(Throwable th, InputStream inputStream) throws IOException {
        if (th == null) {
            inputStream.close();
            return;
        }
        try {
            inputStream.close();
        } catch (Throwable th2) {
            zzn.zza(th, th2);
        }
    }
}
