###### Class qgrapx.C0286 (qgrapx.ۦۦۗ)
.class public Lqgrapx/ۦۦۗ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "SettingsActivity.java"


# instance fields
.field final synthetic ۥۦ۬ۥ:Lcom/careerwillapp/ABhi/SettingsActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/SettingsActivity;)V
    .registers 2

    .line 511
    iput-object p1, p0, Lqgrapx/ۦۦۗ;->ۥۦ۬ۥ:Lcom/careerwillapp/ABhi/SettingsActivity;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    int-to-float p1, p1

    .line 511
    invoke-virtual {p0, p1}, Lqgrapx/ۦۦۗ;->setCornerRadius(F)V

    invoke-virtual {p0, p2, p3}, Lqgrapx/ۦۦۗ;->setStroke(II)V

    invoke-virtual {p0, p4}, Lqgrapx/ۦۦۗ;->setColor(I)V

    return-object p0
.end method
