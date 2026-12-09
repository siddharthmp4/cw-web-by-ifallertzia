###### Class qgrapx.C0263 (qgrapx.ۦۤ۬ۥ)
.class Lqgrapx/ۦۤ۬ۥ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "PhysicsActivity.java"


# instance fields
.field final synthetic ۦۧۘۥ:Lqgrapx/ۦۢۙ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۢۙ;)V
    .registers 2

    .line 520
    iput-object p1, p0, Lqgrapx/ۦۤ۬ۥ;->ۦۧۘۥ:Lqgrapx/ۦۢۙ;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    int-to-float p1, p1

    .line 520
    invoke-virtual {p0, p1}, Lqgrapx/ۦۤ۬ۥ;->setCornerRadius(F)V

    invoke-virtual {p0, p2, p3}, Lqgrapx/ۦۤ۬ۥ;->setStroke(II)V

    invoke-virtual {p0, p4}, Lqgrapx/ۦۤ۬ۥ;->setColor(I)V

    return-object p0
.end method
