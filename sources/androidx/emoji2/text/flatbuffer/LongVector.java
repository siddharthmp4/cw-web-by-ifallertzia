package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes2.dex
 */
/* JADX INFO: loaded from: classes.dex */
public final class LongVector extends BaseVector {
    public LongVector __assign(int _vector, ByteBuffer _bb) {
        __reset(_vector, 8, _bb);
        return this;
    }

    public long get(int j) {
        return this.bb.getLong(__element(j));
    }
}
