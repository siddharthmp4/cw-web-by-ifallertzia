###### Class androidx.dynamicanimation.animation.FlingAnimation (androidx.dynamicanimation.animation.FlingAnimation)
.class public final Landroidx/dynamicanimation/animation/FlingAnimation;
.super Landroidx/dynamicanimation/animation/DynamicAnimation;
.source "FlingAnimation.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/dynamicanimation/animation/DynamicAnimation",
        "<",
        "Landroidx/dynamicanimation/animation/FlingAnimation;",
        ">;"
    }
.end annotation


# instance fields
.field private final mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;


# direct methods
.method public constructor <init>(Landroidx/dynamicanimation/animation/FloatValueHolder;)V
    .registers 8

    .prologue
    .line 58
    move-object v0, p0

    move-object v1, p1

    move-object v2, v0

    move-object v3, v1

    invoke-direct {v2, v3}, Landroidx/dynamicanimation/animation/DynamicAnimation;-><init>(Landroidx/dynamicanimation/animation/FloatValueHolder;)V

    .line 43
    move-object v2, v0

    new-instance v3, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move-object v5, v3

    move-object v3, v5

    move-object v4, v5

    invoke-direct {v4}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;-><init>()V

    iput-object v3, v2, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    .line 59
    move-object v2, v0

    iget-object v2, v2, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move-object v3, v0

    invoke-virtual {v3}, Landroidx/dynamicanimation/animation/FlingAnimation;->getValueThreshold()F

    move-result v3

    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->setValueThreshold(F)V

    .line 60
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/FloatPropertyCompat;)V
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Landroidx/dynamicanimation/animation/FloatPropertyCompat",
            "<TK;>;)V"
        }
    .end annotation

    .prologue
    .line 70
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, v0

    move-object v4, v1

    move-object v5, v2

    invoke-direct {v3, v4, v5}, Landroidx/dynamicanimation/animation/DynamicAnimation;-><init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/FloatPropertyCompat;)V

    .line 43
    move-object v3, v0

    new-instance v4, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move-object v6, v4

    move-object v4, v6

    move-object v5, v6

    invoke-direct {v5}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;-><init>()V

    iput-object v4, v3, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    .line 71
    move-object v3, v0

    iget-object v3, v3, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move-object v4, v0

    invoke-virtual {v4}, Landroidx/dynamicanimation/animation/FlingAnimation;->getValueThreshold()F

    move-result v4

    invoke-virtual {v3, v4}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->setValueThreshold(F)V

    .line 72
    return-void
.end method


# virtual methods
.method getAcceleration(FF)F
    .registers 9

    .prologue
    .line 179
    move-object v0, p0

    move v1, p1

    move v2, p2

    move-object v3, v0

    iget-object v3, v3, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move v4, v1

    move v5, v2

    invoke-virtual {v3, v4, v5}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->getAcceleration(FF)F

    move-result v3

    move v0, v3

    return v0
.end method

.method public getFriction()F
    .registers 3

    .prologue
    .line 98
    move-object v0, p0

    move-object v1, v0

    iget-object v1, v1, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    invoke-virtual {v1}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->getFrictionScalar()F

    move-result v1

    move v0, v1

    return v0
.end method

.method isAtEquilibrium(FF)Z
    .registers 9

    .prologue
    .line 184
    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, v1

    move-object v4, v0

    iget v4, v4, Landroidx/dynamicanimation/animation/FlingAnimation;->mMaxValue:F

    cmpl-float v3, v3, v4

    if-gez v3, :cond_1e

    move v3, v1

    move-object v4, v0

    iget v4, v4, Landroidx/dynamicanimation/animation/FlingAnimation;->mMinValue:F

    cmpg-float v3, v3, v4

    if-lez v3, :cond_1e

    move-object v3, v0

    iget-object v3, v3, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move v4, v1

    move v5, v2

    .line 186
    invoke-virtual {v3, v4, v5}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->isAtEquilibrium(FF)Z

    move-result v3

    if-eqz v3, :cond_21

    :cond_1e
    const/4 v3, 0x1

    .line 184
    :goto_1f
    move v0, v3

    return v0

    .line 186
    :cond_21
    const/4 v3, 0x0

    goto :goto_1f
.end method

.method public setFriction(F)Landroidx/dynamicanimation/animation/FlingAnimation;
    .registers 8
    .param p1    # F
        .annotation build Landroidx/annotation/FloatRange;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param

    .prologue
    .line 84
    move-object v0, p0

    move v1, p1

    move v2, v1

    const/4 v3, 0x0

    cmpg-float v2, v2, v3

    if-gtz v2, :cond_13

    .line 85
    new-instance v2, Ljava/lang/IllegalArgumentException;

    move-object v5, v2

    move-object v2, v5

    move-object v3, v5

    const-string v4, "Friction must be positive"

    invoke-direct {v3, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2

    .line 87
    :cond_13
    move-object v2, v0

    iget-object v2, v2, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move v3, v1

    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->setFrictionScalar(F)V

    .line 88
    move-object v2, v0

    move-object v0, v2

    return-object v0
.end method

.method public bridge synthetic setMaxValue(F)Landroidx/dynamicanimation/animation/DynamicAnimation;
    .registers 6

    .prologue
    .line 41
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/FlingAnimation;->setMaxValue(F)Landroidx/dynamicanimation/animation/FlingAnimation;

    move-result-object v2

    move-object v0, v2

    return-object v0
.end method

.method public setMaxValue(F)Landroidx/dynamicanimation/animation/FlingAnimation;
    .registers 6

    .prologue
    .line 123
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    invoke-super {v2, v3}, Landroidx/dynamicanimation/animation/DynamicAnimation;->setMaxValue(F)Landroidx/dynamicanimation/animation/DynamicAnimation;

    move-result-object v2

    .line 124
    move-object v2, v0

    move-object v0, v2

    return-object v0
.end method

.method public bridge synthetic setMinValue(F)Landroidx/dynamicanimation/animation/DynamicAnimation;
    .registers 6

    .prologue
    .line 41
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/FlingAnimation;->setMinValue(F)Landroidx/dynamicanimation/animation/FlingAnimation;

    move-result-object v2

    move-object v0, v2

    return-object v0
.end method

.method public setMinValue(F)Landroidx/dynamicanimation/animation/FlingAnimation;
    .registers 6

    .prologue
    .line 110
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    invoke-super {v2, v3}, Landroidx/dynamicanimation/animation/DynamicAnimation;->setMinValue(F)Landroidx/dynamicanimation/animation/DynamicAnimation;

    move-result-object v2

    .line 111
    move-object v2, v0

    move-object v0, v2

    return-object v0
.end method

.method public bridge synthetic setStartVelocity(F)Landroidx/dynamicanimation/animation/DynamicAnimation;
    .registers 6

    .prologue
    .line 41
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/FlingAnimation;->setStartVelocity(F)Landroidx/dynamicanimation/animation/FlingAnimation;

    move-result-object v2

    move-object v0, v2

    return-object v0
.end method

.method public setStartVelocity(F)Landroidx/dynamicanimation/animation/FlingAnimation;
    .registers 6

    .prologue
    .line 150
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    invoke-super {v2, v3}, Landroidx/dynamicanimation/animation/DynamicAnimation;->setStartVelocity(F)Landroidx/dynamicanimation/animation/DynamicAnimation;

    move-result-object v2

    .line 151
    move-object v2, v0

    move-object v0, v2

    return-object v0
.end method

.method setValueThreshold(F)V
    .registers 6

    .prologue
    .line 191
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    iget-object v2, v2, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move v3, v1

    invoke-virtual {v2, v3}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->setValueThreshold(F)V

    .line 192
    return-void
.end method

.method updateValueAndVelocity(J)Z
    .registers 14

    .prologue
    .line 157
    move-object v1, p0

    move-wide v2, p1

    move-object v5, v1

    iget-object v5, v5, Landroidx/dynamicanimation/animation/FlingAnimation;->mFlingForce:Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;

    move-object v6, v1

    iget v6, v6, Landroidx/dynamicanimation/animation/FlingAnimation;->mValue:F

    move-object v7, v1

    iget v7, v7, Landroidx/dynamicanimation/animation/FlingAnimation;->mVelocity:F

    move-wide v8, v2

    invoke-virtual {v5, v6, v7, v8, v9}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->updateValueAndVelocity(FFJ)Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    move-result-object v5

    move-object v4, v5

    .line 158
    move-object v5, v1

    move-object v6, v4

    iget v6, v6, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;->mValue:F

    iput v6, v5, Landroidx/dynamicanimation/animation/FlingAnimation;->mValue:F

    .line 159
    move-object v5, v1

    move-object v6, v4

    iget v6, v6, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;->mVelocity:F

    iput v6, v5, Landroidx/dynamicanimation/animation/FlingAnimation;->mVelocity:F

    .line 162
    move-object v5, v1

    iget v5, v5, Landroidx/dynamicanimation/animation/FlingAnimation;->mValue:F

    move-object v6, v1

    iget v6, v6, Landroidx/dynamicanimation/animation/FlingAnimation;->mMinValue:F

    cmpg-float v5, v5, v6

    if-gez v5, :cond_30

    .line 163
    move-object v5, v1

    move-object v6, v1

    iget v6, v6, Landroidx/dynamicanimation/animation/FlingAnimation;->mMinValue:F

    iput v6, v5, Landroidx/dynamicanimation/animation/FlingAnimation;->mValue:F

    .line 164
    const/4 v5, 0x1

    move v1, v5

    .line 174
    :goto_2f
    return v1

    .line 166
    :cond_30
    move-object v5, v1

    iget v5, v5, Landroidx/dynamicanimation/animation/FlingAnimation;->mValue:F

    move-object v6, v1

    iget v6, v6, Landroidx/dynamicanimation/animation/FlingAnimation;->mMaxValue:F

    cmpl-float v5, v5, v6

    if-lez v5, :cond_43

    .line 167
    move-object v5, v1

    move-object v6, v1

    iget v6, v6, Landroidx/dynamicanimation/animation/FlingAnimation;->mMaxValue:F

    iput v6, v5, Landroidx/dynamicanimation/animation/FlingAnimation;->mValue:F

    .line 168
    const/4 v5, 0x1

    move v1, v5

    goto :goto_2f

    .line 171
    :cond_43
    move-object v5, v1

    move-object v6, v1

    iget v6, v6, Landroidx/dynamicanimation/animation/FlingAnimation;->mValue:F

    move-object v7, v1

    iget v7, v7, Landroidx/dynamicanimation/animation/FlingAnimation;->mVelocity:F

    invoke-virtual {v5, v6, v7}, Landroidx/dynamicanimation/animation/FlingAnimation;->isAtEquilibrium(FF)Z

    move-result v5

    if-eqz v5, :cond_53

    .line 172
    const/4 v5, 0x1

    move v1, v5

    goto :goto_2f

    .line 174
    :cond_53
    const/4 v5, 0x0

    move v1, v5

    goto :goto_2f
.end method

###### Class androidx.dynamicanimation.animation.FlingAnimation.DragForce (androidx.dynamicanimation.animation.FlingAnimation$DragForce)
.class final Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;
.super Ljava/lang/Object;
.source "FlingAnimation.java"

# interfaces
.implements Landroidx/dynamicanimation/animation/Force;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/dynamicanimation/animation/FlingAnimation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "DragForce"
.end annotation


# static fields
.field private static final DEFAULT_FRICTION:F = -4.2f

.field private static final VELOCITY_THRESHOLD_MULTIPLIER:F = 62.5f


# instance fields
.field private mFriction:F

.field private final mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

.field private mVelocityThreshold:F


# direct methods
.method constructor <init>()V
    .registers 6

    .prologue
    .line 194
    move-object v0, p0

    move-object v1, v0

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 202
    move-object v1, v0

    const v2, -0x3f79999a    # -4.2f

    iput v2, v1, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    .line 206
    move-object v1, v0

    new-instance v2, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    move-object v4, v2

    move-object v2, v4

    move-object v3, v4

    invoke-direct {v3}, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;-><init>()V

    iput-object v2, v1, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    return-void
.end method


# virtual methods
.method public getAcceleration(FF)F
    .registers 8

    .prologue
    .line 228
    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, v2

    move-object v4, v0

    iget v4, v4, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    mul-float/2addr v3, v4

    move v0, v3

    return v0
.end method

.method getFrictionScalar()F
    .registers 4

    .prologue
    .line 213
    move-object v0, p0

    move-object v1, v0

    iget v1, v1, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    const v2, -0x3f79999a    # -4.2f

    div-float/2addr v1, v2

    move v0, v1

    return v0
.end method

.method public isAtEquilibrium(FF)Z
    .registers 8

    .prologue
    .line 233
    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, v2

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    move-object v4, v0

    iget v4, v4, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mVelocityThreshold:F

    cmpg-float v3, v3, v4

    if-gez v3, :cond_12

    const/4 v3, 0x1

    :goto_10
    move v0, v3

    return v0

    :cond_12
    const/4 v3, 0x0

    goto :goto_10
.end method

.method setFrictionScalar(F)V
    .registers 7

    .prologue
    .line 209
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    const v4, -0x3f79999a    # -4.2f

    mul-float/2addr v3, v4

    iput v3, v2, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    .line 210
    return-void
.end method

.method setValueThreshold(F)V
    .registers 7

    .prologue
    .line 237
    move-object v0, p0

    move v1, p1

    move-object v2, v0

    move v3, v1

    const/high16 v4, 0x427a0000    # 62.5f

    mul-float/2addr v3, v4

    iput v3, v2, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mVelocityThreshold:F

    .line 238
    return-void
.end method

.method updateValueAndVelocity(FFJ)Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;
    .registers 18

    .prologue
    .line 217
    move-object v0, p0

    move v1, p1

    move v2, p2

    move-wide/from16 v3, p3

    move-object v5, v0

    iget-object v5, v5, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    move v6, v2

    float-to-double v6, v6

    move-wide v8, v3

    long-to-float v8, v8

    const/high16 v9, 0x447a0000    # 1000.0f

    div-float/2addr v8, v9

    move-object v9, v0

    iget v9, v9, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    mul-float/2addr v8, v9

    float-to-double v8, v8

    invoke-static {v8, v9}, Ljava/lang/Math;->exp(D)D

    move-result-wide v8

    mul-double/2addr v6, v8

    double-to-float v6, v6

    iput v6, v5, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;->mVelocity:F

    .line 218
    move-object v5, v0

    iget-object v5, v5, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    move v6, v1

    move v7, v2

    move-object v8, v0

    iget v8, v8, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    div-float/2addr v7, v8

    sub-float/2addr v6, v7

    float-to-double v6, v6

    move v8, v2

    move-object v9, v0

    iget v9, v9, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    div-float/2addr v8, v9

    float-to-double v8, v8

    move-object v10, v0

    iget v10, v10, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mFriction:F

    move-wide v11, v3

    long-to-float v11, v11

    mul-float/2addr v10, v11

    const/high16 v11, 0x447a0000    # 1000.0f

    div-float/2addr v10, v11

    float-to-double v10, v10

    .line 219
    invoke-static {v10, v11}, Ljava/lang/Math;->exp(D)D

    move-result-wide v10

    mul-double/2addr v8, v10

    add-double/2addr v6, v8

    double-to-float v6, v6

    iput v6, v5, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;->mValue:F

    .line 220
    move-object v5, v0

    move-object v6, v0

    iget-object v6, v6, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    iget v6, v6, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;->mValue:F

    move-object v7, v0

    iget-object v7, v7, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    iget v7, v7, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;->mVelocity:F

    invoke-virtual {v5, v6, v7}, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->isAtEquilibrium(FF)Z

    move-result v5

    if-eqz v5, :cond_57

    .line 221
    move-object v5, v0

    iget-object v5, v5, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    const/4 v6, 0x0

    iput v6, v5, Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;->mVelocity:F

    .line 223
    :cond_57
    move-object v5, v0

    iget-object v5, v5, Landroidx/dynamicanimation/animation/FlingAnimation$DragForce;->mMassState:Landroidx/dynamicanimation/animation/DynamicAnimation$MassState;

    move-object v0, v5

    return-object v0
.end method
