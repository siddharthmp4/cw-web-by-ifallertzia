###### Class qgrapx.ViewOnClickListenerC0172 (qgrapx.ۦ۟ۜ)
.class Lqgrapx/ۦ۟ۜ;
.super Ljava/lang/Object;
.source "MybatchFragmentActivity.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic ۦۢ:Lqgrapx/ۦ۟ۦ;


# direct methods
.method constructor <init>(Lqgrapx/ۦ۟ۦ;)V
    .registers 2

    .line 568
    iput-object p1, p0, Lqgrapx/ۦ۟ۜ;->ۦۢ:Lqgrapx/ۦ۟ۦ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 5

    .line 571
    iget-object p1, p0, Lqgrapx/ۦ۟ۜ;->ۦۢ:Lqgrapx/ۦ۟ۦ;

    invoke-static {p1}, Lqgrapx/ۦ۟ۦ;->ۥ(Lqgrapx/ۦ۟ۦ;)Lqgrapx/ۦ۟ۗ;

    move-result-object p1

    invoke-static {p1}, Lqgrapx/ۦ۟ۗ;->ۦۖ۠(Lqgrapx/ۦ۟ۗ;)Landroid/content/Intent;

    move-result-object p1

    const-string v0, "NDoiX1c8MGhEViExKFkWNDcyRFc7ehBkfQI="

    invoke-static {v0}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 572
    iget-object p1, p0, Lqgrapx/ۦ۟ۜ;->ۦۢ:Lqgrapx/ۦ۟ۦ;

    invoke-static {p1}, Lqgrapx/ۦ۟ۦ;->ۥ(Lqgrapx/ۦ۟ۦ;)Lqgrapx/ۦ۟ۗ;

    move-result-object p1

    invoke-static {p1}, Lqgrapx/ۦ۟ۗ;->ۦۖ۠(Lqgrapx/ۦ۟ۗ;)Landroid/content/Intent;

    move-result-object p1

    iget-object v0, p0, Lqgrapx/ۦ۟ۜ;->ۦۢ:Lqgrapx/ۦ۟ۦ;

    invoke-static {v0}, Lqgrapx/ۦ۟ۦ;->ۥ(Lqgrapx/ۦ۟ۦ;)Lqgrapx/ۦ۟ۗ;

    move-result-object v0

    invoke-static {v0}, Lqgrapx/ۦ۟ۗ;->ۥۡ۬ۥ(Lqgrapx/ۦ۟ۗ;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "OT0oRgo="

    invoke-static {v1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 573
    iget-object p1, p0, Lqgrapx/ۦ۟ۜ;->ۦۢ:Lqgrapx/ۦ۟ۦ;

    invoke-static {p1}, Lqgrapx/ۦ۟ۦ;->ۥ(Lqgrapx/ۦ۟ۦ;)Lqgrapx/ۦ۟ۗ;

    move-result-object p1

    iget-object v0, p0, Lqgrapx/ۦ۟ۜ;->ۦۢ:Lqgrapx/ۦ۟ۦ;

    invoke-static {v0}, Lqgrapx/ۦ۟ۦ;->ۥ(Lqgrapx/ۦ۟ۦ;)Lqgrapx/ۦ۟ۗ;

    move-result-object v0

    invoke-static {v0}, Lqgrapx/ۦ۟ۗ;->ۦۖ۠(Lqgrapx/ۦ۟ۗ;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p1, v0}, Lqgrapx/ۦ۟ۗ;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
