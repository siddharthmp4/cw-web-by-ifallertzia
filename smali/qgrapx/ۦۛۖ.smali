###### Class qgrapx.C0130 (qgrapx.ۦۛۖ)
.class Lqgrapx/ۦۛۖ;
.super Landroid/widget/LinearLayout$LayoutParams;
.source "LecturesActivity.java"


# instance fields
.field final synthetic ۦۧۦ:Lqgrapx/ۦۛۢ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۛۢ;II)V
    .registers 6

    .line 614
    iput-object p1, p0, Lqgrapx/ۦۛۖ;->ۦۧۦ:Lqgrapx/ۦۛۢ;

    invoke-direct {p0, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-static {p1}, Lqgrapx/ۦۛۢ;->ۥ(Lqgrapx/ۦۛۢ;)Lcom/careerwillapp/ABhi/LecturesActivity;

    move-result-object p2

    invoke-virtual {p2}, Lcom/careerwillapp/ABhi/LecturesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f070261

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    invoke-static {p1}, Lqgrapx/ۦۛۢ;->ۥ(Lqgrapx/ۦۛۢ;)Lcom/careerwillapp/ABhi/LecturesActivity;

    move-result-object v0

    invoke-virtual {v0}, Lcom/careerwillapp/ABhi/LecturesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    invoke-static {p1}, Lqgrapx/ۦۛۢ;->ۥ(Lqgrapx/ۦۛۢ;)Lcom/careerwillapp/ABhi/LecturesActivity;

    move-result-object v1

    invoke-virtual {v1}, Lcom/careerwillapp/ABhi/LecturesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    invoke-static {p1}, Lqgrapx/ۦۛۢ;->ۥ(Lqgrapx/ۦۛۢ;)Lcom/careerwillapp/ABhi/LecturesActivity;

    move-result-object p1

    invoke-virtual {p1}, Lcom/careerwillapp/ABhi/LecturesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {p0, p2, v0, v1, p1}, Lqgrapx/ۦۛۖ;->setMargins(IIII)V

    return-void
.end method
