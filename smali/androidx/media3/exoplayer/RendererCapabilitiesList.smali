###### Class androidx.media3.exoplayer.RendererCapabilitiesList (androidx.media3.exoplayer.RendererCapabilitiesList)
.class public interface abstract Landroidx/media3/exoplayer/RendererCapabilitiesList;
.super Ljava/lang/Object;
.source "RendererCapabilitiesList.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/RendererCapabilitiesList$Factory;
    }
.end annotation


# virtual methods
.method public abstract getRendererCapabilities()[Landroidx/media3/exoplayer/RendererCapabilities;
.end method

.method public abstract release()V
.end method

.method public abstract size()I
.end method

###### Class androidx.media3.exoplayer.RendererCapabilitiesList.Factory (androidx.media3.exoplayer.RendererCapabilitiesList$Factory)
.class public interface abstract Landroidx/media3/exoplayer/RendererCapabilitiesList$Factory;
.super Ljava/lang/Object;
.source "RendererCapabilitiesList.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/RendererCapabilitiesList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Factory"
.end annotation


# virtual methods
.method public abstract createRendererCapabilitiesList()Landroidx/media3/exoplayer/RendererCapabilitiesList;
.end method
