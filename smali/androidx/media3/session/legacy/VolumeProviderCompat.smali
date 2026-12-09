###### Class androidx.media3.session.legacy.VolumeProviderCompat (androidx.media3.session.legacy.VolumeProviderCompat)
.class public abstract Landroidx/media3/session/legacy/VolumeProviderCompat;
.super Ljava/lang/Object;
.source "VolumeProviderCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/session/legacy/VolumeProviderCompat$Api21Impl;,
        Landroidx/media3/session/legacy/VolumeProviderCompat$Callback;,
        Landroidx/media3/session/legacy/VolumeProviderCompat$ControlType;
    }
.end annotation


# static fields
.field public static final VOLUME_CONTROL_ABSOLUTE:I = 0x2

.field public static final VOLUME_CONTROL_FIXED:I = 0x0

.field public static final VOLUME_CONTROL_RELATIVE:I = 0x1


# instance fields
.field private mCallback:Landroidx/media3/session/legacy/VolumeProviderCompat$Callback;

.field private final mControlId:Ljava/lang/String;

.field private final mControlType:I

.field private mCurrentVolume:I

.field private final mMaxVolume:I

.field private mVolumeProviderFwk:Landroid/media/VolumeProvider;


# direct methods
.method public constructor <init>(III)V
    .registers 5

    const/4 v0, 0x0

    .line 77
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/media3/session/legacy/VolumeProviderCompat;-><init>(IIILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(IIILjava/lang/String;)V
    .registers 5

    .line 93
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mControlType:I

    iput p2, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mMaxVolume:I

    iput p3, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mCurrentVolume:I

    iput-object p4, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mControlId:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final getCurrentVolume()I
    .registers 2

    iget v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mCurrentVolume:I

    return v0
.end method

.method public final getMaxVolume()I
    .registers 2

    iget v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mMaxVolume:I

    return v0
.end method

.method public final getVolumeControl()I
    .registers 2

    iget v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mControlType:I

    return v0
.end method

.method public final getVolumeControlId()Ljava/lang/String;
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mControlId:Ljava/lang/String;

    return-object v0
.end method

.method public getVolumeProvider()Ljava/lang/Object;
    .registers 9

    iget-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mVolumeProviderFwk:Landroid/media/VolumeProvider;

    if-nez v0, :cond_29

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_1c

    .line 189
    new-instance v0, Landroidx/media3/session/legacy/VolumeProviderCompat$1;

    iget v4, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mControlType:I

    iget v5, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mMaxVolume:I

    iget v6, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mCurrentVolume:I

    iget-object v7, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mControlId:Ljava/lang/String;

    move-object v2, v0

    move-object v3, p0

    invoke-direct/range {v2 .. v7}, Landroidx/media3/session/legacy/VolumeProviderCompat$1;-><init>(Landroidx/media3/session/legacy/VolumeProviderCompat;IIILjava/lang/String;)V

    iput-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mVolumeProviderFwk:Landroid/media/VolumeProvider;

    goto :goto_29

    .line 202
    :cond_1c
    new-instance v0, Landroidx/media3/session/legacy/VolumeProviderCompat$2;

    iget v1, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mControlType:I

    iget v2, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mMaxVolume:I

    iget v3, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mCurrentVolume:I

    invoke-direct {v0, p0, v1, v2, v3}, Landroidx/media3/session/legacy/VolumeProviderCompat$2;-><init>(Landroidx/media3/session/legacy/VolumeProviderCompat;III)V

    iput-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mVolumeProviderFwk:Landroid/media/VolumeProvider;

    :cond_29
    :goto_29
    iget-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mVolumeProviderFwk:Landroid/media/VolumeProvider;

    return-object v0
.end method

.method public onAdjustVolume(I)V
    .registers 2

    return-void
.end method

.method public onSetVolumeTo(I)V
    .registers 2

    return-void
.end method

.method public setCallback(Landroidx/media3/session/legacy/VolumeProviderCompat$Callback;)V
    .registers 2

    iput-object p1, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mCallback:Landroidx/media3/session/legacy/VolumeProviderCompat$Callback;

    return-void
.end method

.method public final setCurrentVolume(I)V
    .registers 3

    iput p1, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mCurrentVolume:I

    .line 136
    invoke-virtual {p0}, Landroidx/media3/session/legacy/VolumeProviderCompat;->getVolumeProvider()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/VolumeProvider;

    .line 137
    invoke-static {v0, p1}, Landroidx/media3/session/legacy/VolumeProviderCompat$Api21Impl;->setCurrentVolume(Landroid/media/VolumeProvider;I)V

    iget-object p1, p0, Landroidx/media3/session/legacy/VolumeProviderCompat;->mCallback:Landroidx/media3/session/legacy/VolumeProviderCompat$Callback;

    if-eqz p1, :cond_12

    .line 140
    invoke-virtual {p1, p0}, Landroidx/media3/session/legacy/VolumeProviderCompat$Callback;->onVolumeChanged(Landroidx/media3/session/legacy/VolumeProviderCompat;)V

    :cond_12
    return-void
.end method

###### Class androidx.media3.session.legacy.VolumeProviderCompat.AnonymousClass1 (androidx.media3.session.legacy.VolumeProviderCompat$1)
.class Landroidx/media3/session/legacy/VolumeProviderCompat$1;
.super Landroid/media/VolumeProvider;
.source "VolumeProviderCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/session/legacy/VolumeProviderCompat;->getVolumeProvider()Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;


# direct methods
.method constructor <init>(Landroidx/media3/session/legacy/VolumeProviderCompat;IIILjava/lang/String;)V
    .registers 6

    iput-object p1, p0, Landroidx/media3/session/legacy/VolumeProviderCompat$1;->this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;

    .line 190
    invoke-direct {p0, p2, p3, p4, p5}, Landroid/media/VolumeProvider;-><init>(IIILjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public onAdjustVolume(I)V
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat$1;->this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;

    .line 198
    invoke-virtual {v0, p1}, Landroidx/media3/session/legacy/VolumeProviderCompat;->onAdjustVolume(I)V

    return-void
.end method

.method public onSetVolumeTo(I)V
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat$1;->this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;

    .line 193
    invoke-virtual {v0, p1}, Landroidx/media3/session/legacy/VolumeProviderCompat;->onSetVolumeTo(I)V

    return-void
.end method

###### Class androidx.media3.session.legacy.VolumeProviderCompat.AnonymousClass2 (androidx.media3.session.legacy.VolumeProviderCompat$2)
.class Landroidx/media3/session/legacy/VolumeProviderCompat$2;
.super Landroid/media/VolumeProvider;
.source "VolumeProviderCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/session/legacy/VolumeProviderCompat;->getVolumeProvider()Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;


# direct methods
.method constructor <init>(Landroidx/media3/session/legacy/VolumeProviderCompat;III)V
    .registers 5

    iput-object p1, p0, Landroidx/media3/session/legacy/VolumeProviderCompat$2;->this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;

    .line 203
    invoke-direct {p0, p2, p3, p4}, Landroid/media/VolumeProvider;-><init>(III)V

    return-void
.end method


# virtual methods
.method public onAdjustVolume(I)V
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat$2;->this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;

    .line 211
    invoke-virtual {v0, p1}, Landroidx/media3/session/legacy/VolumeProviderCompat;->onAdjustVolume(I)V

    return-void
.end method

.method public onSetVolumeTo(I)V
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/VolumeProviderCompat$2;->this$0:Landroidx/media3/session/legacy/VolumeProviderCompat;

    .line 206
    invoke-virtual {v0, p1}, Landroidx/media3/session/legacy/VolumeProviderCompat;->onSetVolumeTo(I)V

    return-void
.end method

###### Class androidx.media3.session.legacy.VolumeProviderCompat.Api21Impl (androidx.media3.session.legacy.VolumeProviderCompat$Api21Impl)
.class Landroidx/media3/session/legacy/VolumeProviderCompat$Api21Impl;
.super Ljava/lang/Object;
.source "VolumeProviderCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/VolumeProviderCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Api21Impl"
.end annotation


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 226
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static setCurrentVolume(Landroid/media/VolumeProvider;I)V
    .registers 2

    .line 230
    invoke-virtual {p0, p1}, Landroid/media/VolumeProvider;->setCurrentVolume(I)V

    return-void
.end method

###### Class androidx.media3.session.legacy.VolumeProviderCompat.Callback (androidx.media3.session.legacy.VolumeProviderCompat$Callback)
.class public abstract Landroidx/media3/session/legacy/VolumeProviderCompat$Callback;
.super Ljava/lang/Object;
.source "VolumeProviderCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/VolumeProviderCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Callback"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 220
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract onVolumeChanged(Landroidx/media3/session/legacy/VolumeProviderCompat;)V
.end method

###### Class androidx.media3.session.legacy.VolumeProviderCompat.ControlType (androidx.media3.session.legacy.VolumeProviderCompat$ControlType)
.class public interface abstract annotation Landroidx/media3/session/legacy/VolumeProviderCompat$ControlType;
.super Ljava/lang/Object;
.source "VolumeProviderCompat.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/VolumeProviderCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "ControlType"
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation
