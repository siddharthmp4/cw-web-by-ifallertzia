package qgrapx;

import android.content.Context;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: renamed from: qgrapx.ۦۙۢ, reason: contains not printable characters */
/* JADX INFO: compiled from: FileUtil.java */
/* JADX INFO: loaded from: classes9.dex */
public class C0104 {
    /* JADX INFO: renamed from: ۦۖۨ, reason: contains not printable characters */
    private static void m2246(String str) {
        int iLastIndexOf = str.lastIndexOf(File.separator);
        if (iLastIndexOf > 0) {
            m2245(str.substring(0, iLastIndexOf));
        }
        File file = new File(str);
        try {
            if (file.exists()) {
                return;
            }
            file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static void m2249(String str, String str2) throws Throwable {
        m2246(str);
        FileWriter fileWriter = null;
        try {
            try {
                try {
                    FileWriter fileWriter2 = new FileWriter(new File(str), false);
                    try {
                        fileWriter2.write(str2);
                        fileWriter2.flush();
                        fileWriter2.close();
                    } catch (IOException e) {
                        e = e;
                        fileWriter = fileWriter2;
                        e.printStackTrace();
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ۦۖ۬, reason: contains not printable characters */
    public static boolean m2247(String str) {
        return new File(str).exists();
    }

    /* JADX INFO: renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m2245(String str) {
        if (m2247(str)) {
            return;
        }
        new File(str).mkdirs();
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static String m2248(Context context) {
        return context.getExternalFilesDir(null).getAbsolutePath();
    }
}
