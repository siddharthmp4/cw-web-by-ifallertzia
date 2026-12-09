###### Class qgrapx.C0127 (qgrapx.ۦۚۨ)
.class public Lqgrapx/ۦۚۨ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "HomeActivity.java"


# instance fields
.field final synthetic ۦۥ۠:Lcom/careerwillapp/ABhi/HomeActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/HomeActivity;)V
    .registers 2

    .line 341
    iput-object p1, p0, Lqgrapx/ۦۚۨ;->ۦۥ۠:Lcom/careerwillapp/ABhi/HomeActivity;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(II)Landroid/graphics/drawable/GradientDrawable;
    .registers 3

    int-to-float p1, p1

    .line 341
    invoke-virtual {p0, p1}, Lqgrapx/ۦۚۨ;->setCornerRadius(F)V

    invoke-virtual {p0, p2}, Lqgrapx/ۦۚۨ;->setColor(I)V

    return-object p0
.end method
