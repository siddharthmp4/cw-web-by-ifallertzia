package com.google.android.gms.dynamite;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {
    public static final int LOCAL = -1;
    public static final int NONE = 0;
    public static final int NO_SELECTION = 0;
    public static final int REMOTE = 1;
    private static Boolean zzb;
    private static String zzc;
    private static boolean zzd;
    private static zzq zzk;
    private static zzr zzl;
    private final Context zzj;
    private static int zze = -1;
    private static Boolean zzf = null;
    private static final ThreadLocal zzg = new ThreadLocal();
    private static final ThreadLocal zzh = new zzd();
    private static final VersionPolicy.IVersions zzi = new zze();
    public static final VersionPolicy PREFER_REMOTE = new zzf();
    public static final VersionPolicy PREFER_LOCAL = new zzg();
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzh();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzi();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzj();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzk();
    public static final VersionPolicy zza = new zzl();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, zzp zzpVar) {
            super(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, zzp zzpVar) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public interface VersionPolicy {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
        public interface IVersions {
            int zza(Context context, String str);

            int zzb(Context context, String str, boolean z) throws LoadingException;
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
        public static class SelectionResult {
            public int localVersion = 0;
            public int remoteVersion = 0;
            public int selection = 0;
        }

        SelectionResult selectModule(Context context, String str, IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzj = context;
    }

    public static int getLocalVersion(Context context, String moduleId) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + moduleId + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), moduleId)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + moduleId + "'");
            return 0;
        } catch (ClassNotFoundException e) {
            Log.w("DynamiteModule", "Local module descriptor class for " + moduleId + " not found.");
            return 0;
        } catch (Exception e2) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e2.getMessage())));
            return 0;
        }
    }

    public static int getRemoteVersion(Context context, String moduleId) {
        return zza(context, moduleId, false);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0202  */
    /* JADX WARN: Code duplicated, block: B:105:0x020a A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TRY_ENTER, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0213 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x021c A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0227  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c3 A[Catch: all -> 0x030c, TryCatch #6 {all -> 0x030c, blocks: (B:5:0x002b, B:9:0x0075, B:14:0x007d, B:17:0x0083, B:28:0x00a7, B:128:0x0242, B:129:0x024d, B:141:0x0263, B:143:0x0281, B:145:0x0292, B:155:0x02ba, B:156:0x02c2, B:132:0x0251, B:135:0x0255, B:136:0x025d, B:157:0x02c3, B:158:0x02da, B:159:0x02db, B:160:0x030b), top: B:180:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:174:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0083 A[Catch: all -> 0x030c, TRY_LEAVE, TryCatch #6 {all -> 0x030c, blocks: (B:5:0x002b, B:9:0x0075, B:14:0x007d, B:17:0x0083, B:28:0x00a7, B:128:0x0242, B:129:0x024d, B:141:0x0263, B:143:0x0281, B:145:0x0292, B:155:0x02ba, B:156:0x02c2, B:132:0x0251, B:135:0x0255, B:136:0x025d, B:157:0x02c3, B:158:0x02da, B:159:0x02db, B:160:0x030b), top: B:180:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:185:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 A[Catch: all -> 0x0234, TryCatch #12 {all -> 0x0234, blocks: (B:30:0x00aa, B:32:0x00b0, B:33:0x00b2), top: B:185:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[Catch: all -> 0x023f, LoadingException -> 0x024e, RemoteException -> 0x0252, TRY_ENTER, TryCatch #12 {RemoteException -> 0x0252, LoadingException -> 0x024e, all -> 0x023f, blocks: (B:29:0x00a9, B:35:0x00b5, B:37:0x00bb, B:38:0x00d9, B:42:0x00e0, B:44:0x00e8, B:46:0x00ec, B:47:0x00f7), top: B:184:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb A[Catch: all -> 0x023f, LoadingException -> 0x024e, RemoteException -> 0x0252, TryCatch #12 {RemoteException -> 0x0252, LoadingException -> 0x024e, all -> 0x023f, blocks: (B:29:0x00a9, B:35:0x00b5, B:37:0x00bb, B:38:0x00d9, B:42:0x00e0, B:44:0x00e8, B:46:0x00ec, B:47:0x00f7), top: B:184:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0 A[Catch: all -> 0x023f, LoadingException -> 0x024e, RemoteException -> 0x0252, TRY_ENTER, TryCatch #12 {RemoteException -> 0x0252, LoadingException -> 0x024e, all -> 0x023f, blocks: (B:29:0x00a9, B:35:0x00b5, B:37:0x00bb, B:38:0x00d9, B:42:0x00e0, B:44:0x00e8, B:46:0x00ec, B:47:0x00f7), top: B:184:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x015e A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0170 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0196 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x019d A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a5 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b4 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c0 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01d0 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e5 A[Catch: all -> 0x0239, LoadingException -> 0x023b, RemoteException -> 0x023d, TRY_LEAVE, TryCatch #13 {RemoteException -> 0x023d, LoadingException -> 0x023b, all -> 0x0239, blocks: (B:55:0x0107, B:57:0x010d, B:59:0x0134, B:61:0x013c, B:62:0x0143, B:63:0x014b, B:58:0x0121, B:67:0x0150, B:70:0x0153, B:71:0x015d, B:72:0x015e, B:73:0x0168, B:77:0x016d, B:80:0x0170, B:82:0x0196, B:84:0x019d, B:86:0x01a5, B:93:0x01df, B:95:0x01e5, B:105:0x020a, B:106:0x0212, B:87:0x01b4, B:88:0x01bc, B:91:0x01c0, B:92:0x01d0, B:107:0x0213, B:108:0x021b, B:109:0x021c, B:110:0x0226, B:119:0x0238, B:39:0x00da, B:40:0x00dc), top: B:184:0x00a9, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f6  */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x02c3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00bb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0170, please report this as an issue */
    @ResultIgnorabilityUnspecified
    public static DynamiteModule load(Context context, VersionPolicy policy, String moduleId) throws LoadingException {
        int i;
        int i2;
        Boolean bool;
        zzq zzqVarZzg;
        int iZze;
        IObjectWrapper iObjectWrapperZzh;
        Object objUnwrap;
        DynamiteModule dynamiteModule;
        zzn zznVar;
        Cursor cursor;
        zzr zzrVar;
        zzn zznVar2;
        IObjectWrapper iObjectWrapperZze;
        Cursor cursor2;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = zzg;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn(null);
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = zzh;
        long jLongValue = ((Long) threadLocal2.get()).longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.elapsedRealtime()));
            VersionPolicy.SelectionResult selectionResultSelectModule = policy.selectModule(context, moduleId, zzi);
            Log.i("DynamiteModule", "Considering local module " + moduleId + ":" + selectionResultSelectModule.localVersion + " and remote module " + moduleId + ":" + selectionResultSelectModule.remoteVersion);
            int i3 = selectionResultSelectModule.selection;
            if (i3 != 0) {
                if (i3 != -1) {
                    if (i3 == 1 || selectionResultSelectModule.remoteVersion != 0) {
                        if (i3 == -1) {
                            DynamiteModule dynamiteModuleZzc = zzc(applicationContext, moduleId);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(Long.valueOf(jLongValue));
                            }
                            cursor2 = zznVar4.zza;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(zznVar3);
                            return dynamiteModuleZzc;
                        }
                        if (i3 == 1) {
                            throw new LoadingException("VersionPolicy returned invalid code:" + i3, null);
                        }
                        try {
                            try {
                                i2 = selectionResultSelectModule.remoteVersion;
                                try {
                                    try {
                                        try {
                                            synchronized (DynamiteModule.class) {
                                                try {
                                                    if (zzf(context)) {
                                                        throw new LoadingException("Remote loading disabled", null);
                                                    }
                                                    bool = zzb;
                                                    if (bool != null) {
                                                        throw new LoadingException("Failed to determine which loading route to use.", null);
                                                    }
                                                    if (bool.booleanValue()) {
                                                        Log.i("DynamiteModule", "Selected remote version of " + moduleId + ", version >= " + i2);
                                                        synchronized (DynamiteModule.class) {
                                                            try {
                                                                zzrVar = zzl;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                while (true) {
                                                                    try {
                                                                        throw th;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (zzrVar != null) {
                                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                                        }
                                                        zznVar2 = (zzn) threadLocal.get();
                                                        if (zznVar2 != null || zznVar2.zza == null) {
                                                            throw new LoadingException("No result cursor", null);
                                                        }
                                                        Context applicationContext2 = context.getApplicationContext();
                                                        Cursor cursor3 = zznVar2.zza;
                                                        ObjectWrapper.wrap(null);
                                                        try {
                                                            synchronized (DynamiteModule.class) {
                                                                try {
                                                                    Boolean boolValueOf = Boolean.valueOf(zze >= 2);
                                                                    if (boolValueOf.booleanValue()) {
                                                                        Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                                        iObjectWrapperZze = zzrVar.zzf(ObjectWrapper.wrap(applicationContext2), moduleId, i2, ObjectWrapper.wrap(cursor3));
                                                                    } else {
                                                                        Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                                        iObjectWrapperZze = zzrVar.zze(ObjectWrapper.wrap(applicationContext2), moduleId, i2, ObjectWrapper.wrap(cursor3));
                                                                    }
                                                                    Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze);
                                                                    if (context2 == null) {
                                                                        throw new LoadingException("Failed to get module context", null);
                                                                    }
                                                                    dynamiteModule = new DynamiteModule(context2);
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                        }
                                                    } else {
                                                        Log.i("DynamiteModule", "Selected remote version of " + moduleId + ", version >= " + i2);
                                                        zzqVarZzg = zzg(context);
                                                        if (zzqVarZzg != null) {
                                                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                                        }
                                                        iZze = zzqVarZzg.zze();
                                                        if (iZze >= 3) {
                                                            zznVar = (zzn) threadLocal.get();
                                                            if (zznVar != null) {
                                                                throw new LoadingException("No cached result cursor holder", null);
                                                            }
                                                            iObjectWrapperZzh = zzqVarZzg.zzi(ObjectWrapper.wrap(context), moduleId, i2, ObjectWrapper.wrap(zznVar.zza));
                                                        } else if (iZze == 2) {
                                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                            iObjectWrapperZzh = zzqVarZzg.zzj(ObjectWrapper.wrap(context), moduleId, i2);
                                                        } else {
                                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                            iObjectWrapperZzh = zzqVarZzg.zzh(ObjectWrapper.wrap(context), moduleId, i2);
                                                        }
                                                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                                                        if (objUnwrap != null) {
                                                            throw new LoadingException("Failed to load remote module.", null);
                                                        }
                                                        dynamiteModule = new DynamiteModule((Context) objUnwrap);
                                                    }
                                                    if (jLongValue == 0) {
                                                        threadLocal2.remove();
                                                    } else {
                                                        threadLocal2.set(Long.valueOf(jLongValue));
                                                    }
                                                    cursor = zznVar4.zza;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    threadLocal.set(zznVar3);
                                                    return dynamiteModule;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                        }
                                    } catch (RemoteException e) {
                                        e = e;
                                        throw new LoadingException("Failed to load remote module.", e, null);
                                    } catch (LoadingException e2) {
                                        throw e2;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        CrashUtils.addDynamiteErrorToDropBox(context, th);
                                        throw new LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (RemoteException e3) {
                                    e = e3;
                                    throw new LoadingException("Failed to load remote module.", e, null);
                                } catch (LoadingException e4) {
                                    throw e4;
                                } catch (Throwable th8) {
                                    th = th8;
                                    CrashUtils.addDynamiteErrorToDropBox(context, th);
                                    throw new LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (LoadingException e5) {
                                e = e5;
                                Log.w("DynamiteModule", "Failed to load remote module: " + e.getMessage());
                                i = selectionResultSelectModule.localVersion;
                                if (i != 0 || policy.selectModule(context, moduleId, new zzo(i, 0)).selection != -1) {
                                    throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                                }
                                DynamiteModule dynamiteModuleZzc2 = zzc(applicationContext, moduleId);
                                if (jLongValue == 0) {
                                    zzh.remove();
                                } else {
                                    zzh.set(Long.valueOf(jLongValue));
                                }
                                Cursor cursor4 = zznVar4.zza;
                                if (cursor4 != null) {
                                    cursor4.close();
                                }
                                zzg.set(zznVar3);
                                return dynamiteModuleZzc2;
                            }
                        } catch (LoadingException e6) {
                            e = e6;
                            Log.w("DynamiteModule", "Failed to load remote module: " + e.getMessage());
                            i = selectionResultSelectModule.localVersion;
                            if (i != 0) {
                            }
                            throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                        }
                    }
                } else if (selectionResultSelectModule.localVersion != 0) {
                    i3 = -1;
                    if (i3 == 1) {
                    }
                    if (i3 == -1) {
                        DynamiteModule dynamiteModuleZzc3 = zzc(applicationContext, moduleId);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(Long.valueOf(jLongValue));
                        }
                        cursor2 = zznVar4.zza;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(zznVar3);
                        return dynamiteModuleZzc3;
                    }
                    if (i3 == 1) {
                        throw new LoadingException("VersionPolicy returned invalid code:" + i3, null);
                    }
                    i2 = selectionResultSelectModule.remoteVersion;
                    synchronized (DynamiteModule.class) {
                        if (zzf(context)) {
                            throw new LoadingException("Remote loading disabled", null);
                        }
                        bool = zzb;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            Log.i("DynamiteModule", "Selected remote version of " + moduleId + ", version >= " + i2);
                            synchronized (DynamiteModule.class) {
                                zzrVar = zzl;
                                if (zzrVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                zznVar2 = (zzn) threadLocal.get();
                                if (zznVar2 != null) {
                                }
                                throw new LoadingException("No result cursor", null);
                            }
                        }
                        Log.i("DynamiteModule", "Selected remote version of " + moduleId + ", version >= " + i2);
                        zzqVarZzg = zzg(context);
                        if (zzqVarZzg != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        iZze = zzqVarZzg.zze();
                        if (iZze >= 3) {
                            zznVar = (zzn) threadLocal.get();
                            if (zznVar != null) {
                                throw new LoadingException("No cached result cursor holder", null);
                            }
                            iObjectWrapperZzh = zzqVarZzg.zzi(ObjectWrapper.wrap(context), moduleId, i2, ObjectWrapper.wrap(zznVar.zza));
                        } else if (iZze == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            iObjectWrapperZzh = zzqVarZzg.zzj(ObjectWrapper.wrap(context), moduleId, i2);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            iObjectWrapperZzh = zzqVarZzg.zzh(ObjectWrapper.wrap(context), moduleId, i2);
                        }
                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZzh);
                        if (objUnwrap != null) {
                            throw new LoadingException("Failed to load remote module.", null);
                        }
                        dynamiteModule = new DynamiteModule((Context) objUnwrap);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(Long.valueOf(jLongValue));
                        }
                        cursor = zznVar4.zza;
                        if (cursor != null) {
                            cursor.close();
                        }
                        threadLocal.set(zznVar3);
                        return dynamiteModule;
                    }
                }
            }
            throw new LoadingException("No acceptable module " + moduleId + " found. Local version is " + selectionResultSelectModule.localVersion + " and remote version is " + selectionResultSelectModule.remoteVersion + ".", null);
        } catch (Throwable th9) {
            if (jLongValue == 0) {
                zzh.remove();
            } else {
                zzh.set(Long.valueOf(jLongValue));
            }
            Cursor cursor5 = zznVar4.zza;
            if (cursor5 != null) {
                cursor5.close();
            }
            zzg.set(zznVar3);
            throw th9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01c6 A[Catch: all -> 0x01cd, TryCatch #7 {all -> 0x01cd, blocks: (B:3:0x0002, B:64:0x00df, B:66:0x00e5, B:71:0x0106, B:93:0x015f, B:97:0x016e, B:121:0x01c6, B:122:0x01c9, B:114:0x01bc, B:69:0x00eb, B:125:0x01cc, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00dc, B:21:0x0048, B:43:0x009c, B:46:0x009f, B:55:0x00ba, B:63:0x00de, B:61:0x00c0), top: B:136:0x0002, inners: #5, #13 }] */
    /* JADX WARN: Code duplicated, block: B:146:? A[Catch: all -> 0x01cd, SYNTHETIC, TRY_LEAVE, TryCatch #7 {all -> 0x01cd, blocks: (B:3:0x0002, B:64:0x00df, B:66:0x00e5, B:71:0x0106, B:93:0x015f, B:97:0x016e, B:121:0x01c6, B:122:0x01c9, B:114:0x01bc, B:69:0x00eb, B:125:0x01cc, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00dc, B:21:0x0048, B:43:0x009c, B:46:0x009f, B:55:0x00ba, B:63:0x00de, B:61:0x00c0), top: B:136:0x0002, inners: #5, #13 }] */
    public static int zza(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = zzb;
                Cursor cursor2 = null;
                int iZzf = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        zzd(classLoader);
                                    } catch (LoadingException e2) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!zzf(context)) {
                                        return 0;
                                    }
                                    if (zzd || Boolean.TRUE.equals(null)) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        try {
                                            int iZzb = zzb(context, str, z, true);
                                            String str2 = zzc;
                                            if (str2 != null && !str2.isEmpty()) {
                                                ClassLoader classLoaderZza = zzb.zza();
                                                if (classLoaderZza == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        String str3 = zzc;
                                                        Preconditions.checkNotNull(str3);
                                                        classLoaderZza = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                    } else {
                                                        String str4 = zzc;
                                                        Preconditions.checkNotNull(str4);
                                                        classLoaderZza = new zzc(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                zzd(classLoaderZza);
                                                declaredField.set(null, classLoaderZza);
                                                zzb = Boolean.TRUE;
                                                return iZzb;
                                            }
                                            return iZzb;
                                        } catch (LoadingException e3) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        }
                                    }
                                }
                                zzb = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e4) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e4.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return zzb(context, str, z, false);
                    } catch (LoadingException e5) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e5.getMessage());
                        return 0;
                    }
                }
                zzq zzqVarZzg = zzg(context);
                if (zzqVarZzg != null) {
                    try {
                        int iZze = zzqVarZzg.zze();
                        if (iZze >= 3) {
                            zzn zznVar = (zzn) zzg.get();
                            if (zznVar == null || (cursor = zznVar.zza) == null) {
                                Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzqVarZzg.zzk(ObjectWrapper.wrap(context), str, z, ((Long) zzh.get()).longValue()));
                                if (cursor3 != null) {
                                    try {
                                        if (cursor3.moveToFirst()) {
                                            int i = cursor3.getInt(0);
                                            cursor2 = (i <= 0 || !zze(cursor3)) ? cursor3 : null;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            iZzf = i;
                                        }
                                    } catch (RemoteException e6) {
                                        e = e6;
                                        cursor2 = cursor3;
                                        try {
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (cursor2 != null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor2 = cursor3;
                                        if (cursor2 != null) {
                                            throw th;
                                        }
                                        cursor2.close();
                                        throw th;
                                    }
                                }
                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                if (cursor3 != null) {
                                    cursor3.close();
                                }
                            } else {
                                iZzf = cursor.getInt(0);
                            }
                        } else if (iZze == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            iZzf = zzqVarZzg.zzg(ObjectWrapper.wrap(context), str, z);
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            iZzf = zzqVarZzg.zzf(ObjectWrapper.wrap(context), str, z);
                        }
                    } catch (RemoteException e7) {
                        e = e7;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                return iZzf;
            }
        } catch (Throwable th6) {
            CrashUtils.addDynamiteErrorToDropBox(context, th6);
            throw th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e8  */
    /* JADX WARN: Multi-variable type inference failed */
    private static int zzb(Context context, String str, boolean z, boolean z2) throws Throwable {
        Throwable th;
        Exception e;
        Cursor cursorQuery;
        Cursor cursor = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            boolean z3 = true;
            cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) zzh.get()).longValue())).build(), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        boolean z4 = false;
                        int i = cursorQuery.getInt(0);
                        if (i > 0) {
                            synchronized (DynamiteModule.class) {
                                zzc = cursorQuery.getString(2);
                                int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                if (columnIndex >= 0) {
                                    zze = cursorQuery.getInt(columnIndex);
                                }
                                int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader2");
                                if (columnIndex2 >= 0) {
                                    if (cursorQuery.getInt(columnIndex2) == 0) {
                                        z3 = false;
                                    }
                                    zzd = z3;
                                    z4 = z3;
                                }
                            }
                            if (zze(cursorQuery)) {
                                cursorQuery = null;
                            }
                        }
                        if (!z2 || !z4) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i;
                        }
                        try {
                            throw new LoadingException("forcing fallback to container DynamiteLoader impl", objArr2 == true ? 1 : 0);
                        } catch (Exception e2) {
                            e = e2;
                            try {
                                if (e instanceof LoadingException) {
                                    throw e;
                                }
                                throw new LoadingException("V2 version check failed: " + e.getMessage(), e, objArr == true ? 1 : 0);
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = cursorQuery;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            cursor = cursorQuery;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (Throwable th4) {
                    th = th4;
                    cursor = cursorQuery;
                }
            }
            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
            throw new LoadingException("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
        } catch (Exception e4) {
            e = e4;
            cursorQuery = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static DynamiteModule zzc(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzd(ClassLoader classLoader) throws LoadingException {
        zzr zzrVar;
        zzp zzpVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                zzrVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzrVar = iInterfaceQueryLocalInterface instanceof zzr ? (zzr) iInterfaceQueryLocalInterface : new zzr(iBinder);
            }
            zzl = zzrVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new LoadingException("Failed to instantiate dynamite loader", e, zzpVar);
        }
    }

    private static boolean zze(Cursor cursor) {
        zzn zznVar = (zzn) zzg.get();
        if (zznVar == null || zznVar.zza != null) {
            return false;
        }
        zznVar.zza = cursor;
        return true;
    }

    private static boolean zzf(Context context) {
        if (Boolean.TRUE.equals(null) || Boolean.TRUE.equals(zzf)) {
            return true;
        }
        boolean zBooleanValue = false;
        if (zzf == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                zBooleanValue = true;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            zzf = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue && providerInfoResolveContentProvider.applicationInfo != null && (providerInfoResolveContentProvider.applicationInfo.flags & TsExtractor.TS_STREAM_TYPE_AC3) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zzd = true;
            }
        }
        if (!zBooleanValue) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return zBooleanValue;
    }

    private static zzq zzg(Context context) {
        zzq zzqVar;
        synchronized (DynamiteModule.class) {
            zzq zzqVar2 = zzk;
            if (zzqVar2 != null) {
                return zzqVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzqVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
                }
                if (zzqVar != null) {
                    zzk = zzqVar;
                    return zzqVar;
                }
            } catch (Exception e) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e.getMessage());
            }
            return null;
        }
    }

    @ResultIgnorabilityUnspecified
    public Context getModuleContext() {
        return this.zzj;
    }

    public IBinder instantiate(String className) throws LoadingException {
        try {
            return (IBinder) this.zzj.getClassLoader().loadClass(className).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(className)), e, null);
        }
    }
}
