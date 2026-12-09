###### Class qgrapx.C0215 (qgrapx.ۦۡۦ)
.class Lqgrapx/ۦۡۦ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "PhysicsActivity.java"


# instance fields
.field final synthetic ۥۤۘۥ:Lqgrapx/ۦۢۙ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۢۙ;)V
    .registers 2

    .line 522
    iput-object p1, p0, Lqgrapx/ۦۡۦ;->ۥۤۘۥ:Lqgrapx/ۦۢۙ;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    int-to-float p1, p1

    .line 522
    invoke-virtual {p0, p1}, Lqgrapx/ۦۡۦ;->setCornerRadius(F)V

    invoke-virtual {p0, p2, p3}, Lqgrapx/ۦۡۦ;->setStroke(II)V

    invoke-virtual {p0, p4}, Lqgrapx/ۦۡۦ;->setColor(I)V

    return-object p0
.end method
