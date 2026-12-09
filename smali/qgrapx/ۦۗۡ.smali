###### Class qgrapx.C0067 (qgrapx.ۦۗۡ)
.class Lqgrapx/ۦۗۡ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "BatchChaptersActivity.java"


# instance fields
.field final synthetic ۦۛ۟:Lqgrapx/ۦۥۥ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۥۥ;)V
    .registers 2

    .line 411
    iput-object p1, p0, Lqgrapx/ۦۗۡ;->ۦۛ۟:Lqgrapx/ۦۥۥ;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(II)Landroid/graphics/drawable/GradientDrawable;
    .registers 3

    int-to-float p1, p1

    .line 411
    invoke-virtual {p0, p1}, Lqgrapx/ۦۗۡ;->setCornerRadius(F)V

    invoke-virtual {p0, p2}, Lqgrapx/ۦۗۡ;->setColor(I)V

    return-object p0
.end method
