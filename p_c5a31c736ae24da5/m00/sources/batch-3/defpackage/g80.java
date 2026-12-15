package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Log;
import expo.modules.notifications.service.NotificationsService;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g80 implements i21 {
    public final /* synthetic */ int x;
    public final Object y;

    public g80(Drawable drawable) {
        this.x = 1;
        drawable.getClass();
        this.y = drawable;
    }

    public final Class b() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return ByteBuffer.class;
            case NotificationsService.ERROR_CODE /* 1 */:
                return Drawable.class;
            default:
                return this.y.getClass();
        }
    }

    public final void c() {
        int i = this.x;
    }

    public final void cancel() {
        int i = this.x;
    }

    public final void d(ib5 ib5Var, h21 h21Var) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                try {
                    h21Var.s(k80.a((File) obj));
                } catch (IOException e) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                    }
                    h21Var.e(e);
                    return;
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ib5Var.getClass();
                h21Var.s((Drawable) obj);
                break;
            default:
                h21Var.s(obj);
                break;
        }
    }

    public final u21 f() {
        int i = this.x;
        return u21.x;
    }

    public /* synthetic */ g80(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    private final void a() {
    }

    private final void e() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }
}
