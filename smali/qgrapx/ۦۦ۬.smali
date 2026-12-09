###### Class qgrapx.C0302 (qgrapx.ۦۦ۬)
.class Lqgrapx/ۦۦ۬;
.super Landroid/graphics/drawable/GradientDrawable;
.source "SigninActivity.java"


# instance fields
.field final synthetic ۥۨۖۥ:Lqgrapx/ۦۧۘ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۧۘ;)V
    .registers 2

    .line 295
    iput-object p1, p0, Lqgrapx/ۦۦ۬;->ۥۨۖۥ:Lqgrapx/ۦۧۘ;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(II)Landroid/graphics/drawable/GradientDrawable;
    .registers 3

    int-to-float p1, p1

    .line 295
    invoke-virtual {p0, p1}, Lqgrapx/ۦۦ۬;->setCornerRadius(F)V

    invoke-virtual {p0, p2}, Lqgrapx/ۦۦ۬;->setColor(I)V

    return-object p0
.end method
