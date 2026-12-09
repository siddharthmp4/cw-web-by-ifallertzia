package com.careerwillapp.ABhi;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.media3.ui.DefaultTimeBar;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import qgrapx.C0343;

/* JADX INFO: loaded from: classes6.dex */
class CustomDefaultTimeBar extends DefaultTimeBar {

    /* JADX INFO: renamed from: ۦۛۡ, reason: contains not printable characters */
    private boolean f68;

    /* JADX INFO: renamed from: ۦۛۢ, reason: contains not printable characters */
    private int f69;

    /* JADX INFO: renamed from: ۦۛۤ, reason: contains not printable characters */
    Rect f70;

    public CustomDefaultTimeBar(Context context) {
        this(context, null);
    }

    public CustomDefaultTimeBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomDefaultTimeBar(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public CustomDefaultTimeBar(Context context, @Nullable AttributeSet attributeSet, int i, @Nullable AttributeSet attributeSet2) {
        this(context, attributeSet, i, attributeSet2, 0);
    }

    public CustomDefaultTimeBar(Context context, @Nullable AttributeSet attributeSet, int i, @Nullable AttributeSet attributeSet2, int i2) {
        super(context, attributeSet, i, attributeSet2, i2);
        try {
            Field declaredField = DefaultTimeBar.class.getDeclaredField(C0343.m2530("Jjc0WFo3MTRvWSc="));
            declaredField.setAccessible(true);
            this.f70 = (Rect) declaredField.get(this);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.media3.ui.DefaultTimeBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.f70 != null) {
            this.f68 = false;
            this.f69 = (int) motionEvent.getX();
            if (Math.abs(this.f70.right - this.f69) > CustomPlayerView.m388(24)) {
                return true;
            }
            this.f68 = true;
        }
        if (!this.f68 && motionEvent.getAction() == 2 && this.f70 != null) {
            if (Math.abs(((int) motionEvent.getX()) - this.f69) <= CustomPlayerView.m388(6)) {
                return true;
            }
            this.f68 = true;
            try {
                Method declaredMethod = DefaultTimeBar.class.getDeclaredMethod(C0343.m2530("JiAnX0wGNzRYWjc9KEo="), Long.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this, 0L);
            } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
