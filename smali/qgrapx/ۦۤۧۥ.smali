###### Class qgrapx.C0257 (qgrapx.ۦۤۧۥ)
.class Lqgrapx/ۦۤۧۥ;
.super Ljava/lang/Object;
.source "Media3Helper.java"

# interfaces
.implements Landroidx/media3/ui/PlayerView$FullscreenButtonClickListener;


# instance fields
.field final synthetic ۥۢۦۥ:Lqgrapx/ۦۜۘ;


# direct methods
.method public static synthetic $r8$lambda$Jda7ZwOefWwbODGG2Gm3Anvan00(Lqgrapx/ۦۤۧۥ;Z)V
    .registers 2

    invoke-direct {p0, p1}, Lqgrapx/ۦۤۧۥ;->ۦۖ۬(Z)V

    return-void
.end method

.method constructor <init>(Lqgrapx/ۦۜۘ;)V
    .registers 2

    .line 601
    iput-object p1, p0, Lqgrapx/ۦۤۧۥ;->ۥۢۦۥ:Lqgrapx/ۦۜۘ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private synthetic ۦۖ۬(Z)V
    .registers 3

    if-eqz p1, :cond_c

    .line 606
    iget-object p1, p0, Lqgrapx/ۦۤۧۥ;->ۥۢۦۥ:Lqgrapx/ۦۜۘ;

    invoke-static {p1}, Lqgrapx/ۦۜۘ;->ۥۡ۬ۥ(Lqgrapx/ۦۜۘ;)Landroidx/media3/ui/PlayerView;

    move-result-object v0

    invoke-virtual {p1, v0}, Lqgrapx/ۦۜۘ;->ۥ(Landroid/view/View;)V

    return-void

    .line 608
    :cond_c
    iget-object p1, p0, Lqgrapx/ۦۤۧۥ;->ۥۢۦۥ:Lqgrapx/ۦۜۘ;

    invoke-virtual {p1}, Lqgrapx/ۦۜۘ;->ۦۖۥ()V

    return-void
.end method


# virtual methods
.method public onFullscreenButtonClick(Z)V
    .registers 3

    .line 604
    new-instance v0, Lqgrapx/ۦۤۧۥ$$ExternalSyntheticLambda0;

    invoke-direct {v0, p0, p1}, Lqgrapx/ۦۤۧۥ$$ExternalSyntheticLambda0;-><init>(Lqgrapx/ۦۤۧۥ;Z)V

    invoke-static {v0}, Lqgrapx/ۥ;->ۥ(Ljava/lang/Runnable;)V

    return-void
.end method

###### Class qgrapx.RunnableC0434$$ExternalSyntheticLambda0 (qgrapx.ۦۤۧۥ$$ExternalSyntheticLambda0)
.class public final synthetic Lqgrapx/ۦۤۧۥ$$ExternalSyntheticLambda0;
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
.field public final synthetic f$0:Lqgrapx/ۦۤۧۥ;

.field public final synthetic f$1:Z


# direct methods
.method public synthetic constructor <init>(Lqgrapx/ۦۤۧۥ;Z)V
    .registers 3

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lqgrapx/ۦۤۧۥ$$ExternalSyntheticLambda0;->f$0:Lqgrapx/ۦۤۧۥ;

    iput-boolean p2, p0, Lqgrapx/ۦۤۧۥ$$ExternalSyntheticLambda0;->f$1:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .registers 3

    .line 0
    iget-object v0, p0, Lqgrapx/ۦۤۧۥ$$ExternalSyntheticLambda0;->f$0:Lqgrapx/ۦۤۧۥ;

    iget-boolean v1, p0, Lqgrapx/ۦۤۧۥ$$ExternalSyntheticLambda0;->f$1:Z

    invoke-static {v0, v1}, Lqgrapx/ۦۤۧۥ;->$r8$lambda$Jda7ZwOefWwbODGG2Gm3Anvan00(Lqgrapx/ۦۤۧۥ;Z)V

    return-void
.end method
