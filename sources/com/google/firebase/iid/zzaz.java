package com.google.firebase.iid;

import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzaz {
    private final zzav zzar;
    private int zzdp = 0;
    private final Map<Integer, TaskCompletionSource<Void>> zzdq = new ArrayMap();

    zzaz(zzav zzavVar) {
        this.zzar = zzavVar;
    }

    final synchronized Task<Void> zza(String str) {
        String strZzai;
        TaskCompletionSource<Void> taskCompletionSource;
        synchronized (this.zzar) {
            strZzai = this.zzar.zzai();
            this.zzar.zzf(new StringBuilder(String.valueOf(strZzai).length() + 1 + String.valueOf(str).length()).append(strZzai).append(",").append(str).toString());
        }
        taskCompletionSource = new TaskCompletionSource<>();
        this.zzdq.put(Integer.valueOf(this.zzdp + (TextUtils.isEmpty(strZzai) ? 0 : strZzai.split(",").length - 1)), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    final synchronized boolean zzao() {
        return zzap() != null;
    }

    final boolean zzc(FirebaseInstanceId firebaseInstanceId) {
        TaskCompletionSource<Void> taskCompletionSourceRemove;
        while (true) {
            synchronized (this) {
                String strZzap = zzap();
                if (strZzap == null) {
                    if (FirebaseInstanceId.zzm()) {
                        Log.d("FirebaseInstanceId", "topic sync succeeded");
                    }
                    return true;
                }
                if (!zza(firebaseInstanceId, strZzap)) {
                    return false;
                }
                synchronized (this) {
                    taskCompletionSourceRemove = this.zzdq.remove(Integer.valueOf(this.zzdp));
                    zzk(strZzap);
                    this.zzdp++;
                }
                if (taskCompletionSourceRemove != null) {
                    taskCompletionSourceRemove.setResult(null);
                }
            }
        }
    }

    private final String zzap() {
        String strZzai;
        synchronized (this.zzar) {
            strZzai = this.zzar.zzai();
        }
        if (!TextUtils.isEmpty(strZzai)) {
            String[] strArrSplit = strZzai.split(",");
            if (strArrSplit.length > 1 && !TextUtils.isEmpty(strArrSplit[1])) {
                return strArrSplit[1];
            }
            return null;
        }
        return null;
    }

    private final synchronized boolean zzk(String str) {
        synchronized (this.zzar) {
            String strZzai = this.zzar.zzai();
            String strValueOf = String.valueOf(",");
            String strValueOf2 = String.valueOf(str);
            if (strZzai.startsWith(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf))) {
                String strValueOf3 = String.valueOf(",");
                String strValueOf4 = String.valueOf(str);
                this.zzar.zzf(strZzai.substring((strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3)).length()));
                return true;
            }
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    private static boolean zza(FirebaseInstanceId firebaseInstanceId, String str) {
        String[] strArrSplit = str.split("!");
        if (strArrSplit.length == 2) {
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            byte b = -1;
            try {
                switch (str2.hashCode()) {
                    case 83:
                        if (str2.equals(ExifInterface.LATITUDE_SOUTH)) {
                            b = 0;
                        }
                        break;
                    case 84:
                    default:
                        break;
                    case 85:
                        if (str2.equals("U")) {
                            b = 1;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                        firebaseInstanceId.zzb(str3);
                        if (FirebaseInstanceId.zzm()) {
                            Log.d("FirebaseInstanceId", "subscribe operation succeeded");
                        }
                        break;
                    case 1:
                        firebaseInstanceId.zzc(str3);
                        if (FirebaseInstanceId.zzm()) {
                            Log.d("FirebaseInstanceId", "unsubscribe operation succeeded");
                        }
                        break;
                    default:
                        break;
                }
            } catch (IOException e) {
                String strValueOf = String.valueOf(e.getMessage());
                Log.e("FirebaseInstanceId", strValueOf.length() != 0 ? "Topic sync failed: ".concat(strValueOf) : new String("Topic sync failed: "));
                return false;
            }
        }
        return true;
    }
}
