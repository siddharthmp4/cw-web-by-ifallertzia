###### Class androidx.core.location.LocationListenerCompat (androidx.core.location.LocationListenerCompat)
.class public interface abstract Landroidx/core/location/LocationListenerCompat;
.super Ljava/lang/Object;
.source "LocationListenerCompat.java"

# interfaces
.implements Landroid/location/LocationListener;


# virtual methods
.method public abstract onProviderDisabled(Ljava/lang/String;)V
.end method

.method public abstract onProviderEnabled(Ljava/lang/String;)V
.end method

.method public abstract onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
.end method

###### Class androidx.core.location.LocationListenerCompat.CC (androidx.core.location.LocationListenerCompat$-CC)
.class public final synthetic Landroidx/core/location/LocationListenerCompat$-CC;
.super Ljava/lang/Object;
.source "LocationListenerCompat.java"


# direct methods
.method public static $default$onProviderDisabled(Landroidx/core/location/LocationListenerCompat;Ljava/lang/String;)V
    .registers 2
    .param p0, "_this"    # Landroidx/core/location/LocationListenerCompat;
    .param p1, "provider"    # Ljava/lang/String;

    .line 37
    return-void
.end method

.method public static $default$onProviderEnabled(Landroidx/core/location/LocationListenerCompat;Ljava/lang/String;)V
    .registers 2
    .param p0, "_this"    # Landroidx/core/location/LocationListenerCompat;
    .param p1, "provider"    # Ljava/lang/String;

    .line 34
    return-void
.end method

.method public static $default$onStatusChanged(Landroidx/core/location/LocationListenerCompat;Ljava/lang/String;ILandroid/os/Bundle;)V
    .registers 4
    .param p0, "_this"    # Landroidx/core/location/LocationListenerCompat;
    .param p1, "provider"    # Ljava/lang/String;
    .param p2, "status"    # I
    .param p3, "extras"    # Landroid/os/Bundle;

    .line 31
    return-void
.end method
