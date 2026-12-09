###### Class qgrapx.C0082 (qgrapx.ۦۘۜ)
.class Lqgrapx/ۦۘۜ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "DppPdfFragmentActivity.java"


# instance fields
.field final synthetic ۦ۠ۤ:Lqgrapx/ۦۘۧ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۘۧ;)V
    .registers 2

    .line 377
    iput-object p1, p0, Lqgrapx/ۦۘۜ;->ۦ۠ۤ:Lqgrapx/ۦۘۧ;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    int-to-float p1, p1

    .line 377
    invoke-virtual {p0, p1}, Lqgrapx/ۦۘۜ;->setCornerRadius(F)V

    invoke-virtual {p0, p2, p3}, Lqgrapx/ۦۘۜ;->setStroke(II)V

    invoke-virtual {p0, p4}, Lqgrapx/ۦۘۜ;->setColor(I)V

    return-object p0
.end method
