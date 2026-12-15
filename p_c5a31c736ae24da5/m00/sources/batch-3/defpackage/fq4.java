package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import expo.modules.notifications.service.NotificationsService;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lfq4;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "notification-image_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class fq4 extends hf4 {
    public final ExecutorService a;

    public fq4() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new gc(1));
        executorServiceNewSingleThreadExecutor.getClass();
        this.a = executorServiceNewSingleThreadExecutor;
    }

    public static final boolean a(fq4 fq4Var, Context context, String str, String str2) throws InterruptedException, IOException {
        byte[] byteArray;
        Bitmap bitmapB;
        StatusBarNotification statusBarNotificationC;
        if (!m17.s0(str)) {
            Object systemService = context.getSystemService(NotificationsService.NOTIFICATION_KEY);
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                URL url = new URL(str2);
                if (t73.d(url.getProtocol(), "https") || t73.d(url.getProtocol(), "http")) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() + 15000;
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    uRLConnectionOpenConnection.getClass();
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    try {
                        httpURLConnection.setConnectTimeout(8000);
                        httpURLConnection.setReadTimeout(8000);
                        httpURLConnection.setInstanceFollowRedirects(true);
                        int responseCode = httpURLConnection.getResponseCode();
                        if (200 <= responseCode && responseCode < 300 && httpURLConnection.getContentLengthLong() <= 5242880) {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            try {
                                inputStream.getClass();
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[16384];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i == -1) {
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        break;
                                    }
                                    if (byteArrayOutputStream.size() + i <= 5242880 && SystemClock.elapsedRealtime() <= jElapsedRealtime) {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                    byteArray = null;
                                    break;
                                }
                                inputStream.close();
                                if (byteArray != null) {
                                    bitmapB = b(byteArray);
                                    httpURLConnection.disconnect();
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    qj8.f(inputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        httpURLConnection.disconnect();
                        bitmapB = null;
                    } catch (Throwable th3) {
                        httpURLConnection.disconnect();
                        throw th3;
                    }
                } else {
                    bitmapB = null;
                }
                if (bitmapB != null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 20) {
                            statusBarNotificationC = null;
                            break;
                        }
                        statusBarNotificationC = c(notificationManager, str);
                        if (statusBarNotificationC != null) {
                            break;
                        }
                        if (i2 < 19) {
                            Thread.sleep(150L);
                        }
                        i2++;
                    }
                    if (statusBarNotificationC != null) {
                        Notification notificationBuild = Notification.Builder.recoverBuilder(context, statusBarNotificationC.getNotification()).setLargeIcon(bitmapB).setStyle(new Notification.BigPictureStyle().bigPicture(bitmapB).bigLargeIcon((Bitmap) null)).setOnlyAlertOnce(true).build();
                        notificationBuild.getClass();
                        if (c(notificationManager, str) != null) {
                            notificationManager.notify(statusBarNotificationC.getTag(), statusBarNotificationC.getId(), notificationBuild);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static Bitmap b(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int iMax = Math.max(options.outWidth, options.outHeight);
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            return null;
        }
        int i = 1;
        while (true) {
            int i2 = i * 2;
            if (iMax / i2 < 1024) {
                break;
            }
            i = i2;
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        int iMax2 = Math.max(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
        if (iMax2 <= 1024) {
            return bitmapDecodeByteArray;
        }
        float f = 1024.0f / iMax2;
        int iK = vl8.K(bitmapDecodeByteArray.getWidth() * f);
        if (iK < 1) {
            iK = 1;
        }
        int iK2 = vl8.K(bitmapDecodeByteArray.getHeight() * f);
        if (iK2 < 1) {
            iK2 = 1;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iK, iK2, true);
        bitmapCreateScaledBitmap.getClass();
        if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
            bitmapDecodeByteArray.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    public static StatusBarNotification c(NotificationManager notificationManager, String str) {
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        activeNotifications.getClass();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            if (t73.d(statusBarNotification.getTag(), str) && statusBarNotification.getId() == 0) {
                return statusBarNotification;
            }
        }
        return null;
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", fq4.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            lf4Var.l = "NotificationImage";
            ih7 ih7Var = ((ru4) lf4Var).a;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            Object obj = null;
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.i), ld4.C);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.d(String.class));
                }
                kdVar = new kd(lh7VarG, ih7Var);
            }
            Map map2 = od.a;
            kd kdVar2 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.i), ld4.D);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (!(z46Var2 instanceof z46)) {
                    obj = z46Var2;
                }
                lh7 lh7VarG2 = (lh7) obj;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(String.class));
                }
                kdVar2 = new kd(lh7VarG2, ih7Var);
            }
            ((ru4) lf4Var).f.put("attachBigPicture", new im("attachBigPicture", new kd[]{kdVar, kdVar2}, new nd2(this, 5), 0));
            LinkedHashMap linkedHashMap = lf4Var.n;
            fv1 fv1Var = fv1.y;
            linkedHashMap.put(fv1Var, new fz(fv1Var, new o4(28, this)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
