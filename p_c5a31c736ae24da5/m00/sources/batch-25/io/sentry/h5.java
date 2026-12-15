package io.sentry;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h5 extends v4 implements l2 {
    public Date M;
    public io.sentry.protocol.p N;
    public String O;
    public i2 P;
    public i2 Q;
    public r5 R;
    public String S;
    public List T;
    public ConcurrentHashMap U;
    public AbstractMap V;

    public h5() {
        io.sentry.protocol.w wVar = new io.sentry.protocol.w();
        Date date = new Date();
        super(wVar);
        this.M = date;
    }

    public final ArrayList d() {
        i2 i2Var = this.Q;
        if (i2Var == null) {
            return null;
        }
        return i2Var.a;
    }

    public final ArrayList e() {
        i2 i2Var = this.P;
        if (i2Var != null) {
            return i2Var.a;
        }
        return null;
    }

    public final io.sentry.protocol.v f() {
        Boolean bool;
        i2 i2Var = this.Q;
        if (i2Var == null) {
            return null;
        }
        for (io.sentry.protocol.v vVar : i2Var.a) {
            io.sentry.protocol.o oVar = vVar.C;
            if (oVar != null && (bool = oVar.A) != null && !bool.booleanValue()) {
                return vVar;
            }
        }
        return null;
    }

    public final boolean g() {
        i2 i2Var = this.Q;
        return (i2Var == null || i2Var.a.isEmpty()) ? false : true;
    }

    public final void h(List list) {
        this.Q = new i2(list);
    }

    public final void i(List list) {
        this.T = list != null ? new ArrayList(list) : null;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("timestamp").v(iLogger, this.M);
        if (this.N != null) {
            n3Var.y("message").v(iLogger, this.N);
        }
        if (this.O != null) {
            n3Var.y("logger").d(this.O);
        }
        i2 i2Var = this.P;
        if (i2Var != null && !i2Var.a.isEmpty()) {
            n3Var.y("threads");
            n3Var.l();
            n3Var.y("values").v(iLogger, this.P.a);
            n3Var.j();
        }
        i2 i2Var2 = this.Q;
        if (i2Var2 != null && !i2Var2.a.isEmpty()) {
            n3Var.y("exception");
            n3Var.l();
            n3Var.y("values").v(iLogger, this.Q.a);
            n3Var.j();
        }
        if (this.R != null) {
            n3Var.y("level").v(iLogger, this.R);
        }
        if (this.S != null) {
            n3Var.y("transaction").d(this.S);
        }
        if (this.T != null) {
            n3Var.y("fingerprint").v(iLogger, this.T);
        }
        if (this.V != null) {
            n3Var.y("modules").v(iLogger, this.V);
        }
        io.sentry.config.a.D(this, n3Var, iLogger);
        ConcurrentHashMap concurrentHashMap = this.U;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                e.a(this.U, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }

    public h5(io.sentry.exception.a aVar) {
        this();
        this.G = aVar;
    }
}
