package io.sentry;

import java.io.File;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s3 implements l2 {
    public io.sentry.protocol.u A;
    public final Map B;
    public String C;
    public String D;
    public String E;
    public String F;
    public double G;
    public String H;
    public final File I;
    public io.sentry.protocol.profiling.a K;
    public ConcurrentHashMap L;
    public io.sentry.protocol.w y;
    public io.sentry.protocol.w z;
    public String J = null;
    public io.sentry.protocol.f x = null;

    public s3(io.sentry.protocol.w wVar, io.sentry.protocol.w wVar2, File file, AbstractMap abstractMap, Double d, String str, r6 r6Var) {
        this.y = wVar;
        this.z = wVar2;
        this.I = file;
        this.B = abstractMap;
        this.A = r6Var.getSdkVersion();
        this.D = r6Var.getRelease() != null ? r6Var.getRelease() : "";
        this.E = r6Var.getEnvironment();
        this.C = str;
        this.F = "2";
        this.G = d.doubleValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        return this.x == s3Var.x && Objects.equals(this.y, s3Var.y) && Objects.equals(this.z, s3Var.z) && Objects.equals(this.A, s3Var.A) && Objects.equals(this.B, s3Var.B) && Objects.equals(this.C, s3Var.C) && Objects.equals(this.D, s3Var.D) && Objects.equals(this.E, s3Var.E) && Objects.equals(this.F, s3Var.F) && Objects.equals(this.J, s3Var.J) && Objects.equals(this.L, s3Var.L) && this.K == s3Var.K;
    }

    public final int hashCode() {
        return Objects.hash(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.J, this.K, this.L);
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("debug_meta").v(iLogger, this.x);
        }
        n3Var.y("profiler_id").v(iLogger, this.y);
        n3Var.y("chunk_id").v(iLogger, this.z);
        if (this.A != null) {
            n3Var.y("client_sdk").v(iLogger, this.A);
        }
        Map map = this.B;
        if (!map.isEmpty()) {
            String strF = n3Var.f();
            n3Var.n("");
            n3Var.y("measurements").v(iLogger, map);
            n3Var.n(strF);
        }
        n3Var.y("platform").v(iLogger, this.C);
        n3Var.y("release").v(iLogger, this.D);
        if (this.E != null) {
            n3Var.y("environment").v(iLogger, this.E);
        }
        n3Var.y("version").v(iLogger, this.F);
        if (this.H != null) {
            n3Var.y("content_type").v(iLogger, this.H);
        }
        if (this.J != null) {
            n3Var.y("sampled_profile").v(iLogger, this.J);
        }
        n3Var.y("timestamp").v(iLogger, io.sentry.config.a.f(this.G));
        if (this.K != null) {
            n3Var.y("profile").v(iLogger, this.K);
        }
        ConcurrentHashMap concurrentHashMap = this.L;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                n3Var.y(str).v(iLogger, this.L.get(str));
            }
        }
        n3Var.j();
    }
}
