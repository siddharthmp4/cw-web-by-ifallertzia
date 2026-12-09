###### Class qgrapx.C0025 (qgrapx.ۥ)
.class public Lqgrapx/ۥ;
.super Ljava/lang/Object;
.source "AndroidUtilities.java"


# static fields
.field public static final ۥ:Ljava/lang/String;

.field public static ۥۡ۬ۥ:Landroid/view/animation/AccelerateInterpolator;

.field public static ۦۖۘ:I

.field private static ۦۖۙ:Landroid/widget/Toast;

.field public static ۦۖۚ:Z

.field public static ۦۖۛ:I

.field public static ۦۖ۠:Landroid/view/animation/OvershootInterpolator;

.field public static final ۦۖۡ:Landroid/graphics/RectF;

.field public static ۦۖۢ:Landroid/view/animation/DecelerateInterpolator;

.field public static ۦۖۤ:Landroid/graphics/Point;

.field public static ۦۖۥ:Landroid/util/DisplayMetrics;

.field public static final ۦۖۦ:Landroid/graphics/Rect;

.field public static ۦۖۧ:F

.field public static final ۦۖۨ:Ljava/lang/String;

.field public static final ۦۖ۫:Ljava/lang/String;

.field public static final ۦۖ۬:Ljava/lang/String;

.field private static final ۦۡۥ:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Ljava/lang/String;",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation
.end field

.field public static final ۦۢۥ:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const-string v0, "MzsoWUt6JitIXDwhKwNMITI="

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lqgrapx/ۥ;->ۥ:Ljava/lang/String;

    const-string v0, "MzsoWUt6JitIXDwhK0RMNDgvThYhICA="

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lqgrapx/ۥ;->ۦۢۥ:Ljava/lang/String;

    const-string v0, "MzsoWUt6JitCVjp6Mlle"

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lqgrapx/ۥ;->ۦۖ۫:Ljava/lang/String;

    const-string v0, "MzsoWUt6OTFyWjo4IgNMITI="

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lqgrapx/ۥ;->ۦۖۨ:Ljava/lang/String;

    const-string v0, "MzsoWUt6NylYSjwxNHJWMCMZT1c5MGhZTDM="

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lqgrapx/ۥ;->ۦۖ۬:Ljava/lang/String;

    .line 157
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۦۖۢ:Landroid/view/animation/DecelerateInterpolator;

    .line 158
    new-instance v0, Landroid/view/animation/AccelerateInterpolator;

    invoke-direct {v0}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۥۡ۬ۥ:Landroid/view/animation/AccelerateInterpolator;

    .line 159
    new-instance v0, Landroid/view/animation/OvershootInterpolator;

    invoke-direct {v0}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۦۖ۠:Landroid/view/animation/OvershootInterpolator;

    .line 161
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۦۖۡ:Landroid/graphics/RectF;

    .line 162
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۦۖۦ:Landroid/graphics/Rect;

    const/high16 v0, 0x3f800000    # 1.0f

    .line 164
    sput v0, Lqgrapx/ۥ;->ۦۖۧ:F

    .line 165
    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    .line 166
    new-instance v0, Landroid/util/DisplayMetrics;

    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۦۖۥ:Landroid/util/DisplayMetrics;

    const/4 v0, 0x0

    .line 169
    sput v0, Lqgrapx/ۥ;->ۦۖۛ:I

    .line 170
    sput v0, Lqgrapx/ۥ;->ۦۖۘ:I

    .line 409
    new-instance v0, Ljava/util/Hashtable;

    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    sput-object v0, Lqgrapx/ۥ;->ۦۡۥ:Ljava/util/Hashtable;

    return-void
.end method

.method public static ۥ(F)I
    .registers 3

    const/4 v0, 0x0

    cmpl-float v0, p0, v0

    if-nez v0, :cond_7

    const/4 p0, 0x0

    return p0

    .line 319
    :cond_7
    sget v0, Lqgrapx/ۥ;->ۦۖۧ:F

    mul-float v0, v0, p0

    float-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-int p0, v0

    return p0
.end method

.method public static ۥ(Landroid/content/Context;)I
    .registers 5

    .line 208
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "JiAnWU0mCyRMSgo8I0RfPSA="

    invoke-static {v1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "MT0rSFY="

    invoke-static {v2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "NDoiX1c8MA=="

    invoke-static {v3}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-lez v0, :cond_25

    .line 209
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p0

    return p0

    :cond_25
    const/4 p0, 0x0

    return p0
.end method

.method public static ۥ(Landroid/content/Context;Landroid/content/res/Configuration;)V
    .registers 6

    .line 219
    const-string v0, " "

    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    sput v1, Lqgrapx/ۥ;->ۦۖۧ:F

    if-nez p1, :cond_18

    .line 222
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    .line 225
    :cond_18
    iget v1, p1, Landroid/content/res/Configuration;->keyboard:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_22

    iget v1, p1, Landroid/content/res/Configuration;->hardKeyboardHidden:I

    if-ne v1, v2, :cond_22

    goto :goto_23

    :cond_22
    const/4 v2, 0x0

    :goto_23
    sput-boolean v2, Lqgrapx/ۥ;->ۦۖۚ:Z

    .line 226
    const-string v1, "Ij0oSVci"

    invoke-static {v1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/view/WindowManager;

    if-eqz p0, :cond_43

    .line 228
    invoke-interface {p0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p0

    if-eqz p0, :cond_43

    .line 230
    sget-object v1, Lqgrapx/ۥ;->ۦۖۥ:Landroid/util/DisplayMetrics;

    invoke-virtual {p0, v1}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 231
    sget-object v1, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    invoke-virtual {p0, v1}, Landroid/view/Display;->getSize(Landroid/graphics/Point;)V

    .line 234
    :cond_43
    iget p0, p1, Landroid/content/res/Configuration;->screenWidthDp:I

    const/4 v1, 0x3

    if-eqz p0, :cond_64

    .line 235
    iget p0, p1, Landroid/content/res/Configuration;->screenWidthDp:I

    int-to-float p0, p0

    sget v2, Lqgrapx/ۥ;->ۦۖۧ:F

    mul-float p0, p0, v2

    float-to-double v2, p0

    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v2

    double-to-int p0, v2

    .line 236
    sget-object v2, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    iget v2, v2, Landroid/graphics/Point;->x:I

    sub-int/2addr v2, p0

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v2

    if-le v2, v1, :cond_64

    .line 237
    sget-object v2, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    iput p0, v2, Landroid/graphics/Point;->x:I

    .line 240
    :cond_64
    iget p0, p1, Landroid/content/res/Configuration;->screenHeightDp:I

    if-eqz p0, :cond_84

    .line 241
    iget p0, p1, Landroid/content/res/Configuration;->screenHeightDp:I

    int-to-float p0, p0

    sget p1, Lqgrapx/ۥ;->ۦۖۧ:F

    mul-float p0, p0, p1

    float-to-double p0, p0

    invoke-static {p0, p1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide p0

    double-to-int p0, p0

    .line 242
    sget-object p1, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    iget p1, p1, Landroid/graphics/Point;->y:I

    sub-int/2addr p1, p0

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    if-le p1, v1, :cond_84

    .line 243
    sget-object p1, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    iput p0, p1, Landroid/graphics/Point;->y:I

    .line 246
    :cond_84
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "ITkjXks0MyNeGDE9NV1UNC1mXlEvMWYQGA=="

    invoke-static {p1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object p1, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    iget p1, p1, Landroid/graphics/Point;->x:I

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p1, Lqgrapx/ۥ;->ۦۖۤ:Landroid/graphics/Point;

    iget p1, p1, Landroid/graphics/Point;->y:I

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p1, Lqgrapx/ۥ;->ۦۖۥ:Landroid/util/DisplayMetrics;

    iget p1, p1, Landroid/util/DisplayMetrics;->xdpi:F

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string p1, "LQ=="

    invoke-static {p1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object p1, Lqgrapx/ۥ;->ۦۖۥ:Landroid/util/DisplayMetrics;

    iget p1, p1, Landroid/util/DisplayMetrics;->ydpi:F

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lqgrapx/ۦۙۡ;->ۦۖ۫(Ljava/lang/String;)V
    :try_end_c1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_c1} :catch_c2

    return-void

    :catch_c2
    move-exception p0

    .line 248
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "ITkjXks0MyNeGA=="

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lqgrapx/ۦۙۡ;->ۦۖ۫(Ljava/lang/String;)V

    return-void
.end method

.method public static ۥ(Ljava/lang/Runnable;)V
    .registers 3

    const-wide/16 v0, 0x0

    .line 777
    invoke-static {p0, v0, v1}, Lqgrapx/ۥ;->ۥ(Ljava/lang/Runnable;J)V

    return-void
.end method

.method public static ۥ(Ljava/lang/Runnable;J)V
    .registers 6

    .line 781
    sget-object v0, Lcom/careerwillapp/ABhi/MadxABhiApp;->ۦۨۤ:Landroid/os/Handler;

    if-nez v0, :cond_5

    return-void

    :cond_5
    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-nez v2, :cond_11

    .line 785
    sget-object p1, Lcom/careerwillapp/ABhi/MadxABhiApp;->ۦۨۤ:Landroid/os/Handler;

    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 787
    :cond_11
    sget-object v0, Lcom/careerwillapp/ABhi/MadxABhiApp;->ۦۨۤ:Landroid/os/Handler;

    invoke-virtual {v0, p0, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public static ۥ(Ljava/lang/String;)V
    .registers 3

    .line 442
    sget-object v0, Lqgrapx/ۥ;->ۦۖۙ:Landroid/widget/Toast;

    if-nez v0, :cond_e

    .line 443
    sget-object v0, Lcom/careerwillapp/ABhi/MadxABhiApp;->ۦۨ۫:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, p0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object p0

    sput-object p0, Lqgrapx/ۥ;->ۦۖۙ:Landroid/widget/Toast;

    goto :goto_11

    .line 445
    :cond_e
    invoke-virtual {v0, p0}, Landroid/widget/Toast;->setText(Ljava/lang/CharSequence;)V

    .line 447
    :goto_11
    sget-object p0, Lqgrapx/ۥ;->ۦۖۙ:Landroid/widget/Toast;

    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    return-void
.end method
