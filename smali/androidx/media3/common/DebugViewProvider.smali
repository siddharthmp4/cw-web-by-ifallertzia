###### Class androidx.media3.common.DebugViewProvider (androidx.media3.common.DebugViewProvider)
.class public interface abstract Landroidx/media3/common/DebugViewProvider;
.super Ljava/lang/Object;
.source "DebugViewProvider.java"


# static fields
.field public static final NONE:Landroidx/media3/common/DebugViewProvider;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 31
    new-instance v0, Landroidx/media3/common/DebugViewProvider$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Landroidx/media3/common/DebugViewProvider$$ExternalSyntheticLambda0;-><init>()V

    sput-object v0, Landroidx/media3/common/DebugViewProvider;->NONE:Landroidx/media3/common/DebugViewProvider;

    return-void
.end method

.method public static synthetic lambda$static$0(II)Landroid/view/SurfaceView;
    .registers 2

    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public abstract getDebugPreviewSurfaceView(II)Landroid/view/SurfaceView;
.end method

###### Class androidx.media3.common.DebugViewProvider$$ExternalSyntheticLambda0 (androidx.media3.common.DebugViewProvider$$ExternalSyntheticLambda0)
.class public final synthetic Landroidx/media3/common/DebugViewProvider$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroidx/media3/common/DebugViewProvider;


# direct methods
.method public synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getDebugPreviewSurfaceView(II)Landroid/view/SurfaceView;
    .registers 3

    invoke-static {p1, p2}, Landroidx/media3/common/DebugViewProvider;->lambda$static$0(II)Landroid/view/SurfaceView;

    move-result-object p1

    return-object p1
.end method
