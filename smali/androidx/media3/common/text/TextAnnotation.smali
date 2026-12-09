###### Class androidx.media3.common.text.TextAnnotation (androidx.media3.common.text.TextAnnotation)
.class public final Landroidx/media3/common/text/TextAnnotation;
.super Ljava/lang/Object;
.source "TextAnnotation.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/text/TextAnnotation$Position;
    }
.end annotation


# static fields
.field public static final POSITION_AFTER:I = 0x2

.field public static final POSITION_BEFORE:I = 0x1

.field public static final POSITION_UNKNOWN:I = -0x1


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class androidx.media3.common.text.TextAnnotation.Position (androidx.media3.common.text.TextAnnotation$Position)
.class public interface abstract annotation Landroidx/media3/common/text/TextAnnotation$Position;
.super Ljava/lang/Object;
.source "TextAnnotation.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/text/TextAnnotation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "Position"
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->SOURCE:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;
    }
.end annotation
