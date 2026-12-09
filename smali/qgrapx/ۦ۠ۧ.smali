###### Class qgrapx.C0198 (qgrapx.ۦ۠ۧ)
.class public Lqgrapx/ۦ۠ۧ;
.super Landroid/widget/BaseAdapter;
.source "NotesActivity.java"


# instance fields
.field ۦۛ۫:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/NotesActivity;Ljava/util/ArrayList;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 377
    iput-object p1, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 378
    iput-object p2, p0, Lqgrapx/ۦ۠ۧ;->ۦۛ۫:Ljava/util/ArrayList;

    return-void
.end method

.method static synthetic ۥ(Lqgrapx/ۦ۠ۧ;)Lcom/careerwillapp/ABhi/NotesActivity;
    .registers 1

    .line 373
    iget-object p0, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    return-object p0
.end method


# virtual methods
.method public getCount()I
    .registers 2

    .line 383
    iget-object v0, p0, Lqgrapx/ۦ۠ۧ;->ۦۛ۫:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public synthetic getItem(I)Ljava/lang/Object;
    .registers 2

    .line 1
    invoke-virtual {p0, p1}, Lqgrapx/ۦ۠ۧ;->ۥ(I)Ljava/util/HashMap;

    move-result-object p1

    return-object p1
.end method

.method public getItemId(I)J
    .registers 4

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .registers 11

    .line 398
    iget-object p3, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {p3}, Lcom/careerwillapp/ABhi/NotesActivity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p3

    if-nez p2, :cond_10

    const p2, 0x7f0d009c

    const/4 v0, 0x0

    .line 401
    invoke-virtual {p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p2

    :cond_10
    const p3, 0x7f0a0216

    .line 404
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/LinearLayout;

    const v0, 0x7f0a01af

    .line 405
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    const v0, 0x7f0a01b1

    .line 406
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    const v0, 0x7f0a017b

    .line 407
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    const v0, 0x7f0a01b3

    .line 408
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    const v0, 0x7f0a01b2

    .line 409
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    const v0, 0x7f0a0229

    .line 410
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    const v1, 0x7f0a025f

    .line 411
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    .line 413
    new-instance v1, Lqgrapx/ۦ۠ۜ;

    invoke-direct {v1, p0}, Lqgrapx/ۦ۠ۜ;-><init>(Lqgrapx/ۦ۠ۧ;)V

    iget-object v2, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v2}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f060317

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    iget-object v3, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v3}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v4, 0x7f060085

    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v3

    const/16 v4, 0x19

    const/4 v5, 0x2

    invoke-virtual {v1, v4, v5, v2, v3}, Lqgrapx/ۦ۠ۜ;->ۥ(IIII)Landroid/graphics/drawable/GradientDrawable;

    move-result-object v1

    invoke-virtual {p3, v1}, Landroid/widget/LinearLayout;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 414
    iget-object v1, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v1}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f070024

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 415
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v2, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v2}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f07026e

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    const/4 v3, -0x1

    invoke-direct {v1, v3, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p3, v1}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 416
    invoke-virtual {p3}, Landroid/widget/LinearLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/LinearLayout$LayoutParams;

    .line 417
    iget-object v2, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v2}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f07000b

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v2

    .line 418
    iget-object v4, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v4}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v5, 0x7f070261

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    .line 419
    iget-object v6, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v6}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v3

    .line 420
    iget-object v6, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v6}, Lcom/careerwillapp/ABhi/NotesActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v5

    .line 416
    invoke-virtual {v1, v2, v4, v3, v5}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 422
    iget-object v1, p0, Lqgrapx/ۦ۠ۧ;->ۦۥۚۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {v1}, Lcom/careerwillapp/ABhi/NotesActivity;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v1

    const-string v2, "MzsoWUt6JilPVyE7GUBdMT0zQBYhICA="

    invoke-static {v2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    .line 423
    iget-object v1, p0, Lqgrapx/ۦ۠ۧ;->ۦۛ۫:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/HashMap;

    const-string v2, "MTsleVEhOCM="

    invoke-static {v2}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 424
    new-instance v0, Lqgrapx/ۦ۠ۚ;

    invoke-direct {v0, p0, p1}, Lqgrapx/ۦ۠ۚ;-><init>(Lqgrapx/ۦ۠ۧ;I)V

    invoke-virtual {p3, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p2
.end method

.method public ۥ(I)Ljava/util/HashMap;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 388
    iget-object v0, p0, Lqgrapx/ۦ۠ۧ;->ۦۛ۫:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/HashMap;

    return-object p1
.end method
