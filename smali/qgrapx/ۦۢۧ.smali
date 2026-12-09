###### Class qgrapx.C0234 (qgrapx.ۦۢۧ)
.class Lqgrapx/ۦۢۧ;
.super Landroid/widget/LinearLayout$LayoutParams;
.source "ProfileFragmentActivity.java"


# instance fields
.field final synthetic ۦۨۘۥ:Lqgrapx/ۦۤ۫ۥ;


# direct methods
.method constructor <init>(Lqgrapx/ۦۤ۫ۥ;II)V
    .registers 6

    .line 433
    iput-object p1, p0, Lqgrapx/ۦۢۧ;->ۦۨۘۥ:Lqgrapx/ۦۤ۫ۥ;

    invoke-direct {p0, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-static {p1}, Lqgrapx/ۦۤ۫ۥ;->ۥ(Lqgrapx/ۦۤ۫ۥ;)Lqgrapx/ۦۡۜ;

    move-result-object p2

    invoke-virtual {p2}, Lqgrapx/ۦۡۜ;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const p3, 0x7f070261

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p2

    invoke-static {p1}, Lqgrapx/ۦۤ۫ۥ;->ۥ(Lqgrapx/ۦۤ۫ۥ;)Lqgrapx/ۦۡۜ;

    move-result-object v0

    invoke-virtual {v0}, Lqgrapx/ۦۡۜ;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v0

    invoke-static {p1}, Lqgrapx/ۦۤ۫ۥ;->ۥ(Lqgrapx/ۦۤ۫ۥ;)Lqgrapx/ۦۡۜ;

    move-result-object v1

    invoke-virtual {v1}, Lqgrapx/ۦۡۜ;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v1

    invoke-static {p1}, Lqgrapx/ۦۤ۫ۥ;->ۥ(Lqgrapx/ۦۤ۫ۥ;)Lqgrapx/ۦۡۜ;

    move-result-object p1

    invoke-virtual {p1}, Lqgrapx/ۦۡۜ;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {p0, p2, v0, v1, p1}, Lqgrapx/ۦۢۧ;->setMargins(IIII)V

    return-void
.end method
