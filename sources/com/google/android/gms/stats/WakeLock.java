package com.google.android.gms.stats;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.providers.PooledExecutorsProvider;
import com.google.android.gms.common.stats.StatsUtils;
import com.google.android.gms.common.stats.WakeLockTracker;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.common.util.WorkSourceUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes.dex */
@ShowFirstParty
@ThreadSafe
@KeepForSdk
public class WakeLock {
    private static ScheduledExecutorService zzn;
    private static volatile zza zzo = new com.google.android.gms.stats.zza();
    private final Object zza;
    private final PowerManager.WakeLock zzb;
    private WorkSource zzc;
    private final int zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final Context zzh;
    private boolean zzi;
    private final Map<String, Integer[]> zzj;
    private final Set<Future<?>> zzk;
    private int zzl;
    private AtomicInteger zzm;

    public interface zza {
    }

    @KeepForSdk
    public WakeLock(@NonNull Context context, int i, @NonNull String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    private WakeLock(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3) {
        this(context, i, str, null, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private WakeLock(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3, @Nullable String str4) {
        String packageName;
        String strConcat;
        this.zza = this;
        this.zzi = true;
        this.zzj = new HashMap();
        this.zzk = Collections.synchronizedSet(new HashSet());
        this.zzm = new AtomicInteger(0);
        Preconditions.checkNotNull(context, "WakeLock: context must not be null");
        Preconditions.checkNotEmpty(str, "WakeLock: wakeLockName must not be empty");
        this.zzd = i;
        this.zzf = null;
        this.zzg = null;
        this.zzh = context.getApplicationContext();
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String strValueOf = String.valueOf("*gcore*:");
            String strValueOf2 = String.valueOf(str);
            if (strValueOf2.length() != 0) {
                strConcat = strValueOf.concat(strValueOf2);
            } else {
                strConcat = str;
                String str5 = new String(strValueOf);
            }
            this.zze = strConcat;
        } else {
            this.zze = str;
        }
        this.zzb = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (WorkSourceUtil.hasWorkSourcePermission(context)) {
            if (Strings.isEmptyOrWhitespace(str3)) {
                packageName = context.getPackageName();
            } else {
                packageName = str3;
            }
            this.zzc = WorkSourceUtil.fromPackage(context, packageName);
            WorkSource workSource = this.zzc;
            if (workSource != null && WorkSourceUtil.hasWorkSourcePermission(this.zzh)) {
                if (this.zzc != null) {
                    this.zzc.add(workSource);
                } else {
                    this.zzc = workSource;
                }
                try {
                    this.zzb.setWorkSource(this.zzc);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
                    Log.wtf("WakeLock", e.toString());
                }
            }
        }
        if (zzn == null) {
            zzn = PooledExecutorsProvider.getInstance().newSingleThreadScheduledExecutor();
        }
    }

    private final List<String> zza() {
        return WorkSourceUtil.getNames(this.zzc);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00e8 A[Catch: all -> 0x019d, TryCatch #0 {, blocks: (B:5:0x0055, B:7:0x0061, B:12:0x008e, B:14:0x0098, B:16:0x00be, B:22:0x00fc, B:24:0x0151, B:30:0x0189, B:18:0x00e8, B:20:0x00f2, B:9:0x006b, B:11:0x0079), top: B:36:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00fc A[Catch: all -> 0x019d, TryCatch #0 {, blocks: (B:5:0x0055, B:7:0x0061, B:12:0x008e, B:14:0x0098, B:16:0x00be, B:22:0x00fc, B:24:0x0151, B:30:0x0189, B:18:0x00e8, B:20:0x00f2, B:9:0x006b, B:11:0x0079), top: B:36:0x0055 }] */
    @KeepForSdk
    public void acquire(long j) {
        boolean z;
        this.zzm.incrementAndGet();
        String strZza = zza((String) null);
        synchronized (this.zza) {
            if ((!this.zzj.isEmpty() || this.zzl > 0) && !this.zzb.isHeld()) {
                this.zzj.clear();
                this.zzl = 0;
            }
            if (!this.zzi) {
                if (!this.zzi && this.zzl == 0) {
                    WakeLockTracker.getInstance().registerEvent(this.zzh, StatsUtils.getEventKey(this.zzb, strZza), 7, this.zze, strZza, null, this.zzd, zza(), j);
                    this.zzl++;
                }
            } else {
                Integer[] numArr = this.zzj.get(strZza);
                if (numArr == null) {
                    this.zzj.put(strZza, new Integer[]{1});
                    z = true;
                } else {
                    numArr[0] = Integer.valueOf(numArr[0].intValue() + 1);
                    z = false;
                }
                if (!z) {
                    if (!this.zzi) {
                        WakeLockTracker.getInstance().registerEvent(this.zzh, StatsUtils.getEventKey(this.zzb, strZza), 7, this.zze, strZza, null, this.zzd, zza(), j);
                        this.zzl++;
                    }
                } else {
                    WakeLockTracker.getInstance().registerEvent(this.zzh, StatsUtils.getEventKey(this.zzb, strZza), 7, this.zze, strZza, null, this.zzd, zza(), j);
                    this.zzl++;
                }
            }
        }
        this.zzb.acquire();
        if (j > 0) {
            zzn.schedule(new zzb(this), j, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006b A[Catch: all -> 0x00e4, TryCatch #0 {, blocks: (B:8:0x0048, B:10:0x004c, B:18:0x0076, B:20:0x00b3, B:24:0x00bc, B:26:0x00c5, B:27:0x00cf, B:14:0x006b, B:16:0x0070), top: B:33:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0076 A[Catch: all -> 0x00e4, TryCatch #0 {, blocks: (B:8:0x0048, B:10:0x004c, B:18:0x0076, B:20:0x00b3, B:24:0x00bc, B:26:0x00c5, B:27:0x00cf, B:14:0x006b, B:16:0x0070), top: B:33:0x0048 }] */
    @KeepForSdk
    public void release() {
        boolean z;
        if (this.zzm.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.zze).concat(" release without a matched acquire!"));
        }
        String strZza = zza((String) null);
        synchronized (this.zza) {
            if (!this.zzi) {
                if (!this.zzi && this.zzl == 1) {
                    WakeLockTracker.getInstance().registerEvent(this.zzh, StatsUtils.getEventKey(this.zzb, strZza), 8, this.zze, strZza, null, this.zzd, zza());
                    this.zzl--;
                }
            } else {
                Integer[] numArr = this.zzj.get(strZza);
                if (numArr == null) {
                    z = false;
                } else if (numArr[0].intValue() == 1) {
                    this.zzj.remove(strZza);
                    z = true;
                } else {
                    numArr[0] = Integer.valueOf(numArr[0].intValue() - 1);
                    z = false;
                }
                if (!z) {
                    if (!this.zzi) {
                        WakeLockTracker.getInstance().registerEvent(this.zzh, StatsUtils.getEventKey(this.zzb, strZza), 8, this.zze, strZza, null, this.zzd, zza());
                        this.zzl--;
                    }
                } else {
                    WakeLockTracker.getInstance().registerEvent(this.zzh, StatsUtils.getEventKey(this.zzb, strZza), 8, this.zze, strZza, null, this.zzd, zza());
                    this.zzl--;
                }
            }
        }
        zza(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(int i) {
        if (this.zzb.isHeld()) {
            try {
                this.zzb.release();
            } catch (RuntimeException e) {
                if (e.getClass().equals(RuntimeException.class)) {
                    Log.e("WakeLock", String.valueOf(this.zze).concat(" was already released!"), e);
                } else {
                    throw e;
                }
            }
            this.zzb.isHeld();
        }
    }

    private final String zza(String str) {
        if (this.zzi && !TextUtils.isEmpty(str)) {
            return str;
        }
        return this.zzf;
    }

    @KeepForSdk
    public void setReferenceCounted(boolean z) {
        this.zzb.setReferenceCounted(z);
        this.zzi = z;
    }

    @KeepForSdk
    public boolean isHeld() {
        return this.zzb.isHeld();
    }
}
