###### Class androidx.media3.common.audio.ChannelMixingMatrix (androidx.media3.common.audio.ChannelMixingMatrix)
.class public final Landroidx/media3/common/audio/ChannelMixingMatrix;
.super Ljava/lang/Object;
.source "ChannelMixingMatrix.java"


# instance fields
.field private final coefficients:[F

.field private final inputChannelCount:I

.field private final isDiagonal:Z

.field private final isIdentity:Z

.field private final isZero:Z

.field private final outputChannelCount:I


# direct methods
.method public constructor <init>(II[F)V
    .registers 13

    .line 81
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-lez p1, :cond_9

    move v2, v0

    goto :goto_a

    :cond_9
    move v2, v1

    :goto_a
    const-string v3, "Input channel count must be positive."

    .line 82
    invoke-static {v2, v3}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    if-lez p2, :cond_13

    move v2, v0

    goto :goto_14

    :cond_13
    move v2, v1

    :goto_14
    const-string v3, "Output channel count must be positive."

    .line 83
    invoke-static {v2, v3}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    .line 84
    array-length v2, p3

    mul-int v3, p1, p2

    if-ne v2, v3, :cond_20

    move v2, v0

    goto :goto_21

    :cond_20
    move v2, v1

    :goto_21
    const-string v3, "Coefficient array length is invalid."

    invoke-static {v2, v3}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->inputChannelCount:I

    iput p2, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->outputChannelCount:I

    .line 89
    invoke-static {p3}, Landroidx/media3/common/audio/ChannelMixingMatrix;->checkCoefficientsValid([F)[F

    move-result-object p3

    iput-object p3, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->coefficients:[F

    move v2, v0

    move v3, v2

    move v4, v3

    move p3, v1

    :goto_34
    if-ge p3, p1, :cond_5a

    move v5, v1

    :goto_37
    if-ge v5, p2, :cond_57

    .line 97
    invoke-virtual {p0, p3, v5}, Landroidx/media3/common/audio/ChannelMixingMatrix;->getMixingCoefficient(II)F

    move-result v6

    if-ne p3, v5, :cond_41

    move v7, v0

    goto :goto_42

    :cond_41
    move v7, v1

    :goto_42
    const/high16 v8, 0x3f800000    # 1.0f

    cmpl-float v8, v6, v8

    if-eqz v8, :cond_4b

    if-eqz v7, :cond_4b

    move v4, v1

    :cond_4b
    const/4 v8, 0x0

    cmpl-float v6, v6, v8

    if-eqz v6, :cond_54

    move v2, v1

    if-nez v7, :cond_54

    move v3, v2

    :cond_54
    add-int/lit8 v5, v5, 0x1

    goto :goto_37

    :cond_57
    add-int/lit8 p3, p3, 0x1

    goto :goto_34

    :cond_5a
    iput-boolean v2, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->isZero:Z

    .line 112
    invoke-virtual {p0}, Landroidx/media3/common/audio/ChannelMixingMatrix;->isSquare()Z

    move-result p1

    if-eqz p1, :cond_66

    if-eqz v3, :cond_66

    move p1, v0

    goto :goto_67

    :cond_66
    move p1, v1

    :goto_67
    iput-boolean p1, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->isDiagonal:Z

    if-eqz p1, :cond_6e

    if-eqz v4, :cond_6e

    goto :goto_6f

    :cond_6e
    move v0, v1

    :goto_6f
    iput-boolean v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->isIdentity:Z

    return-void
.end method

.method private static checkCoefficientsValid([F)[F
    .registers 4

    const/4 v0, 0x0

    .line 187
    :goto_1
    array-length v1, p0

    if-ge v0, v1, :cond_27

    .line 188
    aget v1, p0, v0

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-ltz v1, :cond_e

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 189
    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Coefficient at index "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " is negative."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_27
    return-object p0
.end method

.method public static create(II)Landroidx/media3/common/audio/ChannelMixingMatrix;
    .registers 4

    .line 68
    new-instance v0, Landroidx/media3/common/audio/ChannelMixingMatrix;

    .line 71
    invoke-static {p0, p1}, Landroidx/media3/common/audio/ChannelMixingMatrix;->createMixingCoefficients(II)[F

    move-result-object v1

    invoke-direct {v0, p0, p1, v1}, Landroidx/media3/common/audio/ChannelMixingMatrix;-><init>(II[F)V

    return-object v0
.end method

.method private static createMixingCoefficients(II)[F
    .registers 5

    if-ne p0, p1, :cond_7

    .line 160
    invoke-static {p1}, Landroidx/media3/common/audio/ChannelMixingMatrix;->initializeIdentityMatrix(I)[F

    move-result-object p0

    return-object p0

    :cond_7
    const/4 v0, 0x1

    const/4 v1, 0x2

    if-ne p0, v0, :cond_13

    if-ne p1, v1, :cond_13

    new-array p0, v1, [F

    fill-array-data p0, :array_3e

    return-object p0

    :cond_13
    if-ne p0, v1, :cond_1d

    if-ne p1, v0, :cond_1d

    new-array p0, v1, [F

    fill-array-data p0, :array_46

    return-object p0

    .line 170
    :cond_1d
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Default channel mixing coefficients for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, "->"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " are not yet implemented."

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :array_3e
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    :array_46
    .array-data 4
        0x3f000000    # 0.5f
        0x3f000000    # 0.5f
    .end array-data
.end method

.method private static initializeIdentityMatrix(I)[F
    .registers 5

    mul-int v0, p0, p0

    .line 179
    new-array v0, v0, [F

    const/4 v1, 0x0

    :goto_5
    if-ge v1, p0, :cond_11

    mul-int v2, p0, v1

    add-int/2addr v2, v1

    const/high16 v3, 0x3f800000    # 1.0f

    .line 181
    aput v3, v0, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    :cond_11
    return-object v0
.end method


# virtual methods
.method public getInputChannelCount()I
    .registers 2

    iget v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->inputChannelCount:I

    return v0
.end method

.method public getMixingCoefficient(II)F
    .registers 5

    iget-object v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->coefficients:[F

    iget v1, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->outputChannelCount:I

    mul-int/2addr p1, v1

    add-int/2addr p1, p2

    .line 126
    aget p1, v0, p1

    return p1
.end method

.method public getOutputChannelCount()I
    .registers 2

    iget v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->outputChannelCount:I

    return v0
.end method

.method public isDiagonal()Z
    .registers 2

    iget-boolean v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->isDiagonal:Z

    return v0
.end method

.method public isIdentity()Z
    .registers 2

    iget-boolean v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->isIdentity:Z

    return v0
.end method

.method public isSquare()Z
    .registers 3

    iget v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->inputChannelCount:I

    iget v1, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->outputChannelCount:I

    if-ne v0, v1, :cond_8

    const/4 v0, 0x1

    goto :goto_9

    :cond_8
    const/4 v0, 0x0

    :goto_9
    return v0
.end method

.method public isZero()Z
    .registers 2

    iget-boolean v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->isZero:Z

    return v0
.end method

.method public scaleBy(F)Landroidx/media3/common/audio/ChannelMixingMatrix;
    .registers 6

    iget-object v0, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->coefficients:[F

    .line 151
    array-length v0, v0

    new-array v0, v0, [F

    const/4 v1, 0x0

    :goto_6
    iget-object v2, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->coefficients:[F

    .line 152
    array-length v3, v2

    if-ge v1, v3, :cond_13

    .line 153
    aget v2, v2, v1

    mul-float/2addr v2, p1

    aput v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    .line 155
    :cond_13
    new-instance p1, Landroidx/media3/common/audio/ChannelMixingMatrix;

    iget v1, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->inputChannelCount:I

    iget v2, p0, Landroidx/media3/common/audio/ChannelMixingMatrix;->outputChannelCount:I

    invoke-direct {p1, v1, v2, v0}, Landroidx/media3/common/audio/ChannelMixingMatrix;-><init>(II[F)V

    return-object p1
.end method
