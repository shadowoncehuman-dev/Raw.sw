package io.sentry;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t6 extends v4 implements l2 {
    public File M;
    public int Q;
    public Date S;
    public HashMap X;
    public io.sentry.protocol.w P = new io.sentry.protocol.w();
    public String N = "replay_event";
    public s6 O = s6.SESSION;
    public List U = new ArrayList();
    public List V = new ArrayList();
    public List W = new ArrayList();
    public List T = new ArrayList();
    public Date R = new Date();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t6.class == obj.getClass()) {
            t6 t6Var = (t6) obj;
            if (this.Q == t6Var.Q && io.sentry.util.c.i(this.N, t6Var.N) && this.O == t6Var.O && io.sentry.util.c.i(this.P, t6Var.P) && io.sentry.util.c.i(this.T, t6Var.T) && io.sentry.util.c.i(this.U, t6Var.U) && io.sentry.util.c.i(this.V, t6Var.V) && io.sentry.util.c.i(this.W, t6Var.W)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.N, this.O, this.P, Integer.valueOf(this.Q), this.T, this.U, this.V, this.W});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").d(this.N);
        n3Var.y("replay_type").v(iLogger, this.O);
        n3Var.y("segment_id").b(this.Q);
        n3Var.y("timestamp").v(iLogger, this.R);
        if (this.P != null) {
            n3Var.y("replay_id").v(iLogger, this.P);
        }
        if (this.S != null) {
            n3Var.y("replay_start_timestamp").v(iLogger, this.S);
        }
        if (this.T != null) {
            n3Var.y("urls").v(iLogger, this.T);
        }
        if (this.U != null) {
            n3Var.y("error_ids").v(iLogger, this.U);
        }
        if (this.V != null) {
            n3Var.y("trace_ids").v(iLogger, this.V);
        }
        if (this.W != null) {
            n3Var.y("segment_names").v(iLogger, this.W);
        }
        io.sentry.config.a.D(this, n3Var, iLogger);
        HashMap map = this.X;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.X.get(str));
            }
        }
        n3Var.j();
    }
}
