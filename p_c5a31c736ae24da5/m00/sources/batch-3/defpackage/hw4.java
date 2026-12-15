package defpackage;

import expo.modules.notifications.service.NotificationsService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hw4 implements ef4 {
    public static volatile yv4 c;
    public final /* synthetic */ int a;
    public final yv4 b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hw4() {
        this(c, 0);
        this.a = 0;
        if (c == null) {
            synchronized (hw4.class) {
                try {
                    if (c == null) {
                        c = new yv4();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final df4 a(r57 r57Var) {
        int i = this.a;
        yv4 yv4Var = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return new ko2(yv4Var, 1);
            default:
                return new ko2(yv4Var, 0);
        }
    }

    public /* synthetic */ hw4(yv4 yv4Var, int i) {
        this.a = i;
        this.b = yv4Var;
    }
}
