###### Class androidx.media3.common.GlTextureInfo (androidx.media3.common.GlTextureInfo)
.class public final Landroidx/media3/common/GlTextureInfo;
.super Ljava/lang/Object;
.source "GlTextureInfo.java"


# static fields
.field public static final UNSET:Landroidx/media3/common/GlTextureInfo;


# instance fields
.field public final fboId:I

.field public final height:I

.field public final rboId:I

.field public final texId:I

.field public final width:I


# direct methods
.method static constructor <clinit>()V
    .registers 7

    .line 25
    new-instance v6, Landroidx/media3/common/GlTextureInfo;

    const/4 v1, -0x1

    const/4 v2, -0x1

    const/4 v3, -0x1

    const/4 v4, -0x1

    const/4 v5, -0x1

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Landroidx/media3/common/GlTextureInfo;-><init>(IIIII)V

    sput-object v6, Landroidx/media3/common/GlTextureInfo;->UNSET:Landroidx/media3/common/GlTextureInfo;

    return-void
.end method

.method public constructor <init>(IIIII)V
    .registers 6

    .line 65
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/common/GlTextureInfo;->texId:I

    iput p2, p0, Landroidx/media3/common/GlTextureInfo;->fboId:I

    iput p3, p0, Landroidx/media3/common/GlTextureInfo;->rboId:I

    iput p4, p0, Landroidx/media3/common/GlTextureInfo;->width:I

    iput p5, p0, Landroidx/media3/common/GlTextureInfo;->height:I

    return-void
.end method


# virtual methods
.method public release()V
    .registers 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation

    iget v0, p0, Landroidx/media3/common/GlTextureInfo;->texId:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_8

    .line 76
    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->deleteTexture(I)V

    :cond_8
    iget v0, p0, Landroidx/media3/common/GlTextureInfo;->fboId:I

    if-eq v0, v1, :cond_f

    .line 79
    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->deleteFbo(I)V

    :cond_f
    iget v0, p0, Landroidx/media3/common/GlTextureInfo;->rboId:I

    if-eq v0, v1, :cond_16

    .line 82
    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->deleteRbo(I)V

    :cond_16
    return-void
.end method
