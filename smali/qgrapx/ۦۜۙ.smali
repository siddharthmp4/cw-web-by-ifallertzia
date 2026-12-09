###### Class qgrapx.ViewOnTouchListenerC0151 (qgrapx.ۦۜۙ)
.class Lqgrapx/ۦۜۙ;
.super Ljava/lang/Object;
.source "Media3Helper.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field private final ۥۡۖۥ:F

.field final synthetic ۥۡۘۥ:Lqgrapx/ۦۜۘ;

.field private ۥۧۥ:Z

.field private ۥ۫ۥ:Z

.field private ۦۤۖۥ:J

.field private ۦۤۘۥ:Landroid/os/Handler;

.field private final ۦۤۙۥ:F


# direct methods
.method public static synthetic $r8$lambda$rqk5ISFdkfvNYN7U5X_XEoPYJyc(Lqgrapx/ۦۜۙ;)V
    .registers 1

    invoke-direct {p0}, Lqgrapx/ۦۜۙ;->ۦۖ۟()V

    return-void
.end method

.method public static synthetic $r8$lambda$zBBoKh0mgELLU7wJ-7SRKa8YI_U(Lqgrapx/ۦۜۙ;)V
    .registers 1

    invoke-direct {p0}, Lqgrapx/ۦۜۙ;->ۦۖۙ()V

    return-void
.end method

.method constructor <init>(Lqgrapx/ۦۜۘ;)V
    .registers 4

    .line 199
    iput-object p1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 203
    iput-wide v0, p0, Lqgrapx/ۦۜۙ;->ۦۤۖۥ:J

    const/4 p1, 0x0

    .line 204
    iput-boolean p1, p0, Lqgrapx/ۦۜۙ;->ۥۧۥ:Z

    .line 205
    iput-boolean p1, p0, Lqgrapx/ۦۜۙ;->ۥ۫ۥ:Z

    const/high16 p1, 0x3f800000    # 1.0f

    .line 206
    iput p1, p0, Lqgrapx/ۦۜۙ;->ۥۡۖۥ:F

    const/high16 p1, 0x40000000    # 2.0f

    .line 207
    iput p1, p0, Lqgrapx/ۦۜۙ;->ۦۤۙۥ:F

    .line 208
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lqgrapx/ۦۜۙ;->ۦۤۘۥ:Landroid/os/Handler;

    return-void
.end method

.method private synthetic ۦۖۙ()V
    .registers 3

    const/4 v0, 0x1

    .line 221
    iput-boolean v0, p0, Lqgrapx/ۦۜۙ;->ۥۧۥ:Z

    .line 222
    iget-object v0, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    const/high16 v1, 0x40000000    # 2.0f

    invoke-static {v0, v1}, Lqgrapx/ۦۜۘ;->ۥ(Lqgrapx/ۦۜۘ;F)V

    .line 223
    iget-object v0, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    const/4 v1, 0x7

    invoke-static {v0, v1}, Lqgrapx/ۦۜۘ;->ۥ(Lqgrapx/ۦۜۘ;I)V

    .line 224
    iget-object v0, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lqgrapx/ۦۜۘ;->ۦۖ۫(Z)V

    return-void
.end method

.method private synthetic ۦۖ۟()V
    .registers 3

    .line 251
    iget-boolean v0, p0, Lqgrapx/ۦۜۙ;->ۥ۫ۥ:Z

    if-nez v0, :cond_f

    .line 252
    iget-object v0, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    invoke-static {v0}, Lqgrapx/ۦۜۘ;->ۦۖۨ(Lqgrapx/ۦۜۘ;)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lqgrapx/ۦۜۘ;->ۦۖ۫(Z)V

    :cond_f
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .registers 15

    .line 212
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result p1

    .line 213
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    .line 215
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_92

    if-eq v1, v3, :cond_14

    goto/16 :goto_a2

    .line 229
    :cond_14
    iget-object v1, p0, Lqgrapx/ۦۜۙ;->ۦۤۘۥ:Landroid/os/Handler;

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 231
    iget-boolean v1, p0, Lqgrapx/ۦۜۙ;->ۥۧۥ:Z

    if-eqz v1, :cond_2c

    .line 232
    iget-object p1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    const/high16 p2, 0x3f800000    # 1.0f

    invoke-static {p1, p2}, Lqgrapx/ۦۜۘ;->ۥ(Lqgrapx/ۦۜۘ;F)V

    .line 233
    iget-object p1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    const/4 p2, 0x3

    invoke-static {p1, p2}, Lqgrapx/ۦۜۘ;->ۥ(Lqgrapx/ۦۜۘ;I)V

    return v3

    .line 237
    :cond_2c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    .line 238
    iget-wide v6, p0, Lqgrapx/ۦۜۙ;->ۦۤۖۥ:J

    sub-long v6, v4, v6

    const-wide/16 v8, 0xc8

    cmp-long v1, v6, v8

    if-gtz v1, :cond_82

    .line 239
    iput-boolean v3, p0, Lqgrapx/ۦۜۙ;->ۥ۫ۥ:Z

    float-to-double v6, v0

    int-to-double v8, p1

    const-wide v10, 0x3fd3333333333333L    # 0.3

    mul-double v10, v10, v8

    .line 240
    const-string p1, "ZGQ1"

    cmpg-double v1, v6, v10

    if-gez v1, :cond_5e

    .line 241
    iget-object v1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    invoke-static {v1}, Lqgrapx/ۦۜۘ;->ۥ(Lqgrapx/ۦۜۘ;)V

    .line 242
    iget-object v1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p2

    invoke-static {p1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, v0, p2, p1, v3}, Lqgrapx/ۦۜۘ;->ۥ(Lqgrapx/ۦۜۘ;FFLjava/lang/String;Z)V

    goto :goto_8f

    :cond_5e
    const-wide v10, 0x3fe6666666666666L    # 0.7

    mul-double v8, v8, v10

    cmpl-double v1, v6, v8

    if-lez v1, :cond_7c

    .line 244
    iget-object v1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    invoke-static {v1}, Lqgrapx/ۦۜۘ;->ۦۢۥ(Lqgrapx/ۦۜۘ;)V

    .line 245
    iget-object v1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result p2

    invoke-static {p1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, v0, p2, p1, v2}, Lqgrapx/ۦۜۘ;->ۥ(Lqgrapx/ۦۜۘ;FFLjava/lang/String;Z)V

    goto :goto_8f

    .line 247
    :cond_7c
    iget-object p1, p0, Lqgrapx/ۦۜۙ;->ۥۡۘۥ:Lqgrapx/ۦۜۘ;

    invoke-static {p1}, Lqgrapx/ۦۜۘ;->ۦۖ۫(Lqgrapx/ۦۜۘ;)V

    goto :goto_8f

    .line 250
    :cond_82
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    new-instance p2, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda1;

    invoke-direct {p2, p0}, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda1;-><init>(Lqgrapx/ۦۜۙ;)V

    invoke-virtual {p1, p2, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 256
    :goto_8f
    iput-wide v4, p0, Lqgrapx/ۦۜۙ;->ۦۤۖۥ:J

    goto :goto_a2

    .line 217
    :cond_92
    iput-boolean v2, p0, Lqgrapx/ۦۜۙ;->ۥۧۥ:Z

    .line 218
    iput-boolean v2, p0, Lqgrapx/ۦۜۙ;->ۥ۫ۥ:Z

    .line 220
    iget-object p1, p0, Lqgrapx/ۦۜۙ;->ۦۤۘۥ:Landroid/os/Handler;

    new-instance p2, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda0;

    invoke-direct {p2, p0}, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda0;-><init>(Lqgrapx/ۦۜۙ;)V

    const-wide/16 v0, 0x1f4

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :goto_a2
    return v3
.end method

###### Class qgrapx.RunnableC0432$$ExternalSyntheticLambda0 (qgrapx.ۦۜۙ$$ExternalSyntheticLambda0)
.class public final synthetic Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Lcom/android/tools/r8/annotations/SynthesizedClassV2;
    apiLevel = -0x2
    kind = 0x12
    versionHash = "58e1befcef90c64cc6d403d58c95352586f3f4919e4e23215f3f69a97b1a49c4"
.end annotation


# instance fields
.field public final synthetic f$0:Lqgrapx/ۦۜۙ;


# direct methods
.method public synthetic constructor <init>(Lqgrapx/ۦۜۙ;)V
    .registers 2

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda0;->f$0:Lqgrapx/ۦۜۙ;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 2

    .line 0
    iget-object v0, p0, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda0;->f$0:Lqgrapx/ۦۜۙ;

    invoke-static {v0}, Lqgrapx/ۦۜۙ;->$r8$lambda$zBBoKh0mgELLU7wJ-7SRKa8YI_U(Lqgrapx/ۦۜۙ;)V

    return-void
.end method

###### Class qgrapx.RunnableC0433$$ExternalSyntheticLambda1 (qgrapx.ۦۜۙ$$ExternalSyntheticLambda1)
.class public final synthetic Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation build Lcom/android/tools/r8/annotations/SynthesizedClassV2;
    apiLevel = -0x2
    kind = 0x12
    versionHash = "58e1befcef90c64cc6d403d58c95352586f3f4919e4e23215f3f69a97b1a49c4"
.end annotation


# instance fields
.field public final synthetic f$0:Lqgrapx/ۦۜۙ;


# direct methods
.method public synthetic constructor <init>(Lqgrapx/ۦۜۙ;)V
    .registers 2

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda1;->f$0:Lqgrapx/ۦۜۙ;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 2

    .line 0
    iget-object v0, p0, Lqgrapx/ۦۜۙ$$ExternalSyntheticLambda1;->f$0:Lqgrapx/ۦۜۙ;

    invoke-static {v0}, Lqgrapx/ۦۜۙ;->$r8$lambda$rqk5ISFdkfvNYN7U5X_XEoPYJyc(Lqgrapx/ۦۜۙ;)V

    return-void
.end method
