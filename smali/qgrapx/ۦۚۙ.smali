###### Class qgrapx.ViewOnClickListenerC0115 (qgrapx.ۦۚۙ)
.class public Lqgrapx/ۦۚۙ;
.super Ljava/lang/Object;
.source "LecturesActivity.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic ۦۨۛ:Lcom/careerwillapp/ABhi/LecturesActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/LecturesActivity;)V
    .registers 2

    .line 142
    iput-object p1, p0, Lqgrapx/ۦۚۙ;->ۦۨۛ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 145
    iget-object p1, p0, Lqgrapx/ۦۚۙ;->ۦۨۛ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-virtual {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->onBackPressed()V

    return-void
.end method
