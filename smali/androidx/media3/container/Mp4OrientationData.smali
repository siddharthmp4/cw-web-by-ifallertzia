###### Class androidx.media3.container.Mp4OrientationData (androidx.media3.container.Mp4OrientationData)
.class public final Landroidx/media3/container/Mp4OrientationData;
.super Ljava/lang/Object;
.source "Mp4OrientationData.java"

# interfaces
.implements Landroidx/media3/common/Metadata$Entry;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Landroidx/media3/container/Mp4OrientationData;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final orientation:I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 84
    new-instance v0, Landroidx/media3/container/Mp4OrientationData$1;

    invoke-direct {v0}, Landroidx/media3/container/Mp4OrientationData$1;-><init>()V

    sput-object v0, Landroidx/media3/container/Mp4OrientationData;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(I)V
    .registers 4

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_14

    const/16 v0, 0x5a

    if-eq p1, v0, :cond_14

    const/16 v0, 0xb4

    if-eq p1, v0, :cond_14

    const/16 v0, 0x10e

    if-ne p1, v0, :cond_12

    goto :goto_14

    :cond_12
    const/4 v0, 0x0

    goto :goto_15

    :cond_14
    :goto_14
    const/4 v0, 0x1

    :goto_15
    const-string v1, "Unsupported orientation"

    .line 38
    invoke-static {v0, v1}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Landroidx/media3/container/Mp4OrientationData;->orientation:I

    return-void
.end method

.method private constructor <init>(Landroid/os/Parcel;)V
    .registers 2

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result p1

    iput p1, p0, Landroidx/media3/container/Mp4OrientationData;->orientation:I

    return-void
.end method

.method synthetic constructor <init>(Landroid/os/Parcel;Landroidx/media3/container/Mp4OrientationData$1;)V
    .registers 3

    .line 28
    invoke-direct {p0, p1}, Landroidx/media3/container/Mp4OrientationData;-><init>(Landroid/os/Parcel;)V

    return-void
.end method


# virtual methods
.method public describeContents()I
    .registers 2

    const/4 v0, 0x0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .registers 5

    const/4 v0, 0x1

    if-ne p0, p1, :cond_4

    return v0

    .line 53
    :cond_4
    instance-of v1, p1, Landroidx/media3/container/Mp4OrientationData;

    const/4 v2, 0x0

    if-nez v1, :cond_a

    return v2

    .line 56
    :cond_a
    check-cast p1, Landroidx/media3/container/Mp4OrientationData;

    iget v1, p0, Landroidx/media3/container/Mp4OrientationData;->orientation:I

    .line 57
    iget p1, p1, Landroidx/media3/container/Mp4OrientationData;->orientation:I

    if-ne v1, p1, :cond_13

    goto :goto_14

    :cond_13
    move v0, v2

    :goto_14
    return v0
.end method

.method public hashCode()I
    .registers 3

    iget v0, p0, Landroidx/media3/container/Mp4OrientationData;->orientation:I

    .line 63
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    const/16 v1, 0x20f

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .registers 3

    .line 69
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Orientation= "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Landroidx/media3/container/Mp4OrientationData;->orientation:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .registers 3

    iget p2, p0, Landroidx/media3/container/Mp4OrientationData;->orientation:I

    .line 81
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void
.end method

###### Class androidx.media3.container.Mp4OrientationData.AnonymousClass1 (androidx.media3.container.Mp4OrientationData$1)
.class Landroidx/media3/container/Mp4OrientationData$1;
.super Ljava/lang/Object;
.source "Mp4OrientationData.java"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/container/Mp4OrientationData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Landroidx/media3/container/Mp4OrientationData;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .registers 1

    .line 85
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public createFromParcel(Landroid/os/Parcel;)Landroidx/media3/container/Mp4OrientationData;
    .registers 4

    .line 89
    new-instance v0, Landroidx/media3/container/Mp4OrientationData;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Landroidx/media3/container/Mp4OrientationData;-><init>(Landroid/os/Parcel;Landroidx/media3/container/Mp4OrientationData$1;)V

    return-object v0
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .registers 2

    .line 85
    invoke-virtual {p0, p1}, Landroidx/media3/container/Mp4OrientationData$1;->createFromParcel(Landroid/os/Parcel;)Landroidx/media3/container/Mp4OrientationData;

    move-result-object p1

    return-object p1
.end method

.method public newArray(I)[Landroidx/media3/container/Mp4OrientationData;
    .registers 2

    .line 94
    new-array p1, p1, [Landroidx/media3/container/Mp4OrientationData;

    return-object p1
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .registers 2

    .line 85
    invoke-virtual {p0, p1}, Landroidx/media3/container/Mp4OrientationData$1;->newArray(I)[Landroidx/media3/container/Mp4OrientationData;

    move-result-object p1

    return-object p1
.end method
