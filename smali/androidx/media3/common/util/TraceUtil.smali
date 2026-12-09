###### Class androidx.media3.common.util.TraceUtil (androidx.media3.common.util.TraceUtil)
.class public final Landroidx/media3/common/util/TraceUtil;
.super Ljava/lang/Object;
.source "TraceUtil.java"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static beginSection(Ljava/lang/String;)V
    .registers 1

    .line 38
    invoke-static {p0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    return-void
.end method

.method public static endSection()V
    .registers 0

    .line 49
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void
.end method
