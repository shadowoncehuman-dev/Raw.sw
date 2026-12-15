package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a implements l2 {
    public String A;
    public String B;
    public String C;
    public String D;
    public AbstractMap E;
    public List F;
    public String G;
    public Boolean H;
    public Boolean I;
    public List J;
    public ConcurrentHashMap K;
    public String x;
    public Date y;
    public String z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return io.sentry.util.c.i(this.x, aVar.x) && io.sentry.util.c.i(this.y, aVar.y) && io.sentry.util.c.i(this.z, aVar.z) && io.sentry.util.c.i(this.A, aVar.A) && io.sentry.util.c.i(this.B, aVar.B) && io.sentry.util.c.i(this.C, aVar.C) && io.sentry.util.c.i(this.D, aVar.D) && io.sentry.util.c.i(this.E, aVar.E) && io.sentry.util.c.i(this.H, aVar.H) && io.sentry.util.c.i(this.F, aVar.F) && io.sentry.util.c.i(this.G, aVar.G) && io.sentry.util.c.i(this.I, aVar.I) && io.sentry.util.c.i(this.J, aVar.J);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.H, this.F, this.G, this.I, this.J});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("app_identifier").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("app_start_time").v(iLogger, this.y);
        }
        if (this.z != null) {
            n3Var.y("device_app_hash").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("build_type").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("app_name").d(this.B);
        }
        if (this.C != null) {
            n3Var.y("app_version").d(this.C);
        }
        if (this.D != null) {
            n3Var.y("app_build").d(this.D);
        }
        AbstractMap abstractMap = this.E;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            n3Var.y("permissions").v(iLogger, this.E);
        }
        if (this.H != null) {
            n3Var.y("in_foreground").w(this.H);
        }
        if (this.F != null) {
            n3Var.y("view_names").v(iLogger, this.F);
        }
        if (this.G != null) {
            n3Var.y("start_type").d(this.G);
        }
        if (this.I != null) {
            n3Var.y("is_split_apks").w(this.I);
        }
        List list = this.J;
        if (list != null && !list.isEmpty()) {
            n3Var.y("split_names").v(iLogger, this.J);
        }
        ConcurrentHashMap concurrentHashMap = this.K;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                n3Var.y(str).v(iLogger, this.K.get(str));
            }
        }
        n3Var.j();
    }
}
