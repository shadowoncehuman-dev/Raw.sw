package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j extends b implements l2 {
    public int A;
    public int B;
    public HashMap C;
    public String z;

    public j() {
        super(c.Meta);
        this.z = "";
    }

    @Override // io.sentry.rrweb.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.A == jVar.A && this.B == jVar.B && io.sentry.util.c.i(this.z, jVar.z)) {
            return true;
        }
        return false;
    }

    @Override // io.sentry.rrweb.b
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.z, Integer.valueOf(this.A), Integer.valueOf(this.B)});
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").v(iLogger, this.x);
        n3Var.y("timestamp").b(this.y);
        n3Var.y("data");
        n3Var.l();
        n3Var.y("href").d(this.z);
        n3Var.y("height").b(this.A);
        n3Var.y("width").b(this.B);
        HashMap map = this.C;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.C.get(str);
                n3Var.y(str);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
        n3Var.j();
    }
}
