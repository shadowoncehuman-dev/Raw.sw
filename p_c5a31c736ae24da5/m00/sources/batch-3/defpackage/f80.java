package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f80 implements t36 {
    public final /* synthetic */ int a;
    public final m10 b;

    public f80(int i) {
        this.a = i;
        switch (i) {
            case NotificationsService.ERROR_CODE /* 1 */:
                this.b = new m10(0);
                break;
            default:
                this.b = new m10(0);
                break;
        }
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj, hy4 hy4Var) {
        switch (this.a) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
            default:
                break;
        }
        return true;
    }

    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        int i3 = this.a;
        m10 m10Var = this.b;
        switch (i3) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return m10Var.c(l10.h((ByteBuffer) obj), i, i2, hy4Var);
            default:
                return m10Var.c(l10.h(k80.b((InputStream) obj)), i, i2, hy4Var);
        }
    }
}
