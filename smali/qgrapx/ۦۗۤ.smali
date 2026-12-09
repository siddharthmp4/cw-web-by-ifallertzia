###### Class qgrapx.C0069 (qgrapx.ۦۗۤ)
.class Lqgrapx/ۦۗۤ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "BatchChaptersActivity.java"


# instance fields
.field final synthetic ۥۘۥ:Lqgrapx/ۦۥۥ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۥۥ;)V
    .registers 2

    .line 406
    iput-object p1, p0, Lqgrapx/ۦۗۤ;->ۥۘۥ:Lqgrapx/ۦۥۥ;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    int-to-float p1, p1

    .line 406
    invoke-virtual {p0, p1}, Lqgrapx/ۦۗۤ;->setCornerRadius(F)V

    invoke-virtual {p0, p2, p3}, Lqgrapx/ۦۗۤ;->setStroke(II)V

    invoke-virtual {p0, p4}, Lqgrapx/ۦۗۤ;->setColor(I)V

    return-object p0
.end method
