package com.careerwillapp.ABhi;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.media3.ui.PlayerView;

/* JADX INFO: loaded from: classes6.dex */
public class CustomPlayerView extends PlayerView {
    private int trackHeight;

    public CustomPlayerView(Context context) {
        this(context, null);
    }

    public CustomPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.trackHeight = 0;
        setControllerAutoShow(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: ۦۢۥ, reason: contains not printable characters */
    public static int m388(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    public int getTrackHeight() {
        return this.trackHeight;
    }

    private void setTrackImageViewIcon(int i) {
        ImageButton imageButton = (ImageButton) findViewById(R.id.exo_track);
        if (i > 480) {
            imageButton.setImageResource(R.drawable.menu_quality_hd);
        } else {
            imageButton.setImageResource(R.drawable.menu_quality_sd);
        }
    }
}
