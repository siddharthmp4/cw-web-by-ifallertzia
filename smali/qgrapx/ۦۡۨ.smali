###### Class qgrapx.ViewOnSystemUiVisibilityChangeListenerC0217 (qgrapx.ۦۡۨ)
.class public Lqgrapx/ۦۡۨ;
.super Ljava/lang/Object;
.source "PlayerActivity.java"

# interfaces
.implements Landroid/view/View$OnSystemUiVisibilityChangeListener;


# instance fields
.field final synthetic ۦۦۛۥ:Lcom/careerwillapp/ABhi/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/PlayerActivity;)V
    .registers 2

    .line 142
    iput-object p1, p0, Lqgrapx/ۦۡۨ;->ۦۦۛۥ:Lcom/careerwillapp/ABhi/PlayerActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onSystemUiVisibilityChange(I)V
    .registers 2

    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_9

    .line 147
    iget-object p1, p0, Lqgrapx/ۦۡۨ;->ۦۦۛۥ:Lcom/careerwillapp/ABhi/PlayerActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/PlayerActivity;->ۥ(Lcom/careerwillapp/ABhi/PlayerActivity;)V

    :cond_9
    return-void
.end method
