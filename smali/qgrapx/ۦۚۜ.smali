###### Class qgrapx.DialogInterfaceOnClickListenerC0118 (qgrapx.ۦۚۜ)
.class public Lqgrapx/ۦۚۜ;
.super Ljava/lang/Object;
.source "HomeActivity.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field final synthetic ۦۥۤ:Lcom/careerwillapp/ABhi/HomeActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/HomeActivity;)V
    .registers 2

    .line 359
    iput-object p1, p0, Lqgrapx/ۦۚۜ;->ۦۥۤ:Lcom/careerwillapp/ABhi/HomeActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 3

    .line 362
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
