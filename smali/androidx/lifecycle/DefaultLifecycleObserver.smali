###### Class androidx.lifecycle.DefaultLifecycleObserver (androidx.lifecycle.DefaultLifecycleObserver)
.class public interface abstract Landroidx/lifecycle/DefaultLifecycleObserver;
.super Ljava/lang/Object;
.source "DefaultLifecycleObserver.java"

# interfaces
.implements Landroidx/lifecycle/FullLifecycleObserver;


# virtual methods
.method public abstract onCreate(Landroidx/lifecycle/LifecycleOwner;)V
.end method

.method public abstract onDestroy(Landroidx/lifecycle/LifecycleOwner;)V
.end method

.method public abstract onPause(Landroidx/lifecycle/LifecycleOwner;)V
.end method

.method public abstract onResume(Landroidx/lifecycle/LifecycleOwner;)V
.end method

.method public abstract onStart(Landroidx/lifecycle/LifecycleOwner;)V
.end method

.method public abstract onStop(Landroidx/lifecycle/LifecycleOwner;)V
.end method

###### Class androidx.lifecycle.DefaultLifecycleObserver.CC (androidx.lifecycle.DefaultLifecycleObserver$-CC)
.class public final synthetic Landroidx/lifecycle/DefaultLifecycleObserver$-CC;
.super Ljava/lang/Object;
.source "DefaultLifecycleObserver.java"


# direct methods
.method public static $default$onCreate(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/LifecycleOwner;)V
    .registers 2
    .param p0, "_this"    # Landroidx/lifecycle/DefaultLifecycleObserver;
    .param p1, "owner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 43
    return-void
.end method

.method public static $default$onDestroy(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/LifecycleOwner;)V
    .registers 2
    .param p0, "_this"    # Landroidx/lifecycle/DefaultLifecycleObserver;
    .param p1, "owner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 102
    return-void
.end method

.method public static $default$onPause(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/LifecycleOwner;)V
    .registers 2
    .param p0, "_this"    # Landroidx/lifecycle/DefaultLifecycleObserver;
    .param p1, "owner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 78
    return-void
.end method

.method public static $default$onResume(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/LifecycleOwner;)V
    .registers 2
    .param p0, "_this"    # Landroidx/lifecycle/DefaultLifecycleObserver;
    .param p1, "owner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 66
    return-void
.end method

.method public static $default$onStart(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/LifecycleOwner;)V
    .registers 2
    .param p0, "_this"    # Landroidx/lifecycle/DefaultLifecycleObserver;
    .param p1, "owner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 54
    return-void
.end method

.method public static $default$onStop(Landroidx/lifecycle/DefaultLifecycleObserver;Landroidx/lifecycle/LifecycleOwner;)V
    .registers 2
    .param p0, "_this"    # Landroidx/lifecycle/DefaultLifecycleObserver;
    .param p1, "owner"    # Landroidx/lifecycle/LifecycleOwner;

    .line 90
    return-void
.end method
