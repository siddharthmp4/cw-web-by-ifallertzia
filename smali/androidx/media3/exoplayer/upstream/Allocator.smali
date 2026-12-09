###### Class androidx.media3.exoplayer.upstream.Allocator (androidx.media3.exoplayer.upstream.Allocator)
.class public interface abstract Landroidx/media3/exoplayer/upstream/Allocator;
.super Ljava/lang/Object;
.source "Allocator.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/Allocator$AllocationNode;
    }
.end annotation


# virtual methods
.method public abstract allocate()Landroidx/media3/exoplayer/upstream/Allocation;
.end method

.method public abstract getIndividualAllocationLength()I
.end method

.method public abstract getTotalBytesAllocated()I
.end method

.method public abstract release(Landroidx/media3/exoplayer/upstream/Allocation;)V
.end method

.method public abstract release(Landroidx/media3/exoplayer/upstream/Allocator$AllocationNode;)V
.end method

.method public abstract trim()V
.end method

###### Class androidx.media3.exoplayer.upstream.Allocator.AllocationNode (androidx.media3.exoplayer.upstream.Allocator$AllocationNode)
.class public interface abstract Landroidx/media3/exoplayer/upstream/Allocator$AllocationNode;
.super Ljava/lang/Object;
.source "Allocator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/upstream/Allocator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "AllocationNode"
.end annotation


# virtual methods
.method public abstract getAllocation()Landroidx/media3/exoplayer/upstream/Allocation;
.end method

.method public abstract next()Landroidx/media3/exoplayer/upstream/Allocator$AllocationNode;
.end method
