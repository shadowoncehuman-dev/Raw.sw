package io.sentry;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g5 implements l2 {
    public final String A;
    public final q5 B;
    public final int C;
    public final Callable D;
    public final String E;
    public final Callable F;
    public HashMap G;
    public final String x;
    public final Integer y;
    public final String z;

    public g5(q5 q5Var, int i, Callable callable, String str, String str2, String str3, String str4, Integer num, Callable callable2) {
        io.sentry.util.c.s(q5Var, "type is required");
        this.B = q5Var;
        this.x = str;
        this.C = i;
        this.z = str2;
        this.D = callable;
        this.E = str3;
        this.A = str4;
        this.y = num;
        this.F = callable2;
    }

    public final int a() {
        Callable callable = this.D;
        if (callable == null) {
            return this.C;
        }
        try {
            return ((Integer) callable.call()).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        String str = this.x;
        if (str != null) {
            n3Var.y("content_type").d(str);
        }
        String str2 = this.z;
        if (str2 != null) {
            n3Var.y("filename").d(str2);
        }
        n3Var.y("type").v(iLogger, this.B);
        String str3 = this.E;
        if (str3 != null) {
            n3Var.y("attachment_type").d(str3);
        }
        String str4 = this.A;
        if (str4 != null) {
            n3Var.y("platform").d(str4);
        }
        Integer num = this.y;
        if (num != null) {
            n3Var.y("item_count").q(num);
        }
        n3Var.y("length").b(a());
        Integer num2 = null;
        Callable callable = this.F;
        if (callable != null) {
            try {
                num2 = (Integer) callable.call();
            } catch (Throwable unused) {
            }
        }
        if (num2 != null) {
            n3Var.y("meta_length").q(num2);
        }
        HashMap map = this.G;
        if (map != null) {
            for (String str5 : map.keySet()) {
                Object obj = this.G.get(str5);
                n3Var.y(str5);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
    }

    public g5(q5 q5Var, Callable callable, String str, String str2, String str3, String str4, Integer num) {
        this(q5Var, -1, callable, str, str2, str3, str4, num, null);
    }

    public g5(q5 q5Var, Callable callable, String str, String str2, String str3) {
        this(q5Var, callable, str, str2, str3, null, null);
    }
}
