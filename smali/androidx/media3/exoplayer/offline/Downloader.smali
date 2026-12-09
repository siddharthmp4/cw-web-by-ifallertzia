###### Class androidx.media3.exoplayer.offline.Downloader (androidx.media3.exoplayer.offline.Downloader)
.class public interface abstract Landroidx/media3/exoplayer/offline/Downloader;
.super Ljava/lang/Object;
.source "Downloader.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/offline/Downloader$ProgressListener;
    }
.end annotation


# virtual methods
.method public abstract cancel()V
.end method

.method public abstract download(Landroidx/media3/exoplayer/offline/Downloader$ProgressListener;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method

.method public abstract remove()V
.end method

###### Class androidx.media3.exoplayer.offline.Downloader.ProgressListener (androidx.media3.exoplayer.offline.Downloader$ProgressListener)
.class public interface abstract Landroidx/media3/exoplayer/offline/Downloader$ProgressListener;
.super Ljava/lang/Object;
.source "Downloader.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/offline/Downloader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "ProgressListener"
.end annotation


# virtual methods
.method public abstract onProgress(JJF)V
.end method
