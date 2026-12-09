###### Class qgrapx.DialogInterfaceOnClickListenerC0049 (qgrapx.ۦۖۡ)
.class public Lqgrapx/ۦۖۡ;
.super Ljava/lang/Object;
.source "AuthVerifyActivity.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field final synthetic ۦۘۙ:Lcom/careerwillapp/ABhi/AuthVerifyActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/AuthVerifyActivity;)V
    .registers 2

    .line 425
    iput-object p1, p0, Lqgrapx/ۦۖۡ;->ۦۘۙ:Lcom/careerwillapp/ABhi/AuthVerifyActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 3

    .line 428
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
