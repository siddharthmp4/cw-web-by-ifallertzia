###### Class androidx.media.AudioAttributesImpl (androidx.media.AudioAttributesImpl)
.class public interface abstract Landroidx/media/AudioAttributesImpl;
.super Ljava/lang/Object;
.source "AudioAttributesImpl.java"

# interfaces
.implements Landroidx/versionedparcelable/VersionedParcelable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media/AudioAttributesImpl$Builder;
    }
.end annotation


# virtual methods
.method public abstract getAudioAttributes()Ljava/lang/Object;
.end method

.method public abstract getContentType()I
.end method

.method public abstract getFlags()I
.end method

.method public abstract getLegacyStreamType()I
.end method

.method public abstract getRawLegacyStreamType()I
.end method

.method public abstract getUsage()I
.end method

.method public abstract getVolumeControlStream()I
.end method

###### Class androidx.media.AudioAttributesImpl.Builder (androidx.media.AudioAttributesImpl$Builder)
.class public interface abstract Landroidx/media/AudioAttributesImpl$Builder;
.super Ljava/lang/Object;
.source "AudioAttributesImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media/AudioAttributesImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Builder"
.end annotation


# virtual methods
.method public abstract build()Landroidx/media/AudioAttributesImpl;
.end method

.method public abstract setContentType(I)Landroidx/media/AudioAttributesImpl$Builder;
.end method

.method public abstract setFlags(I)Landroidx/media/AudioAttributesImpl$Builder;
.end method

.method public abstract setLegacyStreamType(I)Landroidx/media/AudioAttributesImpl$Builder;
.end method

.method public abstract setUsage(I)Landroidx/media/AudioAttributesImpl$Builder;
.end method
