###### Class androidx.media3.common.util.LongArrayQueue (androidx.media3.common.util.LongArrayQueue)
.class public final Landroidx/media3/common/util/LongArrayQueue;
.super Ljava/lang/Object;
.source "LongArrayQueue.java"


# static fields
.field public static final DEFAULT_INITIAL_CAPACITY:I = 0x10


# instance fields
.field private data:[J

.field private headIndex:I

.field private size:I

.field private tailIndex:I

.field private wrapAroundMask:I


# direct methods
.method public constructor <init>()V
    .registers 2

    const/16 v0, 0x10

    .line 43
    invoke-direct {p0, v0}, Landroidx/media3/common/util/LongArrayQueue;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .registers 5

    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ltz p1, :cond_d

    const/high16 v2, 0x40000000    # 2.0f

    if-gt p1, v2, :cond_d

    move v2, v1

    goto :goto_e

    :cond_d
    move v2, v0

    .line 52
    :goto_e
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    if-nez p1, :cond_14

    move p1, v1

    .line 55
    :cond_14
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    move-result v2

    if-eq v2, v1, :cond_21

    add-int/lit8 p1, p1, -0x1

    .line 56
    invoke-static {p1}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result p1

    shl-int/2addr p1, v1

    :cond_21
    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->headIndex:I

    const/4 v2, -0x1

    iput v2, p0, Landroidx/media3/common/util/LongArrayQueue;->tailIndex:I

    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    .line 61
    new-array p1, p1, [J

    iput-object p1, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    array-length p1, p1

    sub-int/2addr p1, v1

    iput p1, p0, Landroidx/media3/common/util/LongArrayQueue;->wrapAroundMask:I

    return-void
.end method

.method private doubleArraySize()V
    .registers 6

    iget-object v0, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    .line 130
    array-length v1, v0

    shl-int/lit8 v1, v1, 0x1

    if-ltz v1, :cond_26

    .line 135
    new-array v1, v1, [J

    .line 136
    array-length v2, v0

    iget v3, p0, Landroidx/media3/common/util/LongArrayQueue;->headIndex:I

    sub-int/2addr v2, v3

    const/4 v4, 0x0

    .line 138
    invoke-static {v0, v3, v1, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    .line 139
    invoke-static {v0, v4, v1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput v4, p0, Landroidx/media3/common/util/LongArrayQueue;->headIndex:I

    iget v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->tailIndex:I

    iput-object v1, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    array-length v0, v1

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->wrapAroundMask:I

    return-void

    .line 132
    :cond_26
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method


# virtual methods
.method public add(J)V
    .registers 5

    iget v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    iget-object v1, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    .line 67
    array-length v1, v1

    if-ne v0, v1, :cond_a

    .line 68
    invoke-direct {p0}, Landroidx/media3/common/util/LongArrayQueue;->doubleArraySize()V

    :cond_a
    iget v0, p0, Landroidx/media3/common/util/LongArrayQueue;->tailIndex:I

    add-int/lit8 v0, v0, 0x1

    iget v1, p0, Landroidx/media3/common/util/LongArrayQueue;->wrapAroundMask:I

    and-int/2addr v0, v1

    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->tailIndex:I

    iget-object v1, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    .line 72
    aput-wide p1, v1, v0

    iget p1, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    return-void
.end method

.method capacity()I
    .registers 2

    iget-object v0, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    .line 126
    array-length v0, v0

    return v0
.end method

.method public clear()V
    .registers 3

    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->headIndex:I

    const/4 v1, -0x1

    iput v1, p0, Landroidx/media3/common/util/LongArrayQueue;->tailIndex:I

    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    return-void
.end method

.method public element()J
    .registers 4

    iget v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    if-eqz v0, :cond_b

    iget-object v0, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    iget v1, p0, Landroidx/media3/common/util/LongArrayQueue;->headIndex:I

    .line 103
    aget-wide v1, v0, v1

    return-wide v1

    .line 100
    :cond_b
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public isEmpty()Z
    .registers 2

    iget v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    if-nez v0, :cond_6

    const/4 v0, 0x1

    goto :goto_7

    :cond_6
    const/4 v0, 0x0

    :goto_7
    return v0
.end method

.method public remove()J
    .registers 6

    iget v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    if-eqz v0, :cond_16

    iget-object v1, p0, Landroidx/media3/common/util/LongArrayQueue;->data:[J

    iget v2, p0, Landroidx/media3/common/util/LongArrayQueue;->headIndex:I

    .line 86
    aget-wide v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    iget v1, p0, Landroidx/media3/common/util/LongArrayQueue;->wrapAroundMask:I

    and-int/2addr v1, v2

    iput v1, p0, Landroidx/media3/common/util/LongArrayQueue;->headIndex:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    return-wide v3

    .line 83
    :cond_16
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public size()I
    .registers 2

    iget v0, p0, Landroidx/media3/common/util/LongArrayQueue;->size:I

    return v0
.end method
