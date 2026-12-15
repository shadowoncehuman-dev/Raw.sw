package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d98 extends uo2 {
    public static final s58 k = new s58("ClientTelemetry.API", new x78(2), new v60(14));
    public static final s58 l = new s58("SmsRetriever.API", new x78(6), new v60(14));
    public static int m = 1;

    public or8 c(j87 j87Var) {
        f40 f40Var = new f40(3);
        f40Var.b = 0;
        f40Var.e = new v22[]{ve2.n};
        f40Var.c = false;
        f40Var.d = new ax5(j87Var);
        return b(2, f40Var.a());
    }

    public or8 d() {
        f40 f40Var = new f40(3);
        f40Var.c = true;
        f40Var.d = new ph4(12, this);
        f40Var.e = new v22[]{ml6.f};
        f40Var.b = 1567;
        return b(1, f40Var.a());
    }

    public or8 e() {
        f40 f40Var = new f40(3);
        f40Var.c = true;
        f40Var.d = new bj4(this);
        f40Var.e = new v22[]{ml6.g};
        f40Var.b = 1568;
        return b(1, f40Var.a());
    }

    public synchronized int f() {
        int i;
        try {
            i = m;
            if (i == 1) {
                Context context = this.a;
                vo2 vo2Var = vo2.e;
                int iB = vo2Var.b(context, 12451000);
                if (iB == 0) {
                    i = 4;
                    m = 4;
                } else if (vo2Var.a(iB, context, null) != null || to1.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i = 2;
                    m = 2;
                } else {
                    i = 3;
                    m = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
