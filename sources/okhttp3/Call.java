package okhttp3;

import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes2.dex
 */
/* JADX INFO: loaded from: classes.dex */
public interface Call extends Cloneable {

    /* JADX WARN: Classes with same name are omitted, all sources:
      classes.dex
      classes2.dex
     */
    public interface Factory {
        Call newCall(Request request);
    }

    void cancel();

    Call clone();

    void enqueue(Callback callback);

    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    Request request();
}
