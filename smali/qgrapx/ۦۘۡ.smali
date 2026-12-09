###### Class qgrapx.C0085 (qgrapx.ۦۘۡ)
.class public Lqgrapx/ۦۘۡ;
.super Landroid/graphics/drawable/GradientDrawable;
.source "ExpiredActivity.java"


# instance fields
.field final synthetic ۦ۠ۛ:Lcom/careerwillapp/ABhi/ExpiredActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/ExpiredActivity;)V
    .registers 2

    .line 100
    iput-object p1, p0, Lqgrapx/ۦۘۡ;->ۦ۠ۛ:Lcom/careerwillapp/ABhi/ExpiredActivity;

    invoke-direct {p0}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    return-void
.end method


# virtual methods
.method public ۥ(II)Landroid/graphics/drawable/GradientDrawable;
    .registers 3

    int-to-float p1, p1

    .line 100
    invoke-virtual {p0, p1}, Lqgrapx/ۦۘۡ;->setCornerRadius(F)V

    invoke-virtual {p0, p2}, Lqgrapx/ۦۘۡ;->setColor(I)V

    return-object p0
.end method
