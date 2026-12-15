package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.AbstractMap;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o implements l2 {
    public Boolean A;
    public AbstractMap B;
    public AbstractMap C;
    public Boolean D;
    public Integer E;
    public Integer F;
    public Boolean G;
    public HashMap H;
    public String x;
    public String y;
    public String z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("type").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("description").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("help_link").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("handled").w(this.A);
        }
        if (this.B != null) {
            n3Var.y("meta").v(iLogger, this.B);
        }
        if (this.C != null) {
            n3Var.y("data").v(iLogger, this.C);
        }
        if (this.D != null) {
            n3Var.y("synthetic").w(this.D);
        }
        if (this.E != null) {
            n3Var.y("exception_id").v(iLogger, this.E);
        }
        if (this.F != null) {
            n3Var.y("parent_id").v(iLogger, this.F);
        }
        if (this.G != null) {
            n3Var.y("is_exception_group").w(this.G);
        }
        HashMap map = this.H;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.H.get(str));
            }
        }
        n3Var.j();
    }
}
