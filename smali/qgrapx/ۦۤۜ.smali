###### Class qgrapx.RunnableC0244 (qgrapx.ۦۤۜ)
.class Lqgrapx/ۦۤۜ;
.super Ljava/lang/Object;
.source "RequestNetworkController.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final synthetic ۥۤۨۥ:Lqgrapx/ۦۢ۠;

.field private final synthetic ۦۖۜۥ:Ljava/lang/String;

.field final synthetic ۦۖۧۥ:Lqgrapx/ۦۤۖ;

.field private final synthetic ۦۧ۫ۥ:Ljava/lang/String;

.field private final synthetic ۦۧ۬ۥ:Lokhttp3/Response;


# direct methods
.method constructor <init>(Lqgrapx/ۦۤۖ;Lokhttp3/Response;Lqgrapx/ۦۢ۠;Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    .line 171
    iput-object p1, p0, Lqgrapx/ۦۤۜ;->ۦۖۧۥ:Lqgrapx/ۦۤۖ;

    iput-object p2, p0, Lqgrapx/ۦۤۜ;->ۦۧ۬ۥ:Lokhttp3/Response;

    iput-object p3, p0, Lqgrapx/ۦۤۜ;->ۥۤۨۥ:Lqgrapx/ۦۢ۠;

    iput-object p4, p0, Lqgrapx/ۦۤۜ;->ۦۧ۫ۥ:Ljava/lang/String;

    iput-object p5, p0, Lqgrapx/ۦۤۜ;->ۦۖۜۥ:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 174
    iget-object v0, p0, Lqgrapx/ۦۤۜ;->ۦۧ۬ۥ:Lokhttp3/Response;

    invoke-virtual {v0}, Lokhttp3/Response;->headers()Lokhttp3/Headers;

    move-result-object v0

    .line 175
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 176
    invoke-virtual {v0}, Lokhttp3/Headers;->names()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_13
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_23

    .line 179
    iget-object v0, p0, Lqgrapx/ۦۤۜ;->ۥۤۨۥ:Lqgrapx/ۦۢ۠;

    iget-object v2, p0, Lqgrapx/ۦۤۜ;->ۦۧ۫ۥ:Ljava/lang/String;

    iget-object v3, p0, Lqgrapx/ۦۤۜ;->ۦۖۜۥ:Ljava/lang/String;

    invoke-interface {v0, v2, v3, v1}, Lqgrapx/ۦۢ۠;->ۥ(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V

    return-void

    .line 176
    :cond_23
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 177
    invoke-virtual {v0, v3}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_34

    invoke-virtual {v0, v3}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_3a

    :cond_34
    const-string v4, "OyEqQQ=="

    invoke-static {v4}, Lqgrapx/ۦ۫ۚ;->ۦۤۥ(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :goto_3a
    invoke-virtual {v1, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_13
.end method
