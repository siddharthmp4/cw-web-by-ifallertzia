###### Class qgrapx.C0143 (qgrapx.ۦۛۦ)
.class public Lqgrapx/ۦۛۦ;
.super Ljava/lang/Object;
.source "LecturesActivity.java"

# interfaces
.implements Lqgrapx/ۦۢ۠;


# instance fields
.field final synthetic ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/LecturesActivity;)V
    .registers 2

    .line 231
    iput-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic ۥ(Lqgrapx/ۦۛۦ;)Lcom/careerwillapp/ABhi/LecturesActivity;
    .registers 1

    .line 231
    iget-object p0, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    return-object p0
.end method


# virtual methods
.method public ۥ(Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 284
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۥ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p1

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 285
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۚ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 286
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۛ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public ۥ(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 235
    const-string p1, "MTUyTA=="

    const/4 p3, 0x0

    const/16 v0, 0x8

    .line 238
    :try_start_5
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 239
    invoke-static {p1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result p2
    :try_end_12
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_12} :catch_114

    const-string v2, "Z2R2"

    const-string v3, "JzE1XVc7JyNuVzEx"

    if-eqz p2, :cond_c6

    :try_start_18
    invoke-static {v3}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_36

    invoke-static {v3}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {v2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_36

    goto/16 :goto_c6

    .line 251
    :cond_36
    invoke-static {p1}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 252
    const-string p2, "NjgnXksKOC9eTA=="

    invoke-static {p2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 253
    const-string p2, "NjgnXkswJw=="

    invoke-static {p2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p1

    const/4 p2, 0x0

    .line 254
    :goto_53
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    move-result v1

    if-lt p2, v1, :cond_99

    .line 265
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۥ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 266
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۚ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 267
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۥ(Lcom/careerwillapp/ABhi/LecturesActivity;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_13e

    .line 268
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۚ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p1

    invoke-virtual {p1, p3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 269
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۛ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/TextView;

    move-result-object p1

    const-string p2, "Gjs2Xhl1GikNezk1NV5dJnQgQk07MGg="

    invoke-static {p2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 270
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۥ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    return-void

    .line 255
    :cond_99
    invoke-virtual {p1, p2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v1

    .line 256
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 257
    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v3

    .line 259
    :goto_a6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_b8

    .line 263
    iget-object v1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {v1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۥ(Lcom/careerwillapp/ABhi/LecturesActivity;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_53

    .line 260
    :cond_b8
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 261
    invoke-virtual {v1, v4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a6

    .line 240
    :cond_c6
    :goto_c6
    invoke-static {v3}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "YWR3"

    invoke-static {p2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_13e

    invoke-static {v3}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_13e

    .line 241
    iget-object p1, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۨ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/TextView;

    move-result-object p1

    const-string p2, "JzE1XVc7JyNgXSYnJ0pd"

    invoke-static {p2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v1, -0x1

    invoke-static {p1, p2, v1}, Lcom/google/android/material/snackbar/Snackbar;->make(Landroid/view/View;Ljava/lang/CharSequence;I)Lcom/google/android/material/snackbar/Snackbar;

    move-result-object p1

    const-string p2, "GTshRFZ1Gila"

    invoke-static {p2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    new-instance v1, Lqgrapx/ۦۛ۫;

    invoke-direct {v1, p0}, Lqgrapx/ۦۛ۫;-><init>(Lqgrapx/ۦۛۦ;)V

    invoke-virtual {p1, p2, v1}, Lcom/google/android/material/snackbar/Snackbar;->setAction(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;)Lcom/google/android/material/snackbar/Snackbar;

    move-result-object p1

    .line 248
    invoke-virtual {p1}, Lcom/google/android/material/snackbar/Snackbar;->show()V
    :try_end_113
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_113} :catch_114

    return-void

    :catch_114
    move-exception p1

    .line 274
    iget-object p2, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p2}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۥ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 275
    iget-object p2, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p2}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۚ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/LinearLayout;

    move-result-object p2

    invoke-virtual {p2, p3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    .line 276
    iget-object p2, p0, Lqgrapx/ۦۛۦ;->ۦۨۘ:Lcom/careerwillapp/ABhi/LecturesActivity;

    invoke-static {p2}, Lcom/careerwillapp/ABhi/LecturesActivity;->ۦۖۛ(Lcom/careerwillapp/ABhi/LecturesActivity;)Landroid/widget/TextView;

    move-result-object p2

    const-string p3, "ECY0QkpvdA=="

    invoke-static {p3}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_13e
    return-void
.end method
