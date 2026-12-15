package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aq4 extends ko8 {
    public IconCompat A;
    public boolean B;
    public IconCompat z;

    @Override // defpackage.ko8
    public final String J0() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // defpackage.ko8
    public final void w0(wd7 wd7Var) {
        Bitmap bitmapA;
        Notification.Builder builder = (Notification.Builder) wd7Var.A;
        Context context = (Context) wd7Var.z;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(null);
        IconCompat iconCompat = this.z;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                zp4.a(bigContentTitle, iconCompat.f(context));
            } else {
                int iV = iconCompat.a;
                if (iV == -1) {
                    iV = hj7.v(iconCompat.b);
                }
                if (iV == 1) {
                    IconCompat iconCompat2 = this.z;
                    int i = iconCompat2.a;
                    if (i == -1) {
                        Object obj = iconCompat2.b;
                        bitmapA = obj instanceof Bitmap ? (Bitmap) obj : null;
                    } else if (i == 1) {
                        bitmapA = (Bitmap) iconCompat2.b;
                    } else {
                        if (i != 5) {
                            p70.r(iconCompat2, "called getBitmap() on ");
                            return;
                        }
                        bitmapA = IconCompat.a((Bitmap) iconCompat2.b, true);
                    }
                    bigContentTitle = bigContentTitle.bigPicture(bitmapA);
                }
            }
        }
        if (this.B) {
            IconCompat iconCompat3 = this.A;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(iconCompat3.f(context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            zp4.c(bigContentTitle, false);
            zp4.b(bigContentTitle, null);
        }
    }
}
