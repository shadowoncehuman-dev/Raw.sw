package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.io.File;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g52 extends go3 implements Function1 {
    public static final g52 A;
    public static final g52 y;
    public static final g52 z;
    public final /* synthetic */ int x;

    static {
        int i = 1;
        y = new g52(i, 0);
        z = new g52(i, 1);
        A = new g52(i, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g52(int i, int i2) {
        super(i);
        this.x = i2;
    }

    public final Object invoke(Object obj) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new mq6(absolutePath);
            case NotificationsService.ERROR_CODE /* 1 */:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                return pa3.n(new StringBuilder("  "), ((da5) entry.getKey()).a, " = ", value instanceof byte[] ? zk.j0((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            default:
                wq0 wq0Var = (wq0) obj;
                wq0Var.getClass();
                return wq0Var.getClass().getSimpleName();
        }
    }
}
