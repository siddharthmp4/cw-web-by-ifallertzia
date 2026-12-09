###### Class qgrapx.DialogInterfaceOnClickListenerC0306 (qgrapx.ۦۧۙ)
.class public Lqgrapx/ۦۧۙ;
.super Ljava/lang/Object;
.source "SigninActivity.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field final synthetic ۥۗ۟ۥ:Lcom/careerwillapp/ABhi/SigninActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/SigninActivity;)V
    .registers 2

    .line 555
    iput-object p1, p0, Lqgrapx/ۦۧۙ;->ۥۗ۟ۥ:Lcom/careerwillapp/ABhi/SigninActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 3

    .line 558
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
