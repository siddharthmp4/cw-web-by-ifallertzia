###### Class androidx.media3.ui.TimeBar (androidx.media3.ui.TimeBar)
.class public interface abstract Landroidx/media3/ui/TimeBar;
.super Ljava/lang/Object;
.source "TimeBar.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/ui/TimeBar$OnScrubListener;
    }
.end annotation


# virtual methods
.method public abstract addListener(Landroidx/media3/ui/TimeBar$OnScrubListener;)V
.end method

.method public abstract getPreferredUpdateDelay()J
.end method

.method public abstract removeListener(Landroidx/media3/ui/TimeBar$OnScrubListener;)V
.end method

.method public abstract setAdGroupTimesMs([J[ZI)V
.end method

.method public abstract setBufferedPosition(J)V
.end method

.method public abstract setDuration(J)V
.end method

.method public abstract setEnabled(Z)V
.end method

.method public abstract setKeyCountIncrement(I)V
.end method

.method public abstract setKeyTimeIncrement(J)V
.end method

.method public abstract setPosition(J)V
.end method

###### Class androidx.media3.ui.TimeBar.OnScrubListener (androidx.media3.ui.TimeBar$OnScrubListener)
.class public interface abstract Landroidx/media3/ui/TimeBar$OnScrubListener;
.super Ljava/lang/Object;
.source "TimeBar.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/ui/TimeBar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnScrubListener"
.end annotation


# virtual methods
.method public abstract onScrubMove(Landroidx/media3/ui/TimeBar;J)V
.end method

.method public abstract onScrubStart(Landroidx/media3/ui/TimeBar;J)V
.end method

.method public abstract onScrubStop(Landroidx/media3/ui/TimeBar;JZ)V
.end method
