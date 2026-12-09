###### Class androidx.media3.session.legacy.AudioAttributesCompat (androidx.media3.session.legacy.AudioAttributesCompat)
.class public Landroidx/media3/session/legacy/AudioAttributesCompat;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;,
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;,
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;,
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioManagerHidden;,
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;,
        Landroidx/media3/session/legacy/AudioAttributesCompat$AttributeContentType;,
        Landroidx/media3/session/legacy/AudioAttributesCompat$AttributeUsage;,
        Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;
    }
.end annotation


# static fields
.field public static final CONTENT_TYPE_MOVIE:I = 0x3

.field public static final CONTENT_TYPE_MUSIC:I = 0x2

.field public static final CONTENT_TYPE_SONIFICATION:I = 0x4

.field public static final CONTENT_TYPE_SPEECH:I = 0x1

.field public static final CONTENT_TYPE_UNKNOWN:I = 0x0

.field static final FLAG_ALL:I = 0x3ff

.field static final FLAG_ALL_PUBLIC:I = 0x111

.field public static final FLAG_AUDIBILITY_ENFORCED:I = 0x1

.field static final FLAG_BEACON:I = 0x8

.field static final FLAG_BYPASS_INTERRUPTION_POLICY:I = 0x40

.field static final FLAG_BYPASS_MUTE:I = 0x80

.field static final FLAG_DEEP_BUFFER:I = 0x200

.field public static final FLAG_HW_AV_SYNC:I = 0x10

.field static final FLAG_HW_HOTWORD:I = 0x20

.field static final FLAG_LOW_LATENCY:I = 0x100

.field static final FLAG_SCO:I = 0x4

.field static final FLAG_SECURE:I = 0x2

.field static final INVALID_STREAM_TYPE:I = -0x1

.field private static final SDK_USAGES:[I

.field private static final SUPPRESSIBLE_CALL:I = 0x2

.field private static final SUPPRESSIBLE_NOTIFICATION:I = 0x1

.field private static final SUPPRESSIBLE_USAGES:Landroid/util/SparseIntArray;

.field static final TAG:Ljava/lang/String; = "AudioAttributesCompat"

.field public static final USAGE_ALARM:I = 0x4

.field public static final USAGE_ASSISTANCE_ACCESSIBILITY:I = 0xb

.field public static final USAGE_ASSISTANCE_NAVIGATION_GUIDANCE:I = 0xc

.field public static final USAGE_ASSISTANCE_SONIFICATION:I = 0xd

.field public static final USAGE_ASSISTANT:I = 0x10

.field public static final USAGE_GAME:I = 0xe

.field public static final USAGE_MEDIA:I = 0x1

.field public static final USAGE_NOTIFICATION:I = 0x5

.field public static final USAGE_NOTIFICATION_COMMUNICATION_DELAYED:I = 0x9

.field public static final USAGE_NOTIFICATION_COMMUNICATION_INSTANT:I = 0x8

.field public static final USAGE_NOTIFICATION_COMMUNICATION_REQUEST:I = 0x7

.field public static final USAGE_NOTIFICATION_EVENT:I = 0xa

.field public static final USAGE_NOTIFICATION_RINGTONE:I = 0x6

.field public static final USAGE_UNKNOWN:I = 0x0

.field public static final USAGE_VIRTUAL_SOURCE:I = 0xf

.field public static final USAGE_VOICE_COMMUNICATION:I = 0x2

.field public static final USAGE_VOICE_COMMUNICATION_SIGNALLING:I = 0x3

.field static sForceLegacyBehavior:Z


# instance fields
.field public final mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;


# direct methods
.method static constructor <clinit>()V
    .registers 4

    .line 191
    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    sput-object v0, Landroidx/media3/session/legacy/AudioAttributesCompat;->SUPPRESSIBLE_USAGES:Landroid/util/SparseIntArray;

    const/4 v1, 0x5

    const/4 v2, 0x1

    .line 192
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    const/4 v1, 0x6

    const/4 v3, 0x2

    .line 193
    invoke-virtual {v0, v1, v3}, Landroid/util/SparseIntArray;->put(II)V

    const/4 v1, 0x7

    .line 194
    invoke-virtual {v0, v1, v3}, Landroid/util/SparseIntArray;->put(II)V

    const/16 v1, 0x8

    .line 195
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    const/16 v1, 0x9

    .line 196
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    const/16 v1, 0xa

    .line 197
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    const/16 v0, 0x10

    new-array v0, v0, [I

    fill-array-data v0, :array_2e

    sput-object v0, Landroidx/media3/session/legacy/AudioAttributesCompat;->SDK_USAGES:[I

    return-void

    :array_2e
    .array-data 4
        0x0
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0xe
        0x10
    .end array-data
.end method

.method constructor <init>(Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;)V
    .registers 2

    .line 254
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    return-void
.end method

.method public static setForceLegacyBehavior(Z)V
    .registers 1

    sput-boolean p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->sForceLegacyBehavior:Z

    return-void
.end method

.method static toVolumeStreamType(ZII)I
    .registers 6

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x1

    if-ne v0, v1, :cond_a

    if-eqz p0, :cond_8

    goto :goto_9

    :cond_8
    const/4 v1, 0x7

    :goto_9
    return v1

    :cond_a
    const/4 v0, 0x4

    and-int/2addr p1, v0

    const/4 v2, 0x0

    if-ne p1, v0, :cond_14

    if-eqz p0, :cond_12

    goto :goto_13

    :cond_12
    const/4 v2, 0x6

    :goto_13
    return v2

    :cond_14
    const/4 p1, 0x3

    packed-switch p2, :pswitch_data_44

    :pswitch_18
    if-nez p0, :cond_2b

    return p1

    :pswitch_1b
    return v1

    :pswitch_1c
    const/16 p0, 0xa

    return p0

    :pswitch_1f
    const/4 p0, 0x2

    return p0

    :pswitch_21
    const/4 p0, 0x5

    return p0

    :pswitch_23
    return v0

    :pswitch_24
    if-eqz p0, :cond_27

    goto :goto_29

    :cond_27
    const/16 v2, 0x8

    :goto_29
    :pswitch_29
    return v2

    :pswitch_2a
    return p1

    .line 603
    :cond_2b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Unknown usage value "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " in audio attributes"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_data_44
    .packed-switch 0x0
        :pswitch_2a
        :pswitch_2a
        :pswitch_29
        :pswitch_24
        :pswitch_23
        :pswitch_21
        :pswitch_1f
        :pswitch_21
        :pswitch_21
        :pswitch_21
        :pswitch_21
        :pswitch_1c
        :pswitch_2a
        :pswitch_1b
        :pswitch_2a
        :pswitch_18
        :pswitch_2a
    .end packed-switch
.end method

.method static usageToString(I)Ljava/lang/String;
    .registers 3

    packed-switch p0, :pswitch_data_42

    .line 536
    :pswitch_3
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "unknown usage "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_12
    const-string p0, "USAGE_ASSISTANT"

    return-object p0

    :pswitch_15
    const-string p0, "USAGE_GAME"

    return-object p0

    :pswitch_18
    const-string p0, "USAGE_ASSISTANCE_SONIFICATION"

    return-object p0

    :pswitch_1b
    const-string p0, "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE"

    return-object p0

    :pswitch_1e
    const-string p0, "USAGE_ASSISTANCE_ACCESSIBILITY"

    return-object p0

    :pswitch_21
    const-string p0, "USAGE_NOTIFICATION_EVENT"

    return-object p0

    :pswitch_24
    const-string p0, "USAGE_NOTIFICATION_COMMUNICATION_DELAYED"

    return-object p0

    :pswitch_27
    const-string p0, "USAGE_NOTIFICATION_COMMUNICATION_INSTANT"

    return-object p0

    :pswitch_2a
    const-string p0, "USAGE_NOTIFICATION_COMMUNICATION_REQUEST"

    return-object p0

    :pswitch_2d
    const-string p0, "USAGE_NOTIFICATION_RINGTONE"

    return-object p0

    :pswitch_30
    const-string p0, "USAGE_NOTIFICATION"

    return-object p0

    :pswitch_33
    const-string p0, "USAGE_ALARM"

    return-object p0

    :pswitch_36
    const-string p0, "USAGE_VOICE_COMMUNICATION_SIGNALLING"

    return-object p0

    :pswitch_39
    const-string p0, "USAGE_VOICE_COMMUNICATION"

    return-object p0

    :pswitch_3c
    const-string p0, "USAGE_MEDIA"

    return-object p0

    :pswitch_3f
    const-string p0, "USAGE_UNKNOWN"

    return-object p0

    :pswitch_data_42
    .packed-switch 0x0
        :pswitch_3f
        :pswitch_3c
        :pswitch_39
        :pswitch_36
        :pswitch_33
        :pswitch_30
        :pswitch_2d
        :pswitch_2a
        :pswitch_27
        :pswitch_24
        :pswitch_21
        :pswitch_1e
        :pswitch_1b
        :pswitch_18
        :pswitch_15
        :pswitch_3
        :pswitch_12
    .end packed-switch
.end method

.method public static wrap(Ljava/lang/Object;)Landroidx/media3/session/legacy/AudioAttributesCompat;
    .registers 3

    sget-boolean v0, Landroidx/media3/session/legacy/AudioAttributesCompat;->sForceLegacyBehavior:Z

    if-eqz v0, :cond_6

    const/4 p0, 0x0

    return-object p0

    .line 310
    :cond_6
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat;

    new-instance v1, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;

    check-cast p0, Landroid/media/AudioAttributes;

    invoke-direct {v1, p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;-><init>(Landroid/media/AudioAttributes;)V

    invoke-direct {v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat;-><init>(Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;)V

    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .registers 4

    .line 613
    instance-of v0, p1, Landroidx/media3/session/legacy/AudioAttributesCompat;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    .line 616
    :cond_6
    check-cast p1, Landroidx/media3/session/legacy/AudioAttributesCompat;

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    if-nez v0, :cond_12

    .line 618
    iget-object p1, p1, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    if-nez p1, :cond_11

    const/4 v1, 0x1

    :cond_11
    return v1

    .line 620
    :cond_12
    iget-object p1, p1, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public getContentType()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 325
    invoke-interface {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;->getContentType()I

    move-result v0

    return v0
.end method

.method public getFlags()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 343
    invoke-interface {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;->getFlags()I

    move-result v0

    return v0
.end method

.method public getLegacyStreamType()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 295
    invoke-interface {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;->getLegacyStreamType()I

    move-result v0

    return v0
.end method

.method getRawLegacyStreamType()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 555
    invoke-interface {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;->getRawLegacyStreamType()I

    move-result v0

    return v0
.end method

.method public getUsage()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 334
    invoke-interface {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;->getUsage()I

    move-result v0

    return v0
.end method

.method public getVolumeControlStream()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 272
    invoke-interface {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;->getVolumeControlStream()I

    move-result v0

    return v0
.end method

.method public hashCode()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 493
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 498
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public unwrap()Ljava/lang/Object;
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat;->mImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    .line 285
    invoke-interface {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;->getAudioAttributes()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AttributeContentType (androidx.media3.session.legacy.AudioAttributesCompat$AttributeContentType)
.class public interface abstract annotation Landroidx/media3/session/legacy/AudioAttributesCompat$AttributeContentType;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "AttributeContentType"
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AttributeUsage (androidx.media3.session.legacy.AudioAttributesCompat$AttributeUsage)
.class public interface abstract annotation Landroidx/media3/session/legacy/AudioAttributesCompat$AttributeUsage;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "AttributeUsage"
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImpl (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImpl)
.class public interface abstract Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "AudioAttributesImpl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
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

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImpl.Builder (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImpl$Builder)
.class public interface abstract Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Builder"
.end annotation


# virtual methods
.method public abstract build()Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;
.end method

.method public abstract setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
.end method

.method public abstract setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
.end method

.method public abstract setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
.end method

.method public abstract setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImplApi21 (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImplApi21)
.class public Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"

# interfaces
.implements Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AudioAttributesImplApi21"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
    }
.end annotation


# instance fields
.field public mAudioAttributes:Landroid/media/AudioAttributes;

.field public mLegacyStreamType:I


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 953
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mLegacyStreamType:I

    return-void
.end method

.method constructor <init>(Landroid/media/AudioAttributes;)V
    .registers 3

    const/4 v0, -0x1

    .line 956
    invoke-direct {p0, p1, v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;-><init>(Landroid/media/AudioAttributes;I)V

    return-void
.end method

.method constructor <init>(Landroid/media/AudioAttributes;I)V
    .registers 3

    .line 959
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    iput p2, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mLegacyStreamType:I

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .registers 3

    .line 1011
    instance-of v0, p1, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;

    if-nez v0, :cond_6

    const/4 p1, 0x0

    return p1

    .line 1014
    :cond_6
    check-cast p1, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    .line 1015
    iget-object p1, p1, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public getAudioAttributes()Ljava/lang/Object;
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    return-object v0
.end method

.method public getContentType()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    .line 991
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioAttributes;

    invoke-virtual {v0}, Landroid/media/AudioAttributes;->getContentType()I

    move-result v0

    return v0
.end method

.method public getFlags()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    .line 1001
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioAttributes;

    invoke-virtual {v0}, Landroid/media/AudioAttributes;->getFlags()I

    move-result v0

    return v0
.end method

.method public getLegacyStreamType()I
    .registers 4

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mLegacyStreamType:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_6

    return v0

    .line 981
    :cond_6
    invoke-virtual {p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->getFlags()I

    move-result v0

    invoke-virtual {p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->getUsage()I

    move-result v1

    const/4 v2, 0x0

    invoke-static {v2, v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->toVolumeStreamType(ZII)I

    move-result v0

    return v0
.end method

.method public getRawLegacyStreamType()I
    .registers 2

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mLegacyStreamType:I

    return v0
.end method

.method public getUsage()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    .line 996
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioAttributes;

    invoke-virtual {v0}, Landroid/media/AudioAttributes;->getUsage()I

    move-result v0

    return v0
.end method

.method public getVolumeControlStream()I
    .registers 4

    .line 973
    invoke-virtual {p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->getFlags()I

    move-result v0

    invoke-virtual {p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->getUsage()I

    move-result v1

    const/4 v2, 0x1

    invoke-static {v2, v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->toVolumeStreamType(ZII)I

    move-result v0

    return v0
.end method

.method public hashCode()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    .line 1006
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioAttributes;

    invoke-virtual {v0}, Landroid/media/AudioAttributes;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    .line 1020
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "AudioAttributesCompat: audioattributes="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;->mAudioAttributes:Landroid/media/AudioAttributes;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImplApi21.Builder (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImplApi21$Builder)
.class Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"

# interfaces
.implements Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "Builder"
.end annotation


# instance fields
.field final mFwkBuilder:Landroid/media/AudioAttributes$Builder;


# direct methods
.method constructor <init>()V
    .registers 2

    .line 1027
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1028
    new-instance v0, Landroid/media/AudioAttributes$Builder;

    invoke-direct {v0}, Landroid/media/AudioAttributes$Builder;-><init>()V

    iput-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    return-void
.end method

.method constructor <init>(Ljava/lang/Object;)V
    .registers 3

    .line 1031
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1032
    new-instance v0, Landroid/media/AudioAttributes$Builder;

    check-cast p1, Landroid/media/AudioAttributes;

    invoke-direct {v0, p1}, Landroid/media/AudioAttributes$Builder;-><init>(Landroid/media/AudioAttributes;)V

    iput-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    return-void
.end method


# virtual methods
.method public build()Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;
    .registers 3

    .line 1037
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;

    iget-object v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    invoke-virtual {v1}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;-><init>(Landroid/media/AudioAttributes;)V

    return-object v0
.end method

.method public bridge synthetic setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 1023
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    .line 1053
    invoke-virtual {v0, p1}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    return-object p0
.end method

.method public bridge synthetic setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 1023
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    .line 1059
    invoke-virtual {v0, p1}, Landroid/media/AudioAttributes$Builder;->setFlags(I)Landroid/media/AudioAttributes$Builder;

    return-object p0
.end method

.method public bridge synthetic setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 1023
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    .line 1065
    invoke-virtual {v0, p1}, Landroid/media/AudioAttributes$Builder;->setLegacyStreamType(I)Landroid/media/AudioAttributes$Builder;

    return-object p0
.end method

.method public bridge synthetic setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 1023
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
    .registers 3

    const/16 v0, 0x10

    if-ne p1, v0, :cond_6

    const/16 p1, 0xc

    :cond_6
    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    .line 1047
    invoke-virtual {v0, p1}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    return-object p0
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImplApi26 (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImplApi26)
.class public Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;
.super Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;
.source "AudioAttributesCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AudioAttributesImplApi26"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1074
    invoke-direct {p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;-><init>()V

    return-void
.end method

.method constructor <init>(Landroid/media/AudioAttributes;)V
    .registers 3

    const/4 v0, -0x1

    .line 1077
    invoke-direct {p0, p1, v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21;-><init>(Landroid/media/AudioAttributes;I)V

    return-void
.end method


# virtual methods
.method public getVolumeControlStream()I
    .registers 2

    .line 1082
    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;->mAudioAttributes:Landroid/media/AudioAttributes;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioAttributes;

    invoke-virtual {v0}, Landroid/media/AudioAttributes;->getVolumeControlStream()I

    move-result v0

    return v0
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImplApi26.Builder (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImplApi26$Builder)
.class Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;
.super Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
.source "AudioAttributesCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "Builder"
.end annotation


# direct methods
.method constructor <init>()V
    .registers 1

    .line 1088
    invoke-direct {p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;-><init>()V

    return-void
.end method

.method constructor <init>(Ljava/lang/Object;)V
    .registers 2

    .line 1092
    invoke-direct {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public build()Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;
    .registers 3

    .line 1097
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;

    iget-object v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    invoke-virtual {v1}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26;-><init>(Landroid/media/AudioAttributes;)V

    return-object v0
.end method

.method public bridge synthetic setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 1085
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;->setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi21$Builder;
    .registers 2

    .line 1085
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;->setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;
    .registers 3

    .line 1102
    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;->mFwkBuilder:Landroid/media/AudioAttributes$Builder;

    invoke-virtual {v0, p1}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    return-object p0
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImplBase (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImplBase)
.class public Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"

# interfaces
.implements Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AudioAttributesImplBase"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;
    }
.end annotation


# instance fields
.field public mContentType:I

.field public mFlags:I

.field public mLegacyStream:I

.field public mUsage:I


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 697
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mContentType:I

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    const/4 v0, -0x1

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    return-void
.end method

.method constructor <init>(IIII)V
    .registers 5

    .line 699
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mContentType:I

    iput p2, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    iput p3, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    iput p4, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    return-void
.end method

.method static usageForStreamType(I)I
    .registers 2

    const/4 v0, 0x2

    packed-switch p0, :pswitch_data_18

    :pswitch_4
    const/4 p0, 0x0

    return p0

    :pswitch_6
    const/16 p0, 0xb

    return p0

    :pswitch_9
    const/4 p0, 0x3

    return p0

    :pswitch_b
    return v0

    :pswitch_c
    const/4 p0, 0x5

    return p0

    :pswitch_e
    const/4 p0, 0x4

    return p0

    :pswitch_10
    const/4 p0, 0x1

    return p0

    :pswitch_12
    const/4 p0, 0x6

    return p0

    :pswitch_14
    const/16 p0, 0xd

    return p0

    :pswitch_17
    return v0

    :pswitch_data_18
    .packed-switch 0x0
        :pswitch_17
        :pswitch_14
        :pswitch_12
        :pswitch_10
        :pswitch_e
        :pswitch_c
        :pswitch_b
        :pswitch_14
        :pswitch_9
        :pswitch_4
        :pswitch_6
    .end packed-switch
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .registers 5

    .line 762
    instance-of v0, p1, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;

    const/4 v1, 0x0

    if-nez v0, :cond_6

    return v1

    .line 765
    :cond_6
    check-cast p1, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mContentType:I

    .line 766
    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->getContentType()I

    move-result v2

    if-ne v0, v2, :cond_27

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    .line 767
    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->getFlags()I

    move-result v2

    if-ne v0, v2, :cond_27

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    .line 768
    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->getUsage()I

    move-result v2

    if-ne v0, v2, :cond_27

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    iget p1, p1, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    if-ne v0, p1, :cond_27

    const/4 v1, 0x1

    :cond_27
    return v1
.end method

.method public getAudioAttributes()Ljava/lang/Object;
    .registers 2

    const/4 v0, 0x0

    return-object v0
.end method

.method public getContentType()I
    .registers 2

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mContentType:I

    return v0
.end method

.method public getFlags()I
    .registers 4

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    .line 743
    invoke-virtual {p0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->getLegacyStreamType()I

    move-result v1

    const/4 v2, 0x6

    if-ne v1, v2, :cond_c

    or-int/lit8 v0, v0, 0x4

    goto :goto_11

    :cond_c
    const/4 v2, 0x7

    if-ne v1, v2, :cond_11

    or-int/lit8 v0, v0, 0x1

    :cond_11
    :goto_11
    and-int/lit16 v0, v0, 0x111

    return v0
.end method

.method public getLegacyStreamType()I
    .registers 4

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_6

    return v0

    :cond_6
    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    const/4 v2, 0x0

    .line 722
    invoke-static {v2, v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->toVolumeStreamType(ZII)I

    move-result v0

    return v0
.end method

.method public getRawLegacyStreamType()I
    .registers 2

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    return v0
.end method

.method public getUsage()I
    .registers 2

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    return v0
.end method

.method public getVolumeControlStream()I
    .registers 4

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    const/4 v2, 0x1

    .line 714
    invoke-static {v2, v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->toVolumeStreamType(ZII)I

    move-result v0

    return v0
.end method

.method public hashCode()I
    .registers 5

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mContentType:I

    .line 757
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget v2, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget v3, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .registers 4

    .line 774
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "AudioAttributesCompat:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1b

    const-string v1, " stream="

    .line 776
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mLegacyStream:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " derived"

    .line 777
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1b
    const-string v1, " usage="

    .line 779
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mUsage:I

    .line 780
    invoke-static {v1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->usageToString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " content="

    .line 781
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mContentType:I

    .line 782
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " flags=0x"

    .line 783
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->mFlags:I

    .line 784
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 785
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioAttributesImplBase.Builder (androidx.media3.session.legacy.AudioAttributesCompat$AudioAttributesImplBase$Builder)
.class Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"

# interfaces
.implements Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "Builder"
.end annotation


# instance fields
.field private mContentType:I

.field private mFlags:I

.field private mLegacyStream:I

.field private mUsage:I


# direct methods
.method constructor <init>()V
    .registers 2

    .line 794
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    const/4 v0, -0x1

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mLegacyStream:I

    return-void
.end method

.method constructor <init>(Landroidx/media3/session/legacy/AudioAttributesCompat;)V
    .registers 3

    .line 796
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    const/4 v0, -0x1

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mLegacyStream:I

    .line 797
    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->getUsage()I

    move-result v0

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    .line 798
    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->getContentType()I

    move-result v0

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    .line 799
    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->getFlags()I

    move-result v0

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    .line 800
    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->getRawLegacyStreamType()I

    move-result p1

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mLegacyStream:I

    return-void
.end method

.method private setInternalLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;
    .registers 5

    const/4 v0, 0x1

    const/4 v1, 0x4

    packed-switch p1, :pswitch_data_4e

    .line 910
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid stream type "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " for AudioAttributesCompat"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "AudioAttributesCompat"

    invoke-static {v1, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_47

    :pswitch_1e
    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :pswitch_21
    iput v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :pswitch_24
    iput v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :pswitch_27
    iget v2, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    or-int/2addr v0, v2

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    goto :goto_42

    :pswitch_2d
    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    or-int/2addr v0, v1

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    goto :goto_47

    :pswitch_35
    iput v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :pswitch_38
    iput v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :pswitch_3b
    const/4 v0, 0x2

    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :pswitch_3f
    iput v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :goto_42
    :pswitch_42
    iput v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_47

    :pswitch_45
    iput v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    .line 912
    :goto_47
    invoke-static {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;->usageForStreamType(I)I

    move-result p1

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    return-object p0

    :pswitch_data_4e
    .packed-switch 0x0
        :pswitch_45
        :pswitch_42
        :pswitch_3f
        :pswitch_3b
        :pswitch_38
        :pswitch_35
        :pswitch_2d
        :pswitch_27
        :pswitch_24
        :pswitch_21
        :pswitch_1e
    .end packed-switch
.end method


# virtual methods
.method public build()Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;
    .registers 6

    .line 805
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;

    iget v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    iget v2, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    iget v3, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    iget v4, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mLegacyStream:I

    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase;-><init>(IIII)V

    return-object v0
.end method

.method public bridge synthetic setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 788
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;
    .registers 3

    if-eqz p1, :cond_12

    const/4 v0, 0x1

    if-eq p1, v0, :cond_12

    const/4 v0, 0x2

    if-eq p1, v0, :cond_12

    const/4 v0, 0x3

    if-eq p1, v0, :cond_12

    const/4 v0, 0x4

    if-eq p1, v0, :cond_12

    const/4 p1, 0x0

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    goto :goto_14

    :cond_12
    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mContentType:I

    :goto_14
    return-object p0
.end method

.method public bridge synthetic setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 788
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;
    .registers 3

    and-int/lit16 p1, p1, 0x3ff

    iget v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    or-int/2addr p1, v0

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mFlags:I

    return-object p0
.end method

.method public bridge synthetic setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 788
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;
    .registers 3

    const/16 v0, 0xa

    if-eq p1, v0, :cond_b

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mLegacyStream:I

    .line 870
    invoke-direct {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->setInternalLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;

    move-result-object p1

    return-object p1

    .line 865
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;
    .registers 2

    .line 788
    invoke-virtual {p0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;

    move-result-object p1

    return-object p1
.end method

.method public setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;
    .registers 2

    packed-switch p1, :pswitch_data_10

    const/4 p1, 0x0

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    goto :goto_e

    :pswitch_7
    const/16 p1, 0xc

    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    goto :goto_e

    :pswitch_c
    iput p1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;->mUsage:I

    :goto_e
    return-object p0

    nop

    :pswitch_data_10
    .packed-switch 0x0
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_c
        :pswitch_7
    .end packed-switch
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.AudioManagerHidden (androidx.media3.session.legacy.AudioAttributesCompat$AudioManagerHidden)
.class abstract Landroidx/media3/session/legacy/AudioAttributesCompat$AudioManagerHidden;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x408
    name = "AudioManagerHidden"
.end annotation


# static fields
.field public static final STREAM_ACCESSIBILITY:I = 0xa

.field public static final STREAM_BLUETOOTH_SCO:I = 0x6

.field public static final STREAM_SYSTEM_ENFORCED:I = 0x7

.field public static final STREAM_TTS:I = 0x9


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 546
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class androidx.media3.session.legacy.AudioAttributesCompat.Builder (androidx.media3.session.legacy.AudioAttributesCompat$Builder)
.class public Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;
.super Ljava/lang/Object;
.source "AudioAttributesCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/session/legacy/AudioAttributesCompat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field final mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 375
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 376
    sget-boolean v0, Landroidx/media3/session/legacy/AudioAttributesCompat;->sForceLegacyBehavior:Z

    if-eqz v0, :cond_f

    .line 377
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;

    invoke-direct {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;-><init>()V

    iput-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    goto :goto_16

    .line 379
    :cond_f
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;

    invoke-direct {v0}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;-><init>()V

    iput-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    :goto_16
    return-void
.end method

.method public constructor <init>(Landroidx/media3/session/legacy/AudioAttributesCompat;)V
    .registers 3

    .line 392
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 393
    sget-boolean v0, Landroidx/media3/session/legacy/AudioAttributesCompat;->sForceLegacyBehavior:Z

    if-eqz v0, :cond_f

    .line 394
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;

    invoke-direct {v0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplBase$Builder;-><init>(Landroidx/media3/session/legacy/AudioAttributesCompat;)V

    iput-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    goto :goto_1e

    .line 396
    :cond_f
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;

    invoke-virtual {p1}, Landroidx/media3/session/legacy/AudioAttributesCompat;->unwrap()Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-direct {v0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImplApi26$Builder;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    :goto_1e
    return-void
.end method


# virtual methods
.method public build()Landroidx/media3/session/legacy/AudioAttributesCompat;
    .registers 3

    .line 411
    new-instance v0, Landroidx/media3/session/legacy/AudioAttributesCompat;

    iget-object v1, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    invoke-interface {v1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;->build()Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/media3/session/legacy/AudioAttributesCompat;-><init>(Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl;)V

    return-object v0
.end method

.method public setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    .line 452
    invoke-interface {v0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;->setContentType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    return-object p0
.end method

.method public setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    .line 466
    invoke-interface {v0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;->setFlags(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    return-object p0
.end method

.method public setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    .line 486
    invoke-interface {v0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;->setLegacyStreamType(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    return-object p0
.end method

.method public setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;
    .registers 3

    iget-object v0, p0, Landroidx/media3/session/legacy/AudioAttributesCompat$Builder;->mBuilderImpl:Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    .line 436
    invoke-interface {v0, p1}, Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;->setUsage(I)Landroidx/media3/session/legacy/AudioAttributesCompat$AudioAttributesImpl$Builder;

    return-object p0
.end method
