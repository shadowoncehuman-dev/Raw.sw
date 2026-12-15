package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e0 implements l2 {
    public String A;
    public Boolean B;
    public Boolean C;
    public Boolean D;
    public Boolean E;
    public c0 F;
    public Map G;
    public ConcurrentHashMap H;
    public Long x;
    public Integer y;
    public String z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("id").q(this.x);
        }
        if (this.y != null) {
            n3Var.y("priority").q(this.y);
        }
        if (this.z != null) {
            n3Var.y("name").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("state").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("crashed").w(this.B);
        }
        if (this.C != null) {
            n3Var.y("current").w(this.C);
        }
        if (this.D != null) {
            n3Var.y("daemon").w(this.D);
        }
        if (this.E != null) {
            n3Var.y("main").w(this.E);
        }
        if (this.F != null) {
            n3Var.y("stacktrace").v(iLogger, this.F);
        }
        if (this.G != null) {
            n3Var.y("held_locks").v(iLogger, this.G);
        }
        ConcurrentHashMap concurrentHashMap = this.H;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.H, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
