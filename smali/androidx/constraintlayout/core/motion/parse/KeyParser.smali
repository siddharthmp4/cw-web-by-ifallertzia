###### Class androidx.constraintlayout.core.motion.parse.KeyParser (androidx.constraintlayout.core.motion.parse.KeyParser)
.class public Landroidx/constraintlayout/core/motion/parse/KeyParser;
.super Ljava/lang/Object;
.source "KeyParser.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;,
        Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .registers 2
    .param p0, "args"    # [Ljava/lang/String;

    .line 83
    const-string v0, "{frame:22,\ntarget:\'widget1\',\neasing:\'easeIn\',\ncurveFit:\'spline\',\nprogress:0.3,\nalpha:0.2,\nelevation:0.7,\nrotationZ:23,\nrotationX:25.0,\nrotationY:27.0,\npivotX:15,\npivotY:17,\npivotTarget:\'32\',\npathRotate:23,\nscaleX:0.5,\nscaleY:0.7,\ntranslationX:5,\ntranslationY:7,\ntranslationZ:11,\n}"

    .line 104
    .local v0, "str":Ljava/lang/String;
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/parse/KeyParser;->parseAttributes(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/TypedBundle;

    .line 105
    return-void
.end method

.method private static parse(Ljava/lang/String;Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;)Landroidx/constraintlayout/core/motion/utils/TypedBundle;
    .registers 14
    .param p0, "str"    # Ljava/lang/String;
    .param p1, "table"    # Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;
    .param p2, "dtype"    # Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;

    .line 39
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/TypedBundle;

    invoke-direct {v0}, Landroidx/constraintlayout/core/motion/utils/TypedBundle;-><init>()V

    .line 42
    .local v0, "bundle":Landroidx/constraintlayout/core/motion/utils/TypedBundle;
    :try_start_5
    invoke-static {p0}, Landroidx/constraintlayout/core/parser/CLParser;->parse(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/CLObject;

    move-result-object v1

    .line 43
    .local v1, "parsedContent":Landroidx/constraintlayout/core/parser/CLObject;
    invoke-virtual {v1}, Landroidx/constraintlayout/core/parser/CLObject;->size()I

    move-result v2

    .line 44
    .local v2, "n":I
    const/4 v3, 0x0

    .local v3, "i":I
    :goto_e
    if-ge v3, v2, :cond_cb

    .line 45
    invoke-virtual {v1, v3}, Landroidx/constraintlayout/core/parser/CLObject;->get(I)Landroidx/constraintlayout/core/parser/CLElement;

    move-result-object v4

    check-cast v4, Landroidx/constraintlayout/core/parser/CLKey;

    .line 46
    .local v4, "clkey":Landroidx/constraintlayout/core/parser/CLKey;
    invoke-virtual {v4}, Landroidx/constraintlayout/core/parser/CLKey;->content()Ljava/lang/String;

    move-result-object v5

    .line 47
    .local v5, "type":Ljava/lang/String;
    invoke-virtual {v4}, Landroidx/constraintlayout/core/parser/CLKey;->getValue()Landroidx/constraintlayout/core/parser/CLElement;

    move-result-object v6

    .line 48
    .local v6, "value":Landroidx/constraintlayout/core/parser/CLElement;
    invoke-interface {p1, v5}, Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;->get(Ljava/lang/String;)I

    move-result v7

    .line 49
    .local v7, "id":I
    const/4 v8, -0x1

    if-ne v7, v8, :cond_3d

    .line 50
    sget-object v8, Ljava/lang/System;->err:Ljava/io/PrintStream;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "unknown type "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 51
    goto/16 :goto_c7

    .line 53
    :cond_3d
    invoke-interface {p2, v7}, Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;->get(I)I

    move-result v8
    :try_end_41
    .catch Landroidx/constraintlayout/core/parser/CLParsingException; {:try_start_5 .. :try_end_41} :catch_cc

    const-string v9, "parse "

    sparse-switch v8, :sswitch_data_d2

    goto/16 :goto_c7

    .line 59
    :sswitch_48
    :try_start_48
    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/CLElement;->content()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v7, v8}, Landroidx/constraintlayout/core/motion/utils/TypedBundle;->add(ILjava/lang/String;)V

    .line 60
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " STRING_MASK > "

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/CLElement;->content()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 62
    goto :goto_c7

    .line 55
    :sswitch_70
    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/CLElement;->getFloat()F

    move-result v8

    invoke-virtual {v0, v7, v8}, Landroidx/constraintlayout/core/motion/utils/TypedBundle;->add(IF)V

    .line 56
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " FLOAT_MASK > "

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/CLElement;->getFloat()F

    move-result v9

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 57
    goto :goto_c7

    .line 64
    :sswitch_98
    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/CLElement;->getInt()I

    move-result v8

    invoke-virtual {v0, v7, v8}, Landroidx/constraintlayout/core/motion/utils/TypedBundle;->add(II)V

    .line 65
    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v9, " INT_MASK > "

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/CLElement;->getInt()I

    move-result v9

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 66
    goto :goto_c7

    .line 68
    :sswitch_c0
    invoke-virtual {v1, v3}, Landroidx/constraintlayout/core/parser/CLObject;->getBoolean(I)Z

    move-result v8

    invoke-virtual {v0, v7, v8}, Landroidx/constraintlayout/core/motion/utils/TypedBundle;->add(IZ)V
    :try_end_c7
    .catch Landroidx/constraintlayout/core/parser/CLParsingException; {:try_start_48 .. :try_end_c7} :catch_cc

    .line 44
    .end local v4    # "clkey":Landroidx/constraintlayout/core/parser/CLKey;
    .end local v5    # "type":Ljava/lang/String;
    .end local v6    # "value":Landroidx/constraintlayout/core/parser/CLElement;
    .end local v7    # "id":I
    :goto_c7
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_e

    .line 74
    .end local v1    # "parsedContent":Landroidx/constraintlayout/core/parser/CLObject;
    .end local v2    # "n":I
    .end local v3    # "i":I
    :cond_cb
    goto :goto_d0

    .line 72
    :catch_cc
    move-exception v1

    .line 73
    .local v1, "e":Landroidx/constraintlayout/core/parser/CLParsingException;
    invoke-virtual {v1}, Landroidx/constraintlayout/core/parser/CLParsingException;->printStackTrace()V

    .line 75
    .end local v1    # "e":Landroidx/constraintlayout/core/parser/CLParsingException;
    :goto_d0
    return-object v0

    nop

    :sswitch_data_d2
    .sparse-switch
        0x1 -> :sswitch_c0
        0x2 -> :sswitch_98
        0x4 -> :sswitch_70
        0x8 -> :sswitch_48
    .end sparse-switch
.end method

.method public static parseAttributes(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/TypedBundle;
    .registers 3
    .param p0, "str"    # Ljava/lang/String;

    .line 79
    sget-object v0, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;->INSTANCE:Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;

    sget-object v1, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;->INSTANCE:Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;

    invoke-static {p0, v0, v1}, Landroidx/constraintlayout/core/motion/parse/KeyParser;->parse(Ljava/lang/String;Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;)Landroidx/constraintlayout/core/motion/utils/TypedBundle;

    move-result-object v0

    return-object v0
.end method

###### Class androidx.constraintlayout.core.motion.parse.KeyParser.DataType (androidx.constraintlayout.core.motion.parse.KeyParser$DataType)
.class interface abstract Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;
.super Ljava/lang/Object;
.source "KeyParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/motion/parse/KeyParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x60a
    name = "DataType"
.end annotation


# virtual methods
.method public abstract get(I)I
.end method

###### Class androidx.constraintlayout.core.motion.parse.KeyParser.Ids (androidx.constraintlayout.core.motion.parse.KeyParser$Ids)
.class interface abstract Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;
.super Ljava/lang/Object;
.source "KeyParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/constraintlayout/core/motion/parse/KeyParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x60a
    name = "Ids"
.end annotation


# virtual methods
.method public abstract get(Ljava/lang/String;)I
.end method

###### Class androidx.constraintlayout.core.motion.parse.KeyParser$$ExternalSyntheticLambda0 (androidx.constraintlayout.core.motion.parse.KeyParser$$ExternalSyntheticLambda0)
.class public final synthetic Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/constraintlayout/core/motion/parse/KeyParser$DataType;


# static fields
.field public static final synthetic INSTANCE:Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;


# direct methods
.method static synthetic constructor <clinit>()V
    .registers 1

    new-instance v0, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;-><init>()V

    sput-object v0, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;->INSTANCE:Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda0;

    return-void
.end method

.method private synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get(I)I
    .registers 2

    invoke-static {p1}, Landroidx/constraintlayout/core/motion/utils/TypedValues$Attributes$-CC;->getType(I)I

    move-result p1

    return p1
.end method

###### Class androidx.constraintlayout.core.motion.parse.KeyParser$$ExternalSyntheticLambda1 (androidx.constraintlayout.core.motion.parse.KeyParser$$ExternalSyntheticLambda1)
.class public final synthetic Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;

# interfaces
.implements Landroidx/constraintlayout/core/motion/parse/KeyParser$Ids;


# static fields
.field public static final synthetic INSTANCE:Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;


# direct methods
.method static synthetic constructor <clinit>()V
    .registers 1

    new-instance v0, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;

    invoke-direct {v0}, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;-><init>()V

    sput-object v0, Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;->INSTANCE:Landroidx/constraintlayout/core/motion/parse/KeyParser$$ExternalSyntheticLambda1;

    return-void
.end method

.method private synthetic constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/String;)I
    .registers 2

    invoke-static {p1}, Landroidx/constraintlayout/core/motion/utils/TypedValues$Attributes$-CC;->getId(Ljava/lang/String;)I

    move-result p1

    return p1
.end method
