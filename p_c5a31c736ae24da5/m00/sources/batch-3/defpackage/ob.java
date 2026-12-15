package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ob implements p36 {
    public final /* synthetic */ int x;
    public final Object y;

    public ob(byte[] bArr) {
        this.x = 1;
        xq7.j(bArr, "Argument must not be null");
        this.y = bArr;
    }

    public final Class a() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return Drawable.class;
            case NotificationsService.ERROR_CODE /* 1 */:
                return byte[].class;
            case 2:
                return this.y.getClass();
            default:
                return Bitmap.class;
        }
    }

    public final int e() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return hl0.I(Bitmap.Config.ARGB_8888) * l5.w((AnimatedImageDrawable) this.y) * l5.a((AnimatedImageDrawable) this.y) * 2;
            case NotificationsService.ERROR_CODE /* 1 */:
                return ((byte[]) this.y).length;
            case 2:
                return 1;
            default:
                return hl0.H((Bitmap) this.y);
        }
    }

    public final Object get() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return (AnimatedImageDrawable) this.y;
            case NotificationsService.ERROR_CODE /* 1 */:
                return (byte[]) this.y;
            case 2:
                return this.y;
            default:
                return (Bitmap) this.y;
        }
    }

    public final void recycle() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                l5.k((AnimatedImageDrawable) this.y);
                l5.z((AnimatedImageDrawable) this.y);
                break;
        }
    }

    public /* synthetic */ ob(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public ob(Object obj) {
        this.x = 2;
        xq7.j(obj, "Argument must not be null");
        this.y = obj;
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
