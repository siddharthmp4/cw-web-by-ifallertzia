###### Class androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl (androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl)
.class public interface abstract Landroidx/media3/exoplayer/source/preload/TargetPreloadStatusControl;
.super Ljava/lang/Object;
.source "TargetPreloadStatusControl.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/preload/TargetPreloadStatusControl$PreloadStatus;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# virtual methods
.method public abstract getTargetPreloadStatus(Ljava/lang/Object;)Landroidx/media3/exoplayer/source/preload/TargetPreloadStatusControl$PreloadStatus;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Landroidx/media3/exoplayer/source/preload/TargetPreloadStatusControl$PreloadStatus;"
        }
    .end annotation
.end method

###### Class androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl.PreloadStatus (androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl$PreloadStatus)
.class public interface abstract Landroidx/media3/exoplayer/source/preload/TargetPreloadStatusControl$PreloadStatus;
.super Ljava/lang/Object;
.source "TargetPreloadStatusControl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/TargetPreloadStatusControl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "PreloadStatus"
.end annotation


# virtual methods
.method public abstract getStage()I
.end method

.method public abstract getValue()J
.end method
