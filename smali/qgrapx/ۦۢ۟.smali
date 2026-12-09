###### Class qgrapx.C0227 (qgrapx.ۦۢ۟)
.class Lqgrapx/ۦۢ۟;
.super Landroid/graphics/drawable/GradientDrawable;
.source "ProfileFragmentActivity.java"


# instance fields
.field final synthetic ۥۥۗۥ:Lqgrapx/ۦۢۨ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۢۨ;)V
    .registers 2

    .line 488
    iput-object p1, p0, Lqgrapx/ۦۢ۟;->ۥۥۗۥ:Lqgrapx/ۦۢۨ;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(II)Landroid/graphics/drawable/GradientDrawable;
    .registers 3

    int-to-float p1, p1

    .line 488
    invoke-virtual {p0, p1}, Lqgrapx/ۦۢ۟;->setCornerRadius(F)V

    invoke-virtual {p0, p2}, Lqgrapx/ۦۢ۟;->setColor(I)V

    return-object p0
.end method
