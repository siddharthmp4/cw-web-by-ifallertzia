###### Class qgrapx.ViewOnClickListenerC0201 (qgrapx.ۦ۠۬)
.class public Lqgrapx/ۦ۠۬;
.super Ljava/lang/Object;
.source "NotesActivity.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic ۦۥۦۥ:Lcom/careerwillapp/ABhi/NotesActivity;


# direct methods
.method public constructor <init>(Lcom/careerwillapp/ABhi/NotesActivity;)V
    .registers 2

    .line 142
    iput-object p1, p0, Lqgrapx/ۦ۠۬;->ۦۥۦۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 145
    iget-object p1, p0, Lqgrapx/ۦ۠۬;->ۦۥۦۥ:Lcom/careerwillapp/ABhi/NotesActivity;

    invoke-virtual {p1}, Lcom/careerwillapp/ABhi/NotesActivity;->onBackPressed()V

    return-void
.end method
