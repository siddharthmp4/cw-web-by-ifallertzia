package com.google.common.collect;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
final class Count implements Serializable {
    private int value;

    public void add(int delta) {
        this.value += delta;
    }

    public int addAndGet(int delta) {
        int i = this.value + delta;
        this.value = i;
        return i;
    }

    public int get() {
        return this.value;
    }

    public int getAndSet(int newValue) {
        int i = this.value;
        this.value = newValue;
        return i;
    }

    public int hashCode() {
        return this.value;
    }

    public void set(int newValue) {
        this.value = newValue;
    }

    Count(int value) {
        this.value = value;
    }

    public boolean equals(@CheckForNull Object obj) {
        return (obj instanceof Count) && ((Count) obj).value == this.value;
    }

    public String toString() {
        return Integer.toString(this.value);
    }
}
