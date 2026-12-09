###### Class qgrapx.C0104 (qgrapx.ۦۙۢ)
.class public Lqgrapx/ۦۙۢ;
.super Ljava/lang/Object;
.source "FileUtil.java"


# direct methods
.method public static ۦۖۢ(Ljava/lang/String;)V
    .registers 2

    .line 197
    invoke-static {p0}, Lqgrapx/ۦۙۢ;->ۦۖ۬(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_e

    .line 198
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 199
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    :cond_e
    return-void
.end method

.method private static ۦۖۨ(Ljava/lang/String;)V
    .registers 3

    .line 42
    sget-object v0, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v0

    if-lez v0, :cond_10

    const/4 v1, 0x0

    .line 44
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    .line 45
    invoke-static {v0}, Lqgrapx/ۦۙۢ;->ۦۖۢ(Ljava/lang/String;)V

    .line 48
    :cond_10
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 51
    :try_start_15
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result p0

    if-nez p0, :cond_23

    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z
    :try_end_1e
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_1e} :catch_1f

    return-void

    :catch_1f
    move-exception p0

    .line 53
    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    :cond_23
    return-void
.end method

.method public static ۦۖ۬(Ljava/lang/String;)Z
    .registers 2

    .line 192
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 193
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result p0

    return p0
.end method

.method public static ۦۢۥ(Landroid/content/Context;)Ljava/lang/String;
    .registers 2

    const/4 v0, 0x0

    .line 237
    invoke-virtual {p0, v0}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static ۦۢۥ(Ljava/lang/String;Ljava/lang/String;)V
    .registers 5

    .line 87
    invoke-static {p0}, Lqgrapx/ۦۙۢ;->ۦۖۨ(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 91
    :try_start_4
    new-instance v1, Ljava/io/FileWriter;

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    const/4 p0, 0x0

    invoke-direct {v1, v2, p0}, Ljava/io/FileWriter;-><init>(Ljava/io/File;Z)V
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_f} :catch_21
    .catchall {:try_start_4 .. :try_end_f} :catchall_1f

    .line 92
    :try_start_f
    invoke-virtual {v1, p1}, Ljava/io/FileWriter;->write(Ljava/lang/String;)V

    .line 93
    invoke-virtual {v1}, Ljava/io/FileWriter;->flush()V
    :try_end_15
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_15} :catch_1c
    .catchall {:try_start_f .. :try_end_15} :catchall_19

    .line 99
    :try_start_15
    invoke-virtual {v1}, Ljava/io/FileWriter;->close()V
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_18} :catch_2b

    return-void

    :catchall_19
    move-exception p0

    move-object v0, v1

    goto :goto_30

    :catch_1c
    move-exception p0

    move-object v0, v1

    goto :goto_22

    :catchall_1f
    move-exception p0

    goto :goto_30

    :catch_21
    move-exception p0

    .line 95
    :goto_22
    :try_start_22
    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V
    :try_end_25
    .catchall {:try_start_22 .. :try_end_25} :catchall_1f

    if-eqz v0, :cond_2f

    .line 99
    :try_start_27
    invoke-virtual {v0}, Ljava/io/FileWriter;->close()V
    :try_end_2a
    .catch Ljava/io/IOException; {:try_start_27 .. :try_end_2a} :catch_2b

    goto :goto_2f

    :catch_2b
    move-exception p0

    .line 101
    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    :cond_2f
    :goto_2f
    return-void

    :goto_30
    if-eqz v0, :cond_3a

    .line 99
    :try_start_32
    invoke-virtual {v0}, Ljava/io/FileWriter;->close()V
    :try_end_35
    .catch Ljava/io/IOException; {:try_start_32 .. :try_end_35} :catch_36

    goto :goto_3a

    :catch_36
    move-exception p1

    .line 101
    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    .line 103
    :cond_3a
    :goto_3a
    throw p0
.end method
