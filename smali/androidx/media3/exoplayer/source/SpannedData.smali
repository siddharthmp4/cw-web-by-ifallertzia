###### Class androidx.media3.exoplayer.source.SpannedData (androidx.media3.exoplayer.source.SpannedData)
.class final Landroidx/media3/exoplayer/source/SpannedData;
.super Ljava/lang/Object;
.source "SpannedData.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private memoizedReadIndex:I

.field private final removeCallback:Landroidx/media3/common/util/Consumer;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/media3/common/util/Consumer<",
            "TV;>;"
        }
    .end annotation
.end field

.field private final spans:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 46
    new-instance v0, Landroidx/media3/exoplayer/source/SpannedData$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Landroidx/media3/exoplayer/source/SpannedData$$ExternalSyntheticLambda0;-><init>()V

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/SpannedData;-><init>(Landroidx/media3/common/util/Consumer;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/util/Consumer;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/Consumer<",
            "TV;>;)V"
        }
    .end annotation

    .line 53
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 54
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/SpannedData;->removeCallback:Landroidx/media3/common/util/Consumer;

    const/4 p1, -0x1

    iput p1, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    return-void
.end method

.method static synthetic lambda$new$0(Ljava/lang/Object;)V
    .registers 1

    return-void
.end method


# virtual methods
.method public appendSpan(ILjava/lang/Object;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITV;)V"
        }
    .end annotation

    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    const/4 v1, -0x1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_17

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 90
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-nez v0, :cond_11

    move v0, v3

    goto :goto_12

    :cond_11
    move v0, v2

    :goto_12
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput v2, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    :cond_17
    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 94
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-lez v0, :cond_42

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 95
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v1

    sub-int/2addr v1, v3

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v0

    if-lt p1, v0, :cond_2d

    move v2, v3

    .line 96
    :cond_2d
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    if-ne v0, p1, :cond_42

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->removeCallback:Landroidx/media3/common/util/Consumer;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 98
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v2

    sub-int/2addr v2, v3

    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    :cond_42
    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 101
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    return-void
.end method

.method public clear()V
    .registers 4

    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 146
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_17

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->removeCallback:Landroidx/media3/common/util/Consumer;

    iget-object v2, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 147
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v2}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_17
    const/4 v0, -0x1

    iput v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 150
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    return-void
.end method

.method public discardFrom(I)V
    .registers 5

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 137
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_8
    if-ltz v0, :cond_25

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v1

    if-ge p1, v1, :cond_25

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->removeCallback:Landroidx/media3/common/util/Consumer;

    iget-object v2, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 138
    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v2}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 139
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->removeAt(I)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_8

    :cond_25
    iget-object p1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 141
    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result p1

    if-lez p1, :cond_3c

    iget p1, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    move-result p1

    goto :goto_3d

    :cond_3c
    const/4 p1, -0x1

    :goto_3d
    iput p1, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    return-void
.end method

.method public discardTo(I)V
    .registers 6

    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 122
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ge v0, v1, :cond_2f

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    add-int/lit8 v2, v0, 0x1

    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v1

    if-lt p1, v1, :cond_2f

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->removeCallback:Landroidx/media3/common/util/Consumer;

    iget-object v3, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 123
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v1, v3}, Landroidx/media3/common/util/Consumer;->accept(Ljava/lang/Object;)V

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 124
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->removeAt(I)V

    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    if-lez v0, :cond_2d

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    :cond_2d
    move v0, v2

    goto :goto_1

    :cond_2f
    return-void
.end method

.method public get(I)Ljava/lang/Object;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TV;"
        }
    .end annotation

    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_8

    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    :cond_8
    :goto_8
    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    if-lez v0, :cond_1b

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 72
    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v0

    if-ge p1, v0, :cond_1b

    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    goto :goto_8

    :cond_1b
    :goto_1b
    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    iget-object v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 75
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ge v0, v1, :cond_3a

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    iget v1, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v0

    if-lt p1, v0, :cond_3a

    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    goto :goto_1b

    :cond_3a
    iget-object p1, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    iget v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->memoizedReadIndex:I

    .line 78
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getEndValue()Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 112
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public isEmpty()Z
    .registers 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/SpannedData;->spans:Landroid/util/SparseArray;

    .line 155
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    if-nez v0, :cond_a

    const/4 v0, 0x1

    goto :goto_b

    :cond_a
    const/4 v0, 0x0

    :goto_b
    return v0
.end method

###### Class androidx.media3.exoplayer.source.SpannedData$$ExternalSyntheticLambda0 (androidx.media3.exoplayer.source.SpannedData$$ExternalSyntheticLambda0)
.class public final synthetic Landroidx/media3/exoplayer/source/SpannedData$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/util/Consumer;


# direct methods
.method public synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .registers 2

    invoke-static {p1}, Landroidx/media3/exoplayer/source/SpannedData;->lambda$new$0(Ljava/lang/Object;)V

    return-void
.end method
