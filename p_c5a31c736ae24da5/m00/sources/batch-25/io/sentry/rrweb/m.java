package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m extends b implements l2 {
    public int A;
    public long B;
    public long C;
    public String D;
    public String E;
    public int F;
    public int G;
    public int H;
    public String I;
    public int J;
    public int K;
    public int L;
    public HashMap M;
    public ConcurrentHashMap N;
    public ConcurrentHashMap O;
    public String z;

    public m() {
        super(c.Custom);
        this.D = "h264";
        this.E = "mp4";
        this.I = "constant";
        this.z = "video";
    }

    @Override // io.sentry.rrweb.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.A == mVar.A && this.B == mVar.B && this.C == mVar.C && this.F == mVar.F && this.G == mVar.G && this.H == mVar.H && this.J == mVar.J && this.K == mVar.K && this.L == mVar.L && io.sentry.util.c.i(this.z, mVar.z) && io.sentry.util.c.i(this.D, mVar.D) && io.sentry.util.c.i(this.E, mVar.E) && io.sentry.util.c.i(this.I, mVar.I)) {
            return true;
        }
        return false;
    }

    @Override // io.sentry.rrweb.b
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.z, Integer.valueOf(this.A), Long.valueOf(this.B), Long.valueOf(this.C), this.D, this.E, Integer.valueOf(this.F), Integer.valueOf(this.G), Integer.valueOf(this.H), this.I, Integer.valueOf(this.J), Integer.valueOf(this.K), Integer.valueOf(this.L)});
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
        n3Var.y("segmentId").b(this.A);
        n3Var.y("size").b(this.B);
        n3Var.y("duration").b(this.C);
        n3Var.y("encoding").d(this.D);
        n3Var.y("container").d(this.E);
        n3Var.y("height").b(this.F);
        n3Var.y("width").b(this.G);
        n3Var.y("frameCount").b(this.H);
        n3Var.y("frameRate").b(this.J);
        n3Var.y("frameRateType").d(this.I);
        n3Var.y("left").b(this.K);
        n3Var.y("top").b(this.L);
        ConcurrentHashMap concurrentHashMap = this.N;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.N, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
        ConcurrentHashMap concurrentHashMap2 = this.O;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                io.sentry.e.a(this.O, str2, n3Var, str2, iLogger);
            }
        }
        n3Var.j();
        HashMap map = this.M;
        if (map != null) {
            for (String str3 : map.keySet()) {
                Object obj = this.M.get(str3);
                n3Var.y(str3);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
    }
}
