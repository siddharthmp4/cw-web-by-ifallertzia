package com.careerwillapp.ABhi;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import qgrapx.AsyncTaskC0108;
import qgrapx.C0343;

/* JADX INFO: loaded from: classes6.dex */
public class FCMService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: ۦۤ۫ۥ, reason: contains not printable characters */
    private static final String f106 = "fcm_channel";

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        if (remoteMessage.getData().size() > 0) {
            m408(remoteMessage.getData().get("title"), remoteMessage.getData().get("body"), remoteMessage.getData().get("image"), remoteMessage.getData().get("extraData"), remoteMessage.getData().get("liveLink"));
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    private void m408(String str, String str2, String str3, String str4, String str5) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("message", str2);
        intent.putExtra("image", str3);
        intent.putExtra("extraDataValue", str4);
        intent.putExtra("liveDataLink", str5);
        intent.addFlags(67108864);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(f106, "FCM Channel", 4);
            notificationManager.createNotificationChannel(notificationChannel);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(-16776961);
            notificationChannel.enableVibration(true);
            notificationChannel.setVibrationPattern(new long[]{100, 200, 300});
        }
        new AsyncTaskC0108(this, new NotificationCompat.Builder(this, f106).setSmallIcon(R.drawable.splash_logo).setAutoCancel(true).setContentTitle(str).setContentText(str2).setStyle(new NotificationCompat.BigTextStyle().setBigContentTitle(str).bigText(str2)).setContentIntent(activity)).execute(str3);
    }
}
