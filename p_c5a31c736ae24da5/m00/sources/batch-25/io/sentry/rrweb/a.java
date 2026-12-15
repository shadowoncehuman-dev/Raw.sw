package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.r5;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a extends b implements l2 {
    public double A;
    public String B;
    public String C;
    public String D;
    public r5 E;
    public ConcurrentHashMap F;
    public HashMap G;
    public ConcurrentHashMap H;
    public ConcurrentHashMap I;
    public String z;

    public a() {
        super(c.Custom);
        this.z = "breadcrumb";
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").v(iLogger, this.x);
        n3Var.y("timestamp").b(this.y);
        n3Var.y("data");
        n3Var.l();
        n3Var.y("tag").d(this.z);
        n3Var.y("payload");
        n3Var.l();
        if (this.B != null) {
            n3Var.y("type").d(this.B);
        }
        n3Var.y("timestamp").v(iLogger, BigDecimal.valueOf(this.A));
        if (this.C != null) {
            n3Var.y("category").d(this.C);
        }
        if (this.D != null) {
            n3Var.y("message").d(this.D);
        }
        if (this.E != null) {
            n3Var.y("level").v(iLogger, this.E);
        }
        if (this.F != null) {
            n3Var.y("data").v(iLogger, this.F);
        }
        ConcurrentHashMap concurrentHashMap = this.H;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.H, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
        ConcurrentHashMap concurrentHashMap2 = this.I;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                io.sentry.e.a(this.I, str2, n3Var, str2, iLogger);
            }
        }
        n3Var.j();
        HashMap map = this.G;
        if (map != null) {
            for (String str3 : map.keySet()) {
                Object obj = this.G.get(str3);
                n3Var.y(str3);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
    }
}
