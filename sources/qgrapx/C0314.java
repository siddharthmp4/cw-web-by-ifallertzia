package qgrapx;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: qgrapx.ۦۧۤ, reason: contains not printable characters */
/* JADX INFO: compiled from: SketchLogger.java */
/* JADX INFO: loaded from: classes9.dex */
class C0314 extends Thread {
    C0314() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        C0320.f1073 = true;
        try {
            Runtime.getRuntime().exec(C0343.m2530("OTshTlkhdGtO"));
            Throwable th = null;
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(C0343.m2530("OTshTlkh")).getInputStream()));
                try {
                    String line = bufferedReader.readLine();
                    do {
                        C0320.m2497(line);
                        if (!C0320.f1073) {
                            break;
                        } else {
                            line = bufferedReader.readLine();
                        }
                    } while (line != null);
                    if (C0320.f1073) {
                        C0320.m2497(C0343.m2530("GTshSl0ndCFCTHU/L0FUMDBoDWowJzJMSiE9KEoW"));
                        C0320.m2499();
                    } else {
                        C0320.m2497(C0343.m2530("GTshSl0ndDVZVyUkI0kW"));
                    }
                } finally {
                    bufferedReader.close();
                }
            } catch (Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                if (null != th2) {
                    th.addSuppressed(th2);
                }
                throw null;
            }
        } catch (Exception e) {
            C0320.m2497(e.toString());
        }
    }
}
