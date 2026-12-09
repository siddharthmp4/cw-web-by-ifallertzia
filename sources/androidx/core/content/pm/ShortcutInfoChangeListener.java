package androidx.core.content.pm;

import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  classes.dex
  classes2.dex
 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutInfoChangeListener {
    public void onShortcutAdded(List<ShortcutInfoCompat> shortcuts) {
    }

    public void onShortcutUpdated(List<ShortcutInfoCompat> shortcuts) {
    }

    public void onShortcutRemoved(List<String> shortcutIds) {
    }

    public void onAllShortcutsRemoved() {
    }

    public void onShortcutUsageReported(List<String> shortcutIds) {
    }
}
