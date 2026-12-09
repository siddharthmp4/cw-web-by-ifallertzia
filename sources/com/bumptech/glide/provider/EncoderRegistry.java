package com.bumptech.glide.provider;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EncoderRegistry {
    private final List<Entry<?>> encoders = new ArrayList();

    @Nullable
    public synchronized <T> Encoder<T> getEncoder(@NonNull Class<T> cls) {
        Encoder<T> encoder;
        Iterator<Entry<?>> it = this.encoders.iterator();
        while (true) {
            if (!it.hasNext()) {
                encoder = null;
                break;
            }
            Entry<?> next = it.next();
            if (next.handles(cls)) {
                encoder = (Encoder<T>) next.encoder;
                break;
            }
        }
        return encoder;
    }

    public synchronized <T> void append(@NonNull Class<T> dataClass, @NonNull Encoder<T> encoder) {
        this.encoders.add(new Entry<>(dataClass, encoder));
    }

    public synchronized <T> void prepend(@NonNull Class<T> dataClass, @NonNull Encoder<T> encoder) {
        this.encoders.add(0, new Entry<>(dataClass, encoder));
    }

    private static final class Entry<T> {
        private final Class<T> dataClass;
        final Encoder<T> encoder;

        Entry(@NonNull Class<T> dataClass, @NonNull Encoder<T> encoder) {
            this.dataClass = dataClass;
            this.encoder = encoder;
        }

        boolean handles(@NonNull Class<?> dataClass) {
            return this.dataClass.isAssignableFrom(dataClass);
        }
    }
}
