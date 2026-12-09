###### Class org.checkerframework.checker.optional.qual.RequiresPresent (org.checkerframework.checker.optional.qual.RequiresPresent)
.class public interface abstract annotation Lorg/checkerframework/checker/optional/qual/RequiresPresent;
.super Ljava/lang/Object;
.source "RequiresPresent.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/checkerframework/checker/optional/qual/RequiresPresent$List;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lorg/checkerframework/framework/qual/PreconditionAnnotation;
    qualifier = Lorg/checkerframework/checker/optional/qual/Present;
.end annotation


# virtual methods
.method public abstract value()[Ljava/lang/String;
.end method

###### Class org.checkerframework.checker.optional.qual.RequiresPresent.List (org.checkerframework.checker.optional.qual.RequiresPresent$List)
.class public interface abstract annotation Lorg/checkerframework/checker/optional/qual/RequiresPresent$List;
.super Ljava/lang/Object;
.source "RequiresPresent.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/checkerframework/checker/optional/qual/RequiresPresent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2609
    name = "List"
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lorg/checkerframework/framework/qual/PreconditionAnnotation;
    qualifier = Lorg/checkerframework/checker/optional/qual/Present;
.end annotation


# virtual methods
.method public abstract value()[Lorg/checkerframework/checker/optional/qual/RequiresPresent;
.end method
