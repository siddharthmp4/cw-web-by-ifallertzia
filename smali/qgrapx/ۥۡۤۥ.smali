###### Class qgrapx.ViewOnClickListenerC0032 (qgrapx.ۥۡۤۥ)
.class Lqgrapx/ۥۡۤۥ;
.super Ljava/lang/Object;
.source "Media3Helper.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic ۥۢۧۥ:Lqgrapx/ۦۜۘ;

.field private ۦۦۖۥ:I

.field private ۦۦۘۥ:[Ljava/lang/String;

.field private ۦۦۙۥ:[I


# direct methods
.method public static synthetic $r8$lambda$ePy1sHCzhsDyJAyqlavaW645QVs(Lqgrapx/ۥۡۤۥ;)V
    .registers 1

    invoke-direct {p0}, Lqgrapx/ۥۡۤۥ;->ۦۖۙ()V

    return-void
.end method

.method constructor <init>(Lqgrapx/ۦۜۘ;)V
    .registers 4

    .line 406
    iput-object p1, p0, Lqgrapx/ۥۡۤۥ;->ۥۢۧۥ:Lqgrapx/ۦۜۘ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 407
    iput p1, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۖۥ:I

    const/4 p1, 0x2

    .line 408
    new-array p1, p1, [I

    const/4 v0, 0x1

    const/4 v1, 0x3

    .line 410
    aput v1, p1, v0

    iput-object p1, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۙۥ:[I

    .line 413
    const-string p1, "Ex0S"

    invoke-static {p1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 414
    const-string v0, "Ex0KYQ=="

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    filled-new-array {p1, v0}, [Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۘۥ:[Ljava/lang/String;

    return-void
.end method

.method private synthetic ۦۖۙ()V
    .registers 4

    .line 421
    iget-object v0, p0, Lqgrapx/ۥۡۤۥ;->ۥۢۧۥ:Lqgrapx/ۦۜۘ;

    invoke-static {v0}, Lqgrapx/ۦۜۘ;->ۥۡ۬ۥ(Lqgrapx/ۦۜۘ;)Landroidx/media3/ui/PlayerView;

    move-result-object v0

    iget-object v1, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۙۥ:[I

    iget v2, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۖۥ:I

    aget v1, v1, v2

    invoke-virtual {v0, v1}, Landroidx/media3/ui/PlayerView;->setResizeMode(I)V

    .line 422
    iget-object v0, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۘۥ:[Ljava/lang/String;

    iget v1, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۖۥ:I

    aget-object v0, v0, v1

    invoke-static {v0}, Lqgrapx/ۥ;->ۥ(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 419
    iget p1, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۖۥ:I

    add-int/lit8 p1, p1, 0x1

    iget-object v0, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۙۥ:[I

    array-length v0, v0

    rem-int/2addr p1, v0

    iput p1, p0, Lqgrapx/ۥۡۤۥ;->ۦۦۖۥ:I

    .line 420
    new-instance p1, Lqgrapx/ۥۡۤۥ$$ExternalSyntheticLambda0;

    invoke-direct {p1, p0}, Lqgrapx/ۥۡۤۥ$$ExternalSyntheticLambda0;-><init>(Lqgrapx/ۥۡۤۥ;)V

    invoke-static {p1}, Lqgrapx/ۥ;->ۥ(Ljava/lang/Runnable;)V

    return-void
.end method

###### Class qgrapx.RunnableC0426$$ExternalSyntheticLambda0 (qgrapx.ۥۡۤۥ$$ExternalSyntheticLambda0)
.class public final synthetic Lqgrapx/ۥۡۤۥ$$ExternalSyntheticLambda0;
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
.field public final synthetic f$0:Lqgrapx/ۥۡۤۥ;


# direct methods
.method public synthetic constructor <init>(Lqgrapx/ۥۡۤۥ;)V
    .registers 2

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqgrapx/ۥۡۤۥ$$ExternalSyntheticLambda0;->f$0:Lqgrapx/ۥۡۤۥ;

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 2

    .line 0
    iget-object v0, p0, Lqgrapx/ۥۡۤۥ$$ExternalSyntheticLambda0;->f$0:Lqgrapx/ۥۡۤۥ;

    invoke-static {v0}, Lqgrapx/ۥۡۤۥ;->$r8$lambda$ePy1sHCzhsDyJAyqlavaW645QVs(Lqgrapx/ۥۡۤۥ;)V

    return-void
.end method
