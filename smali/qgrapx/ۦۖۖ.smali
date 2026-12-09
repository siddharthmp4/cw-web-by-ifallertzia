###### Class qgrapx.C0040 (qgrapx.ۦۖۖ)
.class public Lqgrapx/ۦۖۖ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "AuthVerifyActivity.java"


# instance fields
.field final synthetic ۦۙۢ:Lcom/careerwillapp/ABhi/AuthVerifyActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/AuthVerifyActivity;)V
    .registers 2

    .line 376
    iput-object p1, p0, Lqgrapx/ۦۖۖ;->ۦۙۢ:Lcom/careerwillapp/ABhi/AuthVerifyActivity;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;
    .registers 5

    int-to-float p1, p1

    .line 376
    invoke-virtual {p0, p1}, Lqgrapx/ۦۖۖ;->setCornerRadius(F)V

    invoke-virtual {p0, p2, p3}, Lqgrapx/ۦۖۖ;->setStroke(II)V

    invoke-virtual {p0, p4}, Lqgrapx/ۦۖۖ;->setColor(I)V

    return-object p0
.end method
