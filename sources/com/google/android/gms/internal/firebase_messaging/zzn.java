package com.google.android.gms.internal.firebase_messaging;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes.dex */
public final class zzn {
    private static final zzm zzk;
    private static final int zzl;

    static final class zza extends zzm {
        zza() {
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzm
        public final void zza(Throwable th, Throwable th2) {
        }
    }

    public static void zza(Throwable th, Throwable th2) {
        zzk.zza(th, th2);
    }

    private static Integer zzb() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(System.err);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:5:0x0008, B:7:0x0010, B:8:0x0016, B:10:0x001f, B:11:0x0025), top: B:25:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {all -> 0x002b, blocks: (B:5:0x0008, B:7:0x0010, B:8:0x0016, B:10:0x001f, B:11:0x0025), top: B:25:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016 A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:5:0x0008, B:7:0x0010, B:8:0x0016, B:10:0x001f, B:11:0x0025), top: B:25:0x0008 }] */
    static {
        Integer numZzb;
        zzm zzaVar;
        try {
            numZzb = zzb();
            if (numZzb == null) {
                if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                    zzaVar = new zzq();
                } else {
                    zzaVar = new zza();
                }
            } else {
                try {
                    if (numZzb.intValue() >= 19) {
                        zzaVar = new zzr();
                    } else if (!Boolean.getBoolean("com.google.devtools.build.android.desugar.runtime.twr_disable_mimic")) {
                        zzaVar = new zzq();
                    } else {
                        zzaVar = new zza();
                    }
                } catch (Throwable th) {
                    th = th;
                    PrintStream printStream = System.err;
                    String name = zza.class.getName();
                    printStream.println(new StringBuilder(String.valueOf(name).length() + 133).append("An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy ").append(name).append("will be used. The error is: ").toString());
                    th.printStackTrace(System.err);
                    zzaVar = new zza();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            numZzb = null;
        }
        zzk = zzaVar;
        zzl = numZzb != null ? numZzb.intValue() : 1;
    }
}
