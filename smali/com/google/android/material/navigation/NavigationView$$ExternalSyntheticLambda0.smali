###### Class com.google.android.material.navigation.NavigationView$$ExternalSyntheticLambda0 (com.google.android.material.navigation.NavigationView$$ExternalSyntheticLambda0)
.class public final synthetic Lcom/google/android/material/navigation/NavigationView$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/google/android/material/canvas/CanvasCompat$CanvasOperation;


# annotations
.annotation build Lcom/android/tools/r8/annotations/SynthesizedClassV2;
    apiLevel = -0x2
    kind = 0x15
    versionHash = "1f8e13343363e049817a9dcb5497db709a24997414e94a91798e0e92dd49259e"
.end annotation


# instance fields
.field public final synthetic f$0:Lcom/google/android/material/navigation/NavigationView;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/navigation/NavigationView;)V
    .registers 2

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/material/navigation/NavigationView$$ExternalSyntheticLambda0;->f$0:Lcom/google/android/material/navigation/NavigationView;

    return-void
.end method


# virtual methods
.method public final run(Landroid/graphics/Canvas;)V
    .registers 3

    .line 0
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView$$ExternalSyntheticLambda0;->f$0:Lcom/google/android/material/navigation/NavigationView;

    invoke-virtual {v0, p1}, Lcom/google/android/material/navigation/NavigationView;->lambda$dispatchDraw$0$com-google-android-material-navigation-NavigationView(Landroid/graphics/Canvas;)V

    return-void
.end method
