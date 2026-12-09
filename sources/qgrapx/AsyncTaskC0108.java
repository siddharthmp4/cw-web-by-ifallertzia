package qgrapx;

import android.app.NotificationManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.AsyncTask;
import androidx.core.app.NotificationCompat;
import com.careerwillapp.ABhi.FCMService;
import java.net.URL;

/* JADX INFO: renamed from: qgrapx.ۦۙۧ, reason: contains not printable characters */
/* JADX INFO: compiled from: FCMService.java */
/* JADX INFO: loaded from: classes9.dex */
public class AsyncTaskC0108 extends AsyncTask<String, Void, Bitmap> {

    /* JADX INFO: renamed from: ۦۢۦ, reason: contains not printable characters */
    final /* synthetic */ FCMService f652;

    /* JADX INFO: renamed from: ۦۢ۬, reason: contains not printable characters */
    private NotificationCompat.Builder f653;

    public AsyncTaskC0108(FCMService fCMService, NotificationCompat.Builder builder) {
        this.f652 = fCMService;
        this.f653 = builder;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Bitmap doInBackground(String... strArr) {
        try {
            return BitmapFactory.decodeStream(new URL(strArr[0]).openStream());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public void onPostExecute(Bitmap bitmap) {
        NotificationManager notificationManager = (NotificationManager) this.f652.getSystemService(C0343.m2530("OzsyRF48NydZUTo6"));
        if (bitmap != null) {
            this.f653.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(m2250(bitmap, 120)).bigLargeIcon(null));
        }
        if (notificationManager != null) {
            notificationManager.notify((int) System.currentTimeMillis(), this.f653.build());
        }
    }

    /* JADX INFO: renamed from: ۥ, reason: contains not printable characters */
    public Bitmap m2250(Bitmap bitmap, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12025255);
        float f = i;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }
}
