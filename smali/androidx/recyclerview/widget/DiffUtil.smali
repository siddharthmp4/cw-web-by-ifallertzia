###### Class androidx.recyclerview.widget.DiffUtil (androidx.recyclerview.widget.DiffUtil)
.class public Landroidx/recyclerview/widget/DiffUtil;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/DiffUtil$CenteredArray;,
        Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;,
        Landroidx/recyclerview/widget/DiffUtil$DiffResult;,
        Landroidx/recyclerview/widget/DiffUtil$Range;,
        Landroidx/recyclerview/widget/DiffUtil$Snake;,
        Landroidx/recyclerview/widget/DiffUtil$Diagonal;,
        Landroidx/recyclerview/widget/DiffUtil$ItemCallback;,
        Landroidx/recyclerview/widget/DiffUtil$Callback;
    }
.end annotation


# static fields
.field private static final DIAGONAL_COMPARATOR:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator",
            "<",
            "Landroidx/recyclerview/widget/DiffUtil$Diagonal;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .prologue
    .line 87
    new-instance v0, Landroidx/recyclerview/widget/DiffUtil$1;

    invoke-direct {v0}, Landroidx/recyclerview/widget/DiffUtil$1;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/DiffUtil;->DIAGONAL_COMPARATOR:Ljava/util/Comparator;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .prologue
    .line 83
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 85
    return-void
.end method

.method private static backward(Landroidx/recyclerview/widget/DiffUtil$Range;Landroidx/recyclerview/widget/DiffUtil$Callback;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;I)Landroidx/recyclerview/widget/DiffUtil$Snake;
    .registers 16
    .param p0, "range"    # Landroidx/recyclerview/widget/DiffUtil$Range;
    .param p1, "cb"    # Landroidx/recyclerview/widget/DiffUtil$Callback;
    .param p2, "forward"    # Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    .param p3, "backward"    # Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    .param p4, "d"    # I
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .prologue
    .line 274
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->oldSize()I

    move-result v9

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->newSize()I

    move-result v10

    sub-int/2addr v9, v10

    rem-int/lit8 v9, v9, 0x2

    if-nez v9, :cond_59

    const/4 v0, 0x1

    .line 275
    .local v0, "checkForSnake":Z
    :goto_e
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->oldSize()I

    move-result v9

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->newSize()I

    move-result v10

    sub-int v1, v9, v10

    .line 278
    .local v1, "delta":I
    neg-int v3, p4

    .local v3, "k":I
    :goto_19
    if-gt v3, p4, :cond_8d

    .line 287
    neg-int v9, p4

    if-eq v3, v9, :cond_2e

    if-eq v3, p4, :cond_5b

    add-int/lit8 v9, v3, 0x1

    invoke-virtual {p3, v9}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v9

    add-int/lit8 v10, v3, -0x1

    invoke-virtual {p3, v10}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v10

    if-ge v9, v10, :cond_5b

    .line 289
    :cond_2e
    add-int/lit8 v9, v3, 0x1

    invoke-virtual {p3, v9}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v5

    .local v5, "startX":I
    move v7, v5

    .line 295
    .local v7, "x":I
    :goto_35
    iget v9, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListEnd:I

    iget v10, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    sub-int/2addr v10, v7

    sub-int/2addr v10, v3

    sub-int v8, v9, v10

    .line 296
    .local v8, "y":I
    if-eqz p4, :cond_41

    if-eq v7, v5, :cond_64

    :cond_41
    move v6, v8

    .line 298
    .local v6, "startY":I
    :goto_42
    iget v9, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    if-le v7, v9, :cond_67

    iget v9, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListStart:I

    if-le v8, v9, :cond_67

    add-int/lit8 v9, v7, -0x1

    add-int/lit8 v10, v8, -0x1

    .line 300
    invoke-virtual {p1, v9, v10}, Landroidx/recyclerview/widget/DiffUtil$Callback;->areItemsTheSame(II)Z

    move-result v9

    if-eqz v9, :cond_67

    .line 301
    add-int/lit8 v7, v7, -0x1

    .line 302
    add-int/lit8 v8, v8, -0x1

    goto :goto_42

    .line 274
    .end local v0    # "checkForSnake":Z
    .end local v1    # "delta":I
    .end local v3    # "k":I
    .end local v5    # "startX":I
    .end local v6    # "startY":I
    .end local v7    # "x":I
    .end local v8    # "y":I
    :cond_59
    const/4 v0, 0x0

    goto :goto_e

    .line 292
    .restart local v0    # "checkForSnake":Z
    .restart local v1    # "delta":I
    .restart local v3    # "k":I
    :cond_5b
    add-int/lit8 v9, v3, -0x1

    invoke-virtual {p3, v9}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v5

    .line 293
    .restart local v5    # "startX":I
    add-int/lit8 v7, v5, -0x1

    .restart local v7    # "x":I
    goto :goto_35

    .line 296
    .restart local v8    # "y":I
    :cond_64
    add-int/lit8 v6, v8, 0x1

    goto :goto_42

    .line 305
    .restart local v6    # "startY":I
    :cond_67
    invoke-virtual {p3, v3, v7}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->set(II)V

    .line 306
    if-eqz v0, :cond_8a

    .line 309
    sub-int v2, v1, v3

    .line 311
    .local v2, "forwardsK":I
    neg-int v9, p4

    if-lt v2, v9, :cond_8a

    if-gt v2, p4, :cond_8a

    .line 313
    invoke-virtual {p2, v2}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v9

    if-lt v9, v7, :cond_8a

    .line 315
    new-instance v4, Landroidx/recyclerview/widget/DiffUtil$Snake;

    invoke-direct {v4}, Landroidx/recyclerview/widget/DiffUtil$Snake;-><init>()V

    .line 317
    .local v4, "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    iput v7, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    .line 318
    iput v8, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    .line 319
    iput v5, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->endX:I

    .line 320
    iput v6, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->endY:I

    .line 321
    const/4 v9, 0x1

    iput-boolean v9, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->reverse:Z

    .line 326
    .end local v2    # "forwardsK":I
    .end local v4    # "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    .end local v5    # "startX":I
    .end local v6    # "startY":I
    .end local v7    # "x":I
    .end local v8    # "y":I
    :goto_89
    return-object v4

    .line 278
    .restart local v5    # "startX":I
    .restart local v6    # "startY":I
    .restart local v7    # "x":I
    .restart local v8    # "y":I
    :cond_8a
    add-int/lit8 v3, v3, 0x2

    goto :goto_19

    .line 326
    .end local v5    # "startX":I
    .end local v6    # "startY":I
    .end local v7    # "x":I
    .end local v8    # "y":I
    :cond_8d
    const/4 v4, 0x0

    goto :goto_89
.end method

.method public static calculateDiff(Landroidx/recyclerview/widget/DiffUtil$Callback;)Landroidx/recyclerview/widget/DiffUtil$DiffResult;
    .registers 2
    .param p0, "cb"    # Landroidx/recyclerview/widget/DiffUtil$Callback;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .prologue
    .line 106
    const/4 v0, 0x1

    invoke-static {p0, v0}, Landroidx/recyclerview/widget/DiffUtil;->calculateDiff(Landroidx/recyclerview/widget/DiffUtil$Callback;Z)Landroidx/recyclerview/widget/DiffUtil$DiffResult;

    move-result-object v0

    return-object v0
.end method

.method public static calculateDiff(Landroidx/recyclerview/widget/DiffUtil$Callback;Z)Landroidx/recyclerview/widget/DiffUtil$DiffResult;
    .registers 20
    .param p0, "cb"    # Landroidx/recyclerview/widget/DiffUtil$Callback;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p1, "detectMoves"    # Z
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .prologue
    .line 124
    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/DiffUtil$Callback;->getOldListSize()I

    move-result v12

    .line 125
    .local v12, "oldSize":I
    invoke-virtual/range {p0 .. p0}, Landroidx/recyclerview/widget/DiffUtil$Callback;->getNewListSize()I

    move-result v11

    .line 127
    .local v11, "newSize":I
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 131
    .local v3, "diagonals":Ljava/util/List;, "Ljava/util/List<Landroidx/recyclerview/widget/DiffUtil$Diagonal;>;"
    new-instance v17, Ljava/util/ArrayList;

    invoke-direct/range {v17 .. v17}, Ljava/util/ArrayList;-><init>()V

    .line 133
    .local v17, "stack":Ljava/util/List;, "Ljava/util/List<Landroidx/recyclerview/widget/DiffUtil$Range;>;"
    new-instance v1, Landroidx/recyclerview/widget/DiffUtil$Range;

    const/4 v2, 0x0

    const/4 v4, 0x0

    invoke-direct {v1, v2, v12, v4, v11}, Landroidx/recyclerview/widget/DiffUtil$Range;-><init>(IIII)V

    move-object/from16 v0, v17

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 135
    add-int v1, v12, v11

    add-int/lit8 v1, v1, 0x1

    div-int/lit8 v10, v1, 0x2

    .line 139
    .local v10, "max":I
    new-instance v8, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;

    mul-int/lit8 v1, v10, 0x2

    add-int/lit8 v1, v1, 0x1

    invoke-direct {v8, v1}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;-><init>(I)V

    .line 140
    .local v8, "forward":Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    new-instance v7, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;

    mul-int/lit8 v1, v10, 0x2

    add-int/lit8 v1, v1, 0x1

    invoke-direct {v7, v1}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;-><init>(I)V

    .line 143
    .local v7, "backward":Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 144
    .local v14, "rangePool":Ljava/util/List;, "Ljava/util/List<Landroidx/recyclerview/widget/DiffUtil$Range;>;"
    :goto_3b
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_b5

    .line 145
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    move-object/from16 v0, v17

    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroidx/recyclerview/widget/DiffUtil$Range;

    .line 146
    .local v13, "range":Landroidx/recyclerview/widget/DiffUtil$Range;
    move-object/from16 v0, p0

    invoke-static {v13, v0, v8, v7}, Landroidx/recyclerview/widget/DiffUtil;->midPoint(Landroidx/recyclerview/widget/DiffUtil$Range;Landroidx/recyclerview/widget/DiffUtil$Callback;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;)Landroidx/recyclerview/widget/DiffUtil$Snake;

    move-result-object v16

    .line 147
    .local v16, "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    if-eqz v16, :cond_b1

    .line 149
    invoke-virtual/range {v16 .. v16}, Landroidx/recyclerview/widget/DiffUtil$Snake;->diagonalSize()I

    move-result v1

    if-lez v1, :cond_64

    .line 150
    invoke-virtual/range {v16 .. v16}, Landroidx/recyclerview/widget/DiffUtil$Snake;->toDiagonal()Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    move-result-object v1

    invoke-interface {v3, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 153
    :cond_64
    invoke-interface {v14}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_a3

    new-instance v9, Landroidx/recyclerview/widget/DiffUtil$Range;

    invoke-direct {v9}, Landroidx/recyclerview/widget/DiffUtil$Range;-><init>()V

    .line 155
    .local v9, "left":Landroidx/recyclerview/widget/DiffUtil$Range;
    :goto_6f
    iget v1, v13, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    iput v1, v9, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    .line 156
    iget v1, v13, Landroidx/recyclerview/widget/DiffUtil$Range;->newListStart:I

    iput v1, v9, Landroidx/recyclerview/widget/DiffUtil$Range;->newListStart:I

    .line 157
    move-object/from16 v0, v16

    iget v1, v0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    iput v1, v9, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    .line 158
    move-object/from16 v0, v16

    iget v1, v0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    iput v1, v9, Landroidx/recyclerview/widget/DiffUtil$Range;->newListEnd:I

    .line 159
    move-object/from16 v0, v17

    invoke-interface {v0, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 163
    move-object v15, v13

    .line 164
    .local v15, "right":Landroidx/recyclerview/widget/DiffUtil$Range;
    iget v1, v13, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    iput v1, v15, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    .line 165
    iget v1, v13, Landroidx/recyclerview/widget/DiffUtil$Range;->newListEnd:I

    iput v1, v15, Landroidx/recyclerview/widget/DiffUtil$Range;->newListEnd:I

    .line 166
    move-object/from16 v0, v16

    iget v1, v0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endX:I

    iput v1, v15, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    .line 167
    move-object/from16 v0, v16

    iget v1, v0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endY:I

    iput v1, v15, Landroidx/recyclerview/widget/DiffUtil$Range;->newListStart:I

    .line 168
    move-object/from16 v0, v17

    invoke-interface {v0, v15}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3b

    .line 154
    .end local v9    # "left":Landroidx/recyclerview/widget/DiffUtil$Range;
    .end local v15    # "right":Landroidx/recyclerview/widget/DiffUtil$Range;
    :cond_a3
    invoke-interface {v14}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    .line 153
    invoke-interface {v14, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/DiffUtil$Range;

    move-object v9, v1

    goto :goto_6f

    .line 170
    :cond_b1
    invoke-interface {v14, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3b

    .line 175
    .end local v13    # "range":Landroidx/recyclerview/widget/DiffUtil$Range;
    .end local v16    # "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    :cond_b5
    sget-object v1, Landroidx/recyclerview/widget/DiffUtil;->DIAGONAL_COMPARATOR:Ljava/util/Comparator;

    invoke-static {v3, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 177
    new-instance v1, Landroidx/recyclerview/widget/DiffUtil$DiffResult;

    .line 178
    invoke-virtual {v8}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->backingData()[I

    move-result-object v4

    invoke-virtual {v7}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->backingData()[I

    move-result-object v5

    move-object/from16 v2, p0

    move/from16 v6, p1

    invoke-direct/range {v1 .. v6}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;-><init>(Landroidx/recyclerview/widget/DiffUtil$Callback;Ljava/util/List;[I[IZ)V

    .line 177
    return-object v1
.end method

.method private static forward(Landroidx/recyclerview/widget/DiffUtil$Range;Landroidx/recyclerview/widget/DiffUtil$Callback;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;I)Landroidx/recyclerview/widget/DiffUtil$Snake;
    .registers 16
    .param p0, "range"    # Landroidx/recyclerview/widget/DiffUtil$Range;
    .param p1, "cb"    # Landroidx/recyclerview/widget/DiffUtil$Callback;
    .param p2, "forward"    # Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    .param p3, "backward"    # Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    .param p4, "d"    # I
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .prologue
    .line 217
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->oldSize()I

    move-result v9

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->newSize()I

    move-result v10

    sub-int/2addr v9, v10

    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    move-result v9

    rem-int/lit8 v9, v9, 0x2

    const/4 v10, 0x1

    if-ne v9, v10, :cond_5b

    const/4 v1, 0x1

    .line 218
    .local v1, "checkForSnake":Z
    :goto_13
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->oldSize()I

    move-result v9

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->newSize()I

    move-result v10

    sub-int v2, v9, v10

    .line 219
    .local v2, "delta":I
    neg-int v3, p4

    .local v3, "k":I
    :goto_1e
    if-gt v3, p4, :cond_93

    .line 226
    neg-int v9, p4

    if-eq v3, v9, :cond_33

    if-eq v3, p4, :cond_5d

    add-int/lit8 v9, v3, 0x1

    invoke-virtual {p2, v9}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v9

    add-int/lit8 v10, v3, -0x1

    invoke-virtual {p2, v10}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v10

    if-le v9, v10, :cond_5d

    .line 228
    :cond_33
    add-int/lit8 v9, v3, 0x1

    invoke-virtual {p2, v9}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v5

    .local v5, "startX":I
    move v7, v5

    .line 234
    .local v7, "x":I
    :goto_3a
    iget v9, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListStart:I

    iget v10, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    sub-int v10, v7, v10

    add-int/2addr v9, v10

    sub-int v8, v9, v3

    .line 235
    .local v8, "y":I
    if-eqz p4, :cond_47

    if-eq v7, v5, :cond_66

    :cond_47
    move v6, v8

    .line 237
    .local v6, "startY":I
    :goto_48
    iget v9, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    if-ge v7, v9, :cond_69

    iget v9, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListEnd:I

    if-ge v8, v9, :cond_69

    .line 239
    invoke-virtual {p1, v7, v8}, Landroidx/recyclerview/widget/DiffUtil$Callback;->areItemsTheSame(II)Z

    move-result v9

    if-eqz v9, :cond_69

    .line 240
    add-int/lit8 v7, v7, 0x1

    .line 241
    add-int/lit8 v8, v8, 0x1

    goto :goto_48

    .line 217
    .end local v1    # "checkForSnake":Z
    .end local v2    # "delta":I
    .end local v3    # "k":I
    .end local v5    # "startX":I
    .end local v6    # "startY":I
    .end local v7    # "x":I
    .end local v8    # "y":I
    :cond_5b
    const/4 v1, 0x0

    goto :goto_13

    .line 231
    .restart local v1    # "checkForSnake":Z
    .restart local v2    # "delta":I
    .restart local v3    # "k":I
    :cond_5d
    add-int/lit8 v9, v3, -0x1

    invoke-virtual {p2, v9}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v5

    .line 232
    .restart local v5    # "startX":I
    add-int/lit8 v7, v5, 0x1

    .restart local v7    # "x":I
    goto :goto_3a

    .line 235
    .restart local v8    # "y":I
    :cond_66
    add-int/lit8 v6, v8, -0x1

    goto :goto_48

    .line 244
    .restart local v6    # "startY":I
    :cond_69
    invoke-virtual {p2, v3, v7}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->set(II)V

    .line 245
    if-eqz v1, :cond_90

    .line 248
    sub-int v0, v2, v3

    .line 250
    .local v0, "backwardsK":I
    neg-int v9, p4

    add-int/lit8 v9, v9, 0x1

    if-lt v0, v9, :cond_90

    add-int/lit8 v9, p4, -0x1

    if-gt v0, v9, :cond_90

    .line 252
    invoke-virtual {p3, v0}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->get(I)I

    move-result v9

    if-gt v9, v7, :cond_90

    .line 254
    new-instance v4, Landroidx/recyclerview/widget/DiffUtil$Snake;

    invoke-direct {v4}, Landroidx/recyclerview/widget/DiffUtil$Snake;-><init>()V

    .line 255
    .local v4, "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    iput v5, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    .line 256
    iput v6, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    .line 257
    iput v7, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->endX:I

    .line 258
    iput v8, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->endY:I

    .line 259
    const/4 v9, 0x0

    iput-boolean v9, v4, Landroidx/recyclerview/widget/DiffUtil$Snake;->reverse:Z

    .line 264
    .end local v0    # "backwardsK":I
    .end local v4    # "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    .end local v5    # "startX":I
    .end local v6    # "startY":I
    .end local v7    # "x":I
    .end local v8    # "y":I
    :goto_8f
    return-object v4

    .line 219
    .restart local v5    # "startX":I
    .restart local v6    # "startY":I
    .restart local v7    # "x":I
    .restart local v8    # "y":I
    :cond_90
    add-int/lit8 v3, v3, 0x2

    goto :goto_1e

    .line 264
    .end local v5    # "startX":I
    .end local v6    # "startY":I
    .end local v7    # "x":I
    .end local v8    # "y":I
    :cond_93
    const/4 v4, 0x0

    goto :goto_8f
.end method

.method private static midPoint(Landroidx/recyclerview/widget/DiffUtil$Range;Landroidx/recyclerview/widget/DiffUtil$Callback;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;)Landroidx/recyclerview/widget/DiffUtil$Snake;
    .registers 11
    .param p0, "range"    # Landroidx/recyclerview/widget/DiffUtil$Range;
    .param p1, "cb"    # Landroidx/recyclerview/widget/DiffUtil$Callback;
    .param p2, "forward"    # Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    .param p3, "backward"    # Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .prologue
    const/4 v3, 0x0

    const/4 v6, 0x1

    .line 191
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->oldSize()I

    move-result v4

    if-lt v4, v6, :cond_e

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->newSize()I

    move-result v4

    if-ge v4, v6, :cond_10

    :cond_e
    move-object v2, v3

    .line 207
    :cond_f
    :goto_f
    return-object v2

    .line 194
    :cond_10
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->oldSize()I

    move-result v4

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Range;->newSize()I

    move-result v5

    add-int/2addr v4, v5

    add-int/lit8 v4, v4, 0x1

    div-int/lit8 v1, v4, 0x2

    .line 195
    .local v1, "max":I
    iget v4, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    invoke-virtual {p2, v6, v4}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->set(II)V

    .line 196
    iget v4, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    invoke-virtual {p3, v6, v4}, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->set(II)V

    .line 197
    const/4 v0, 0x0

    .local v0, "d":I
    :goto_28
    if-ge v0, v1, :cond_39

    .line 198
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/recyclerview/widget/DiffUtil;->forward(Landroidx/recyclerview/widget/DiffUtil$Range;Landroidx/recyclerview/widget/DiffUtil$Callback;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;I)Landroidx/recyclerview/widget/DiffUtil$Snake;

    move-result-object v2

    .line 199
    .local v2, "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    if-nez v2, :cond_f

    .line 202
    invoke-static {p0, p1, p2, p3, v0}, Landroidx/recyclerview/widget/DiffUtil;->backward(Landroidx/recyclerview/widget/DiffUtil$Range;Landroidx/recyclerview/widget/DiffUtil$Callback;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;Landroidx/recyclerview/widget/DiffUtil$CenteredArray;I)Landroidx/recyclerview/widget/DiffUtil$Snake;

    move-result-object v2

    .line 203
    if-nez v2, :cond_f

    .line 197
    add-int/lit8 v0, v0, 0x1

    goto :goto_28

    .end local v2    # "snake":Landroidx/recyclerview/widget/DiffUtil$Snake;
    :cond_39
    move-object v2, v3

    .line 207
    goto :goto_f
.end method

###### Class androidx.recyclerview.widget.DiffUtil.AnonymousClass1 (androidx.recyclerview.widget.DiffUtil$1)
.class Landroidx/recyclerview/widget/DiffUtil$1;
.super Ljava/lang/Object;
.source "DiffUtil.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator",
        "<",
        "Landroidx/recyclerview/widget/DiffUtil$Diagonal;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .registers 1

    .prologue
    .line 87
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Landroidx/recyclerview/widget/DiffUtil$Diagonal;Landroidx/recyclerview/widget/DiffUtil$Diagonal;)I
    .registers 5
    .param p1, "o1"    # Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .param p2, "o2"    # Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    .prologue
    .line 90
    iget v0, p1, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    iget v1, p2, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    sub-int/2addr v0, v1

    return v0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 4

    .prologue
    .line 87
    check-cast p1, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    check-cast p2, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    invoke-virtual {p0, p1, p2}, Landroidx/recyclerview/widget/DiffUtil$1;->compare(Landroidx/recyclerview/widget/DiffUtil$Diagonal;Landroidx/recyclerview/widget/DiffUtil$Diagonal;)I

    move-result v0

    return v0
.end method

###### Class androidx.recyclerview.widget.DiffUtil.Callback (androidx.recyclerview.widget.DiffUtil$Callback)
.class public abstract Landroidx/recyclerview/widget/DiffUtil$Callback;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Callback"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .prologue
    .line 332
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract areContentsTheSame(II)Z
.end method

.method public abstract areItemsTheSame(II)Z
.end method

.method public getChangePayload(II)Ljava/lang/Object;
    .registers 4
    .param p1, "oldItemPosition"    # I
    .param p2, "newItemPosition"    # I
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .prologue
    .line 396
    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract getNewListSize()I
.end method

.method public abstract getOldListSize()I
.end method

###### Class androidx.recyclerview.widget.DiffUtil.CenteredArray (androidx.recyclerview.widget.DiffUtil$CenteredArray)
.class Landroidx/recyclerview/widget/DiffUtil$CenteredArray;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "CenteredArray"
.end annotation


# instance fields
.field private final mData:[I

.field private final mMid:I


# direct methods
.method constructor <init>(I)V
    .registers 3
    .param p1, "size"    # I

    .prologue
    .line 1037
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1038
    new-array v0, p1, [I

    iput-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mData:[I

    .line 1039
    iget-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mData:[I

    array-length v0, v0

    div-int/lit8 v0, v0, 0x2

    iput v0, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mMid:I

    .line 1040
    return-void
.end method


# virtual methods
.method backingData()[I
    .registers 2

    .prologue
    .line 1047
    iget-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mData:[I

    return-object v0
.end method

.method public fill(I)V
    .registers 3
    .param p1, "value"    # I

    .prologue
    .line 1055
    iget-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mData:[I

    invoke-static {v0, p1}, Ljava/util/Arrays;->fill([II)V

    .line 1056
    return-void
.end method

.method get(I)I
    .registers 4
    .param p1, "index"    # I

    .prologue
    .line 1043
    iget-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mData:[I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mMid:I

    add-int/2addr v1, p1

    aget v0, v0, v1

    return v0
.end method

.method set(II)V
    .registers 5
    .param p1, "index"    # I
    .param p2, "value"    # I

    .prologue
    .line 1051
    iget-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mData:[I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$CenteredArray;->mMid:I

    add-int/2addr v1, p1

    aput p2, v0, v1

    .line 1052
    return-void
.end method

###### Class androidx.recyclerview.widget.DiffUtil.Diagonal (androidx.recyclerview.widget.DiffUtil$Diagonal)
.class Landroidx/recyclerview/widget/DiffUtil$Diagonal;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "Diagonal"
.end annotation


# instance fields
.field public final size:I

.field public final x:I

.field public final y:I


# direct methods
.method constructor <init>(III)V
    .registers 4
    .param p1, "x"    # I
    .param p2, "y"    # I
    .param p3, "size"    # I

    .prologue
    .line 481
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 482
    iput p1, p0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    .line 483
    iput p2, p0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->y:I

    .line 484
    iput p3, p0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->size:I

    .line 485
    return-void
.end method


# virtual methods
.method endX()I
    .registers 3

    .prologue
    .line 488
    iget v0, p0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->size:I

    add-int/2addr v0, v1

    return v0
.end method

.method endY()I
    .registers 3

    .prologue
    .line 492
    iget v0, p0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->y:I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->size:I

    add-int/2addr v0, v1

    return v0
.end method

###### Class androidx.recyclerview.widget.DiffUtil.DiffResult (androidx.recyclerview.widget.DiffUtil$DiffResult)
.class public Landroidx/recyclerview/widget/DiffUtil$DiffResult;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DiffResult"
.end annotation


# static fields
.field private static final FLAG_CHANGED:I = 0x2

.field private static final FLAG_MASK:I = 0xf

.field private static final FLAG_MOVED:I = 0xc

.field private static final FLAG_MOVED_CHANGED:I = 0x4

.field private static final FLAG_MOVED_NOT_CHANGED:I = 0x8

.field private static final FLAG_NOT_CHANGED:I = 0x1

.field private static final FLAG_OFFSET:I = 0x4

.field public static final NO_POSITION:I = -0x1


# instance fields
.field private final mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

.field private final mDetectMoves:Z

.field private final mDiagonals:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List",
            "<",
            "Landroidx/recyclerview/widget/DiffUtil$Diagonal;",
            ">;"
        }
    .end annotation
.end field

.field private final mNewItemStatuses:[I

.field private final mNewListSize:I

.field private final mOldItemStatuses:[I

.field private final mOldListSize:I


# direct methods
.method constructor <init>(Landroidx/recyclerview/widget/DiffUtil$Callback;Ljava/util/List;[I[IZ)V
    .registers 8
    .param p1, "callback"    # Landroidx/recyclerview/widget/DiffUtil$Callback;
    .param p3, "oldItemStatuses"    # [I
    .param p4, "newItemStatuses"    # [I
    .param p5, "detectMoves"    # Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/recyclerview/widget/DiffUtil$Callback;",
            "Ljava/util/List",
            "<",
            "Landroidx/recyclerview/widget/DiffUtil$Diagonal;",
            ">;[I[IZ)V"
        }
    .end annotation

    .prologue
    .local p2, "diagonals":Ljava/util/List;, "Ljava/util/List<Landroidx/recyclerview/widget/DiffUtil$Diagonal;>;"
    const/4 v1, 0x0

    .line 664
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 665
    iput-object p2, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    .line 666
    iput-object p3, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    .line 667
    iput-object p4, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewItemStatuses:[I

    .line 668
    iget-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 669
    iget-object v0, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewItemStatuses:[I

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 670
    iput-object p1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

    .line 671
    invoke-virtual {p1}, Landroidx/recyclerview/widget/DiffUtil$Callback;->getOldListSize()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldListSize:I

    .line 672
    invoke-virtual {p1}, Landroidx/recyclerview/widget/DiffUtil$Callback;->getNewListSize()I

    move-result v0

    iput v0, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewListSize:I

    .line 673
    iput-boolean p5, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDetectMoves:Z

    .line 674
    invoke-direct {p0}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->addEdgeDiagonals()V

    .line 675
    invoke-direct {p0}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->findMatchingItems()V

    .line 676
    return-void
.end method

.method private addEdgeDiagonals()V
    .registers 7

    .prologue
    const/4 v5, 0x0

    .line 683
    iget-object v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2d

    const/4 v0, 0x0

    .line 685
    .local v0, "first":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    :goto_a
    if-eqz v0, :cond_14

    iget v1, v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    if-nez v1, :cond_14

    iget v1, v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->y:I

    if-eqz v1, :cond_1e

    .line 686
    :cond_14
    iget-object v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    new-instance v2, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    invoke-direct {v2, v5, v5, v5}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;-><init>(III)V

    invoke-interface {v1, v5, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 689
    :cond_1e
    iget-object v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    new-instance v2, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    iget v3, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldListSize:I

    iget v4, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewListSize:I

    invoke-direct {v2, v3, v4, v5}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;-><init>(III)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 690
    return-void

    .line 683
    .end local v0    # "first":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    :cond_2d
    iget-object v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    move-object v0, v1

    goto :goto_a
.end method

.method private findMatchingAddition(I)V
    .registers 11
    .param p1, "posX"    # I

    .prologue
    .line 738
    const/4 v6, 0x0

    .line 739
    .local v6, "posY":I
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v3

    .line 740
    .local v3, "diagonalsSize":I
    const/4 v4, 0x0

    .local v4, "i":I
    :goto_8
    if-ge v4, v3, :cond_3c

    .line 741
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    invoke-interface {v7, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    .line 742
    .local v2, "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    :goto_12
    iget v7, v2, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->y:I

    if-ge v6, v7, :cond_42

    .line 744
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewItemStatuses:[I

    aget v7, v7, v6

    if-nez v7, :cond_3f

    .line 745
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

    invoke-virtual {v7, p1, v6}, Landroidx/recyclerview/widget/DiffUtil$Callback;->areItemsTheSame(II)Z

    move-result v5

    .line 746
    .local v5, "matching":Z
    if-eqz v5, :cond_3f

    .line 748
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

    invoke-virtual {v7, p1, v6}, Landroidx/recyclerview/widget/DiffUtil$Callback;->areContentsTheSame(II)Z

    move-result v1

    .line 749
    .local v1, "contentsMatching":Z
    if-eqz v1, :cond_3d

    const/16 v0, 0x8

    .line 752
    .local v0, "changeFlag":I
    :goto_2e
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    shl-int/lit8 v8, v6, 0x4

    or-int/2addr v8, v0

    aput v8, v7, p1

    .line 753
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewItemStatuses:[I

    shl-int/lit8 v8, p1, 0x4

    or-int/2addr v8, v0

    aput v8, v7, v6

    .line 761
    .end local v0    # "changeFlag":I
    .end local v1    # "contentsMatching":Z
    .end local v2    # "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .end local v5    # "matching":Z
    :cond_3c
    return-void

    .line 750
    .restart local v1    # "contentsMatching":Z
    .restart local v2    # "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .restart local v5    # "matching":Z
    :cond_3d
    const/4 v0, 0x4

    goto :goto_2e

    .line 757
    .end local v1    # "contentsMatching":Z
    .end local v5    # "matching":Z
    :cond_3f
    add-int/lit8 v6, v6, 0x1

    goto :goto_12

    .line 759
    :cond_42
    invoke-virtual {v2}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->endY()I

    move-result v6

    .line 740
    add-int/lit8 v4, v4, 0x1

    goto :goto_8
.end method

.method private findMatchingItems()V
    .registers 10

    .prologue
    .line 698
    iget-object v6, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_6
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    .line 699
    .local v1, "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    const/4 v2, 0x0

    .local v2, "offset":I
    :goto_13
    iget v7, v1, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->size:I

    if-ge v2, v7, :cond_6

    .line 700
    iget v7, v1, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    add-int v3, v7, v2

    .line 701
    .local v3, "posX":I
    iget v7, v1, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->y:I

    add-int v4, v7, v2

    .line 702
    .local v4, "posY":I
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

    invoke-virtual {v7, v3, v4}, Landroidx/recyclerview/widget/DiffUtil$Callback;->areContentsTheSame(II)Z

    move-result v5

    .line 703
    .local v5, "theSame":Z
    if-eqz v5, :cond_39

    const/4 v0, 0x1

    .line 704
    .local v0, "changeFlag":I
    :goto_28
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    shl-int/lit8 v8, v4, 0x4

    or-int/2addr v8, v0

    aput v8, v7, v3

    .line 705
    iget-object v7, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewItemStatuses:[I

    shl-int/lit8 v8, v3, 0x4

    or-int/2addr v8, v0

    aput v8, v7, v4

    .line 699
    add-int/lit8 v2, v2, 0x1

    goto :goto_13

    .line 703
    .end local v0    # "changeFlag":I
    :cond_39
    const/4 v0, 0x2

    goto :goto_28

    .line 709
    .end local v1    # "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .end local v2    # "offset":I
    .end local v3    # "posX":I
    .end local v4    # "posY":I
    .end local v5    # "theSame":Z
    :cond_3b
    iget-boolean v6, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDetectMoves:Z

    if-eqz v6, :cond_42

    .line 712
    invoke-direct {p0}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->findMoveMatches()V

    .line 714
    :cond_42
    return-void
.end method

.method private findMoveMatches()V
    .registers 5

    .prologue
    .line 718
    const/4 v1, 0x0

    .line 719
    .local v1, "posX":I
    iget-object v2, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_28

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    .line 720
    .local v0, "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    :goto_13
    iget v3, v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    if-ge v1, v3, :cond_23

    .line 721
    iget-object v3, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    aget v3, v3, v1

    if-nez v3, :cond_20

    .line 723
    invoke-direct {p0, v1}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->findMatchingAddition(I)V

    .line 725
    :cond_20
    add-int/lit8 v1, v1, 0x1

    goto :goto_13

    .line 728
    :cond_23
    invoke-virtual {v0}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->endX()I

    move-result v1

    .line 729
    goto :goto_7

    .line 730
    .end local v0    # "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    :cond_28
    return-void
.end method

.method private static getPostponedUpdate(Ljava/util/Collection;IZ)Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    .registers 7
    .param p1, "posInList"    # I
    .param p2, "removal"    # Z
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection",
            "<",
            "Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;",
            ">;IZ)",
            "Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;"
        }
    .end annotation

    .prologue
    .line 975
    .local p0, "postponedUpdates":Ljava/util/Collection;, "Ljava/util/Collection<Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;>;"
    const/4 v1, 0x0

    .line 976
    .local v1, "postponedUpdate":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    .line 977
    .local v0, "itr":Ljava/util/Iterator;, "Ljava/util/Iterator<Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;>;"
    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1d

    .line 978
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;

    .line 979
    .local v2, "update":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    iget v3, v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->posInOwnerList:I

    if-ne v3, p1, :cond_5

    iget-boolean v3, v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->removal:Z

    if-ne v3, p2, :cond_5

    .line 980
    move-object v1, v2

    .line 981
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 985
    .end local v2    # "update":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    :cond_1d
    :goto_1d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_39

    .line 987
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;

    .line 988
    .restart local v2    # "update":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    if-eqz p2, :cond_32

    .line 989
    iget v3, v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->currentPos:I

    add-int/lit8 v3, v3, -0x1

    iput v3, v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->currentPos:I

    goto :goto_1d

    .line 991
    :cond_32
    iget v3, v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->currentPos:I

    add-int/lit8 v3, v3, 0x1

    iput v3, v2, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->currentPos:I

    goto :goto_1d

    .line 994
    .end local v2    # "update":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    :cond_39
    return-object v1
.end method


# virtual methods
.method public convertNewPositionToOld(I)I
    .registers 6
    .param p1, "newListPosition"    # I
        .annotation build Landroidx/annotation/IntRange;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 795
    if-ltz p1, :cond_6

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewListSize:I

    if-lt p1, v1, :cond_2b

    .line 796
    :cond_6
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Index out of bounds - passed position = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", new list size = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget v3, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewListSize:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 799
    :cond_2b
    iget-object v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewItemStatuses:[I

    aget v0, v1, p1

    .line 800
    .local v0, "status":I
    and-int/lit8 v1, v0, 0xf

    if-nez v1, :cond_35

    .line 801
    const/4 v1, -0x1

    .line 803
    :goto_34
    return v1

    :cond_35
    shr-int/lit8 v1, v0, 0x4

    goto :goto_34
.end method

.method public convertOldPositionToNew(I)I
    .registers 6
    .param p1, "oldListPosition"    # I
        .annotation build Landroidx/annotation/IntRange;
            from = 0x0L
        .end annotation
    .end param

    .prologue
    .line 773
    if-ltz p1, :cond_6

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldListSize:I

    if-lt p1, v1, :cond_2b

    .line 774
    :cond_6
    new-instance v1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Index out of bounds - passed position = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ", old list size = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget v3, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldListSize:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 777
    :cond_2b
    iget-object v1, p0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    aget v0, v1, p1

    .line 778
    .local v0, "status":I
    and-int/lit8 v1, v0, 0xf

    if-nez v1, :cond_35

    .line 779
    const/4 v1, -0x1

    .line 781
    :goto_34
    return v1

    :cond_35
    shr-int/lit8 v1, v0, 0x4

    goto :goto_34
.end method

.method public dispatchUpdatesTo(Landroidx/recyclerview/widget/ListUpdateCallback;)V
    .registers 25
    .param p1, "updateCallback"    # Landroidx/recyclerview/widget/ListUpdateCallback;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .prologue
    .line 855
    move-object/from16 v0, p1

    instance-of v0, v0, Landroidx/recyclerview/widget/BatchingListUpdateCallback;

    move/from16 v20, v0

    if-eqz v20, :cond_88

    move-object/from16 v3, p1

    .line 856
    check-cast v3, Landroidx/recyclerview/widget/BatchingListUpdateCallback;

    .line 868
    .local v3, "batchingCallback":Landroidx/recyclerview/widget/BatchingListUpdateCallback;
    :goto_c
    move-object/from16 v0, p0

    iget v5, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldListSize:I

    .line 870
    .local v5, "currentListSize":I
    new-instance v16, Ljava/util/ArrayDeque;

    invoke-direct/range {v16 .. v16}, Ljava/util/ArrayDeque;-><init>()V

    .line 872
    .local v16, "postponedUpdates":Ljava/util/Collection;, "Ljava/util/Collection<Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;>;"
    move-object/from16 v0, p0

    iget v13, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldListSize:I

    .line 873
    .local v13, "posX":I
    move-object/from16 v0, p0

    iget v14, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewListSize:I

    .line 877
    .local v14, "posY":I
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    move-object/from16 v20, v0

    invoke-interface/range {v20 .. v20}, Ljava/util/List;->size()I

    move-result v20

    add-int/lit8 v7, v20, -0x1

    .local v7, "diagonalIndex":I
    :goto_29
    if-ltz v7, :cond_15b

    .line 878
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mDiagonals:Ljava/util/List;

    move-object/from16 v20, v0

    move-object/from16 v0, v20

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    .line 879
    .local v6, "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    invoke-virtual {v6}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->endX()I

    move-result v8

    .line 880
    .local v8, "endX":I
    invoke-virtual {v6}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->endY()I

    move-result v9

    .line 884
    .local v9, "endY":I
    :cond_41
    :goto_41
    if-le v13, v8, :cond_b6

    .line 885
    add-int/lit8 v13, v13, -0x1

    .line 887
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    move-object/from16 v20, v0

    aget v17, v20, v13

    .line 888
    .local v17, "status":I
    and-int/lit8 v20, v17, 0xc

    if-eqz v20, :cond_ac

    .line 889
    shr-int/lit8 v11, v17, 0x4

    .line 891
    .local v11, "newPos":I
    const/16 v20, 0x0

    move-object/from16 v0, v16

    move/from16 v1, v20

    invoke-static {v0, v11, v1}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->getPostponedUpdate(Ljava/util/Collection;IZ)Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;

    move-result-object v15

    .line 893
    .local v15, "postponedUpdate":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    if-eqz v15, :cond_93

    .line 895
    iget v0, v15, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->currentPos:I

    move/from16 v20, v0

    sub-int v18, v5, v20

    .line 896
    .local v18, "updatedNewPos":I
    add-int/lit8 v20, v18, -0x1

    move/from16 v0, v20

    invoke-virtual {v3, v13, v0}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->onMoved(II)V

    .line 897
    and-int/lit8 v20, v17, 0x4

    if-eqz v20, :cond_41

    .line 898
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

    move-object/from16 v20, v0

    move-object/from16 v0, v20

    invoke-virtual {v0, v13, v11}, Landroidx/recyclerview/widget/DiffUtil$Callback;->getChangePayload(II)Ljava/lang/Object;

    move-result-object v4

    .line 899
    .local v4, "changePayload":Ljava/lang/Object;
    add-int/lit8 v20, v18, -0x1

    const/16 v21, 0x1

    move/from16 v0, v20

    move/from16 v1, v21

    invoke-virtual {v3, v0, v1, v4}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->onChanged(IILjava/lang/Object;)V

    goto :goto_41

    .line 858
    .end local v3    # "batchingCallback":Landroidx/recyclerview/widget/BatchingListUpdateCallback;
    .end local v4    # "changePayload":Ljava/lang/Object;
    .end local v5    # "currentListSize":I
    .end local v6    # "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .end local v7    # "diagonalIndex":I
    .end local v8    # "endX":I
    .end local v9    # "endY":I
    .end local v11    # "newPos":I
    .end local v13    # "posX":I
    .end local v14    # "posY":I
    .end local v15    # "postponedUpdate":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    .end local v16    # "postponedUpdates":Ljava/util/Collection;, "Ljava/util/Collection<Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;>;"
    .end local v17    # "status":I
    .end local v18    # "updatedNewPos":I
    :cond_88
    new-instance v3, Landroidx/recyclerview/widget/BatchingListUpdateCallback;

    move-object/from16 v0, p1

    invoke-direct {v3, v0}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;-><init>(Landroidx/recyclerview/widget/ListUpdateCallback;)V

    .line 862
    .restart local v3    # "batchingCallback":Landroidx/recyclerview/widget/BatchingListUpdateCallback;
    move-object/from16 p1, v3

    goto/16 :goto_c

    .line 903
    .restart local v5    # "currentListSize":I
    .restart local v6    # "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .restart local v7    # "diagonalIndex":I
    .restart local v8    # "endX":I
    .restart local v9    # "endY":I
    .restart local v11    # "newPos":I
    .restart local v13    # "posX":I
    .restart local v14    # "posY":I
    .restart local v15    # "postponedUpdate":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    .restart local v16    # "postponedUpdates":Ljava/util/Collection;, "Ljava/util/Collection<Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;>;"
    .restart local v17    # "status":I
    :cond_93
    new-instance v20, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;

    sub-int v21, v5, v13

    add-int/lit8 v21, v21, -0x1

    const/16 v22, 0x1

    move-object/from16 v0, v20

    move/from16 v1, v21

    move/from16 v2, v22

    invoke-direct {v0, v13, v1, v2}, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;-><init>(IIZ)V

    move-object/from16 v0, v16

    move-object/from16 v1, v20

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_41

    .line 911
    .end local v11    # "newPos":I
    .end local v15    # "postponedUpdate":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    :cond_ac
    const/16 v20, 0x1

    move/from16 v0, v20

    invoke-virtual {v3, v13, v0}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->onRemoved(II)V

    .line 912
    add-int/lit8 v5, v5, -0x1

    goto :goto_41

    .line 915
    .end local v17    # "status":I
    :cond_b6
    :goto_b6
    if-le v14, v9, :cond_11a

    .line 916
    add-int/lit8 v14, v14, -0x1

    .line 918
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mNewItemStatuses:[I

    move-object/from16 v20, v0

    aget v17, v20, v14

    .line 919
    .restart local v17    # "status":I
    and-int/lit8 v20, v17, 0xc

    if-eqz v20, :cond_110

    .line 922
    shr-int/lit8 v12, v17, 0x4

    .line 924
    .local v12, "oldPos":I
    const/16 v20, 0x1

    move-object/from16 v0, v16

    move/from16 v1, v20

    invoke-static {v0, v12, v1}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->getPostponedUpdate(Ljava/util/Collection;IZ)Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;

    move-result-object v15

    .line 927
    .restart local v15    # "postponedUpdate":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    if-nez v15, :cond_eb

    .line 929
    new-instance v20, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;

    sub-int v21, v5, v13

    const/16 v22, 0x0

    move-object/from16 v0, v20

    move/from16 v1, v21

    move/from16 v2, v22

    invoke-direct {v0, v14, v1, v2}, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;-><init>(IIZ)V

    move-object/from16 v0, v16

    move-object/from16 v1, v20

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_b6

    .line 938
    :cond_eb
    iget v0, v15, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->currentPos:I

    move/from16 v20, v0

    sub-int v20, v5, v20

    add-int/lit8 v19, v20, -0x1

    .line 939
    .local v19, "updatedOldPos":I
    move/from16 v0, v19

    invoke-virtual {v3, v0, v13}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->onMoved(II)V

    .line 940
    and-int/lit8 v20, v17, 0x4

    if-eqz v20, :cond_b6

    .line 941
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

    move-object/from16 v20, v0

    move-object/from16 v0, v20

    invoke-virtual {v0, v12, v14}, Landroidx/recyclerview/widget/DiffUtil$Callback;->getChangePayload(II)Ljava/lang/Object;

    move-result-object v4

    .line 942
    .restart local v4    # "changePayload":Ljava/lang/Object;
    const/16 v20, 0x1

    move/from16 v0, v20

    invoke-virtual {v3, v13, v0, v4}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->onChanged(IILjava/lang/Object;)V

    goto :goto_b6

    .line 947
    .end local v4    # "changePayload":Ljava/lang/Object;
    .end local v12    # "oldPos":I
    .end local v15    # "postponedUpdate":Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
    .end local v19    # "updatedOldPos":I
    :cond_110
    const/16 v20, 0x1

    move/from16 v0, v20

    invoke-virtual {v3, v13, v0}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->onInserted(II)V

    .line 948
    add-int/lit8 v5, v5, 0x1

    goto :goto_b6

    .line 952
    .end local v17    # "status":I
    :cond_11a
    iget v13, v6, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    .line 953
    iget v14, v6, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->y:I

    .line 954
    const/4 v10, 0x0

    .local v10, "i":I
    :goto_11f
    iget v0, v6, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->size:I

    move/from16 v20, v0

    move/from16 v0, v20

    if-ge v10, v0, :cond_153

    .line 956
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mOldItemStatuses:[I

    move-object/from16 v20, v0

    aget v20, v20, v13

    and-int/lit8 v20, v20, 0xf

    const/16 v21, 0x2

    move/from16 v0, v20

    move/from16 v1, v21

    if-ne v0, v1, :cond_14c

    .line 957
    move-object/from16 v0, p0

    iget-object v0, v0, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->mCallback:Landroidx/recyclerview/widget/DiffUtil$Callback;

    move-object/from16 v20, v0

    move-object/from16 v0, v20

    invoke-virtual {v0, v13, v14}, Landroidx/recyclerview/widget/DiffUtil$Callback;->getChangePayload(II)Ljava/lang/Object;

    move-result-object v4

    .line 958
    .restart local v4    # "changePayload":Ljava/lang/Object;
    const/16 v20, 0x1

    move/from16 v0, v20

    invoke-virtual {v3, v13, v0, v4}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->onChanged(IILjava/lang/Object;)V

    .line 960
    .end local v4    # "changePayload":Ljava/lang/Object;
    :cond_14c
    add-int/lit8 v13, v13, 0x1

    .line 961
    add-int/lit8 v14, v14, 0x1

    .line 954
    add-int/lit8 v10, v10, 0x1

    goto :goto_11f

    .line 964
    :cond_153
    iget v13, v6, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->x:I

    .line 965
    iget v14, v6, Landroidx/recyclerview/widget/DiffUtil$Diagonal;->y:I

    .line 877
    add-int/lit8 v7, v7, -0x1

    goto/16 :goto_29

    .line 967
    .end local v6    # "diagonal":Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .end local v8    # "endX":I
    .end local v9    # "endY":I
    .end local v10    # "i":I
    :cond_15b
    invoke-virtual {v3}, Landroidx/recyclerview/widget/BatchingListUpdateCallback;->dispatchLastEvent()V

    .line 968
    return-void
.end method

.method public dispatchUpdatesTo(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V
    .registers 3
    .param p1, "adapter"    # Landroidx/recyclerview/widget/RecyclerView$Adapter;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .prologue
    .line 840
    new-instance v0, Landroidx/recyclerview/widget/AdapterListUpdateCallback;

    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/AdapterListUpdateCallback;-><init>(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/DiffUtil$DiffResult;->dispatchUpdatesTo(Landroidx/recyclerview/widget/ListUpdateCallback;)V

    .line 841
    return-void
.end method

###### Class androidx.recyclerview.widget.DiffUtil.ItemCallback (androidx.recyclerview.widget.DiffUtil$ItemCallback)
.class public abstract Landroidx/recyclerview/widget/DiffUtil$ItemCallback;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "ItemCallback"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .prologue
    .line 409
    .local p0, "this":Landroidx/recyclerview/widget/DiffUtil$ItemCallback;, "Landroidx/recyclerview/widget/DiffUtil$ItemCallback<TT;>;"
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract areContentsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)Z"
        }
    .end annotation
.end method

.method public abstract areItemsTheSame(Ljava/lang/Object;Ljava/lang/Object;)Z
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)Z"
        }
    .end annotation
.end method

.method public getChangePayload(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 468
    .local p0, "this":Landroidx/recyclerview/widget/DiffUtil$ItemCallback;, "Landroidx/recyclerview/widget/DiffUtil$ItemCallback<TT;>;"
    .local p1, "oldItem":Ljava/lang/Object;, "TT;"
    .local p2, "newItem":Ljava/lang/Object;, "TT;"
    const/4 v0, 0x0

    return-object v0
.end method

###### Class androidx.recyclerview.widget.DiffUtil.PostponedUpdate (androidx.recyclerview.widget.DiffUtil$PostponedUpdate)
.class Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "PostponedUpdate"
.end annotation


# instance fields
.field currentPos:I

.field posInOwnerList:I

.field removal:Z


# direct methods
.method constructor <init>(IIZ)V
    .registers 4
    .param p1, "posInOwnerList"    # I
    .param p2, "currentPos"    # I
    .param p3, "removal"    # Z

    .prologue
    .line 1021
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1022
    iput p1, p0, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->posInOwnerList:I

    .line 1023
    iput p2, p0, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->currentPos:I

    .line 1024
    iput-boolean p3, p0, Landroidx/recyclerview/widget/DiffUtil$PostponedUpdate;->removal:Z

    .line 1025
    return-void
.end method

###### Class androidx.recyclerview.widget.DiffUtil.Range (androidx.recyclerview.widget.DiffUtil$Range)
.class Landroidx/recyclerview/widget/DiffUtil$Range;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "Range"
.end annotation


# instance fields
.field newListEnd:I

.field newListStart:I

.field oldListEnd:I

.field oldListStart:I


# direct methods
.method public constructor <init>()V
    .registers 1

    .prologue
    .line 577
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 578
    return-void
.end method

.method public constructor <init>(IIII)V
    .registers 5
    .param p1, "oldListStart"    # I
    .param p2, "oldListEnd"    # I
    .param p3, "newListStart"    # I
    .param p4, "newListEnd"    # I

    .prologue
    .line 580
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 581
    iput p1, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    .line 582
    iput p2, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    .line 583
    iput p3, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListStart:I

    .line 584
    iput p4, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListEnd:I

    .line 585
    return-void
.end method


# virtual methods
.method newSize()I
    .registers 3

    .prologue
    .line 592
    iget v0, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListEnd:I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->newListStart:I

    sub-int/2addr v0, v1

    return v0
.end method

.method oldSize()I
    .registers 3

    .prologue
    .line 588
    iget v0, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListEnd:I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Range;->oldListStart:I

    sub-int/2addr v0, v1

    return v0
.end method

###### Class androidx.recyclerview.widget.DiffUtil.Snake (androidx.recyclerview.widget.DiffUtil$Snake)
.class Landroidx/recyclerview/widget/DiffUtil$Snake;
.super Ljava/lang/Object;
.source "DiffUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/DiffUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "Snake"
.end annotation


# instance fields
.field public endX:I

.field public endY:I

.field public reverse:Z

.field public startX:I

.field public startY:I


# direct methods
.method constructor <init>()V
    .registers 1

    .prologue
    .line 501
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method diagonalSize()I
    .registers 4

    .prologue
    .line 536
    iget v0, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endX:I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    sub-int/2addr v0, v1

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endY:I

    iget v2, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    return v0
.end method

.method hasAdditionOrRemoval()Z
    .registers 4

    .prologue
    .line 528
    iget v0, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endY:I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    sub-int/2addr v0, v1

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endX:I

    iget v2, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    sub-int/2addr v1, v2

    if-eq v0, v1, :cond_e

    const/4 v0, 0x1

    :goto_d
    return v0

    :cond_e
    const/4 v0, 0x0

    goto :goto_d
.end method

.method isAddition()Z
    .registers 4

    .prologue
    .line 532
    iget v0, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endY:I

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    sub-int/2addr v0, v1

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endX:I

    iget v2, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    sub-int/2addr v1, v2

    if-le v0, v1, :cond_e

    const/4 v0, 0x1

    :goto_d
    return v0

    :cond_e
    const/4 v0, 0x0

    goto :goto_d
.end method

.method toDiagonal()Landroidx/recyclerview/widget/DiffUtil$Diagonal;
    .registers 6
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    .prologue
    .line 545
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Snake;->hasAdditionOrRemoval()Z

    move-result v0

    if-eqz v0, :cond_3e

    .line 546
    iget-boolean v0, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->reverse:Z

    if-eqz v0, :cond_18

    .line 548
    new-instance v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    iget v2, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Snake;->diagonalSize()I

    move-result v3

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;-><init>(III)V

    .line 559
    :goto_17
    return-object v0

    .line 551
    :cond_18
    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Snake;->isAddition()Z

    move-result v0

    if-eqz v0, :cond_2e

    .line 552
    new-instance v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    iget v2, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Snake;->diagonalSize()I

    move-result v3

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;-><init>(III)V

    goto :goto_17

    .line 554
    :cond_2e
    new-instance v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    add-int/lit8 v1, v1, 0x1

    iget v2, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    invoke-virtual {p0}, Landroidx/recyclerview/widget/DiffUtil$Snake;->diagonalSize()I

    move-result v3

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;-><init>(III)V

    goto :goto_17

    .line 559
    :cond_3e
    new-instance v0, Landroidx/recyclerview/widget/DiffUtil$Diagonal;

    iget v1, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    iget v2, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startY:I

    iget v3, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->endX:I

    iget v4, p0, Landroidx/recyclerview/widget/DiffUtil$Snake;->startX:I

    sub-int/2addr v3, v4

    invoke-direct {v0, v1, v2, v3}, Landroidx/recyclerview/widget/DiffUtil$Diagonal;-><init>(III)V

    goto :goto_17
.end method
