###### Class qgrapx.RunnableC0165 (qgrapx.ۦۜ۬)
.class Lqgrapx/ۦۜ۬;
.super Ljava/lang/Object;
.source "MainActivity.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic ۦۤۢۥ:Lqgrapx/ۦۜۦ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۜۦ;)V
    .registers 2

    .line 294
    iput-object p1, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 297
    iget-object v0, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v0}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v0

    invoke-static {v0}, Lcom/careerwillapp/ABhi/MainActivity;->ۥ(Lcom/careerwillapp/ABhi/MainActivity;)Z

    move-result v0

    if-nez v0, :cond_66

    iget-object v0, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v0}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v0

    invoke-virtual {v0}, Lcom/careerwillapp/ABhi/MainActivity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_66

    .line 298
    iget-object v0, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v0}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v0

    invoke-static {v0}, Lcom/careerwillapp/ABhi/MainActivity;->ۦۖ۬(Lcom/careerwillapp/ABhi/MainActivity;)Landroid/content/Intent;

    move-result-object v0

    iget-object v1, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v1}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v1

    invoke-virtual {v1}, Lcom/careerwillapp/ABhi/MainActivity;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/careerwillapp/ABhi/ExpiredActivity;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 299
    iget-object v0, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v0}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v0

    invoke-static {v0}, Lcom/careerwillapp/ABhi/MainActivity;->ۦۖ۬(Lcom/careerwillapp/ABhi/MainActivity;)Landroid/content/Intent;

    move-result-object v0

    const/high16 v1, 0x4000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 300
    iget-object v0, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v0}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v0

    iget-object v1, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v1}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v1

    invoke-static {v1}, Lcom/careerwillapp/ABhi/MainActivity;->ۦۖ۬(Lcom/careerwillapp/ABhi/MainActivity;)Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/careerwillapp/ABhi/MainActivity;->startActivity(Landroid/content/Intent;)V

    .line 301
    iget-object v0, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v0}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/careerwillapp/ABhi/MainActivity;->ۥ(Lcom/careerwillapp/ABhi/MainActivity;Z)V

    .line 302
    iget-object v0, p0, Lqgrapx/ۦۜ۬;->ۦۤۢۥ:Lqgrapx/ۦۜۦ;

    invoke-static {v0}, Lqgrapx/ۦۜۦ;->ۥ(Lqgrapx/ۦۜۦ;)Lcom/careerwillapp/ABhi/MainActivity;

    move-result-object v0

    invoke-virtual {v0}, Lcom/careerwillapp/ABhi/MainActivity;->finish()V

    :cond_66
    return-void
.end method
