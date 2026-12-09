###### Class com.google.firebase.platforminfo.DefaultUserAgentPublisher$$Lambda$1 (com.google.firebase.platforminfo.DefaultUserAgentPublisher$$Lambda$1)
.class final synthetic Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;
.super Ljava/lang/Object;
.source "DefaultUserAgentPublisher.java"

# interfaces
.implements Lcom/google/firebase/components/ComponentFactory;


# static fields
.field private static final instance:Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;

    invoke-direct {v0}, Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;-><init>()V

    sput-object v0, Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;->instance:Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static lambdaFactory$()Lcom/google/firebase/components/ComponentFactory;
    .registers 1

    sget-object v0, Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;->instance:Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher$$Lambda$1;

    return-object v0
.end method


# virtual methods
.method public create(Lcom/google/firebase/components/ComponentContainer;)Ljava/lang/Object;
    .registers 2

    invoke-static {p1}, Lcom/google/firebase/platforminfo/DefaultUserAgentPublisher;->lambda$component$0(Lcom/google/firebase/components/ComponentContainer;)Lcom/google/firebase/platforminfo/UserAgentPublisher;

    move-result-object p1

    return-object p1
.end method
