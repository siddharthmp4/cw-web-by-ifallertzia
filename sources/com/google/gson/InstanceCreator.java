package com.google.gson;

import java.lang.reflect.Type;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes3.dex
 */
/* JADX INFO: loaded from: classes.dex */
public interface InstanceCreator<T> {
    T createInstance(Type type);
}
