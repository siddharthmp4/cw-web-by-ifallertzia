###### Class qgrapx.C0273 (qgrapx.ۦۥۜ)
.class public Lqgrapx/ۦۥۜ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "SearchActivity.java"


# instance fields
.field final synthetic ۥۦۖۥ:Lcom/careerwillapp/ABhi/SearchActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/SearchActivity;)V
    .registers 2

    .line 273
    iput-object p1, p0, Lqgrapx/ۦۥۜ;->ۥۦۖۥ:Lcom/careerwillapp/ABhi/SearchActivity;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    int-to-float p1, p1

    .line 273
    invoke-virtual {p0, p1}, Lqgrapx/ۦۥۜ;->setCornerRadius(F)V

    invoke-virtual {p0, p2, p3}, Lqgrapx/ۦۥۜ;->setStroke(II)V

    invoke-virtual {p0, p4}, Lqgrapx/ۦۥۜ;->setColor(I)V

    return-object p0
.end method
