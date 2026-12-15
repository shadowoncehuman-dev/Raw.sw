package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c implements l2 {
    public Double A;
    public Long B;
    public Double C;
    public Long D;
    public Long E;
    public Long F;
    public Long G;
    public Long H;
    public ConcurrentHashMap I;
    public Long x;
    public Double y;
    public Long z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (io.sentry.util.c.i(this.x, cVar.x) && io.sentry.util.c.i(this.y, cVar.y) && io.sentry.util.c.i(this.z, cVar.z) && io.sentry.util.c.i(this.A, cVar.A) && io.sentry.util.c.i(this.B, cVar.B) && io.sentry.util.c.i(this.C, cVar.C) && io.sentry.util.c.i(this.D, cVar.D) && io.sentry.util.c.i(this.E, cVar.E) && io.sentry.util.c.i(this.F, cVar.F) && io.sentry.util.c.i(this.G, cVar.G) && io.sentry.util.c.i(this.H, cVar.H)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("gc.total_count").q(this.x);
        }
        if (this.y != null) {
            n3Var.y("gc.total_time").q(this.y);
        }
        if (this.z != null) {
            n3Var.y("gc.blocking_count").q(this.z);
        }
        if (this.A != null) {
            n3Var.y("gc.blocking_time").q(this.A);
        }
        if (this.B != null) {
            n3Var.y("gc.pre_oome_count").q(this.B);
        }
        if (this.C != null) {
            n3Var.y("gc.waiting_time").q(this.C);
        }
        if (this.D != null) {
            n3Var.y("memory.free").q(this.D);
        }
        if (this.E != null) {
            n3Var.y("memory.free_until_gc").q(this.E);
        }
        if (this.F != null) {
            n3Var.y("memory.free_until_oome").q(this.F);
        }
        if (this.G != null) {
            n3Var.y("memory.total").q(this.G);
        }
        if (this.H != null) {
            n3Var.y("memory.max").q(this.H);
        }
        ConcurrentHashMap concurrentHashMap = this.I;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.I, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
