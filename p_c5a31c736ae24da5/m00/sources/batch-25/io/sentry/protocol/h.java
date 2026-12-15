package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h implements l2 {
    public String A;
    public String B;
    public String C;
    public String[] D;
    public Float E;
    public Boolean F;
    public Boolean G;
    public g H;
    public Boolean I;
    public Long J;
    public Long K;
    public Long L;
    public Boolean M;
    public Long N;
    public Long O;
    public Long P;
    public Long Q;
    public Integer R;
    public Integer S;
    public Float T;
    public Integer U;
    public Date V;
    public TimeZone W;
    public String X;
    public String Y;
    public String Z;
    public Float a0;
    public Integer b0;
    public Double c0;
    public String d0;
    public String e0;
    public ConcurrentHashMap f0;
    public String x;
    public String y;
    public String z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            h hVar = (h) obj;
            if (io.sentry.util.c.i(this.x, hVar.x) && io.sentry.util.c.i(this.y, hVar.y) && io.sentry.util.c.i(this.z, hVar.z) && io.sentry.util.c.i(this.A, hVar.A) && io.sentry.util.c.i(this.B, hVar.B) && io.sentry.util.c.i(this.C, hVar.C) && Arrays.equals(this.D, hVar.D) && io.sentry.util.c.i(this.E, hVar.E) && io.sentry.util.c.i(this.F, hVar.F) && io.sentry.util.c.i(this.G, hVar.G) && this.H == hVar.H && io.sentry.util.c.i(this.I, hVar.I) && io.sentry.util.c.i(this.J, hVar.J) && io.sentry.util.c.i(this.K, hVar.K) && io.sentry.util.c.i(this.L, hVar.L) && io.sentry.util.c.i(this.M, hVar.M) && io.sentry.util.c.i(this.N, hVar.N) && io.sentry.util.c.i(this.O, hVar.O) && io.sentry.util.c.i(this.P, hVar.P) && io.sentry.util.c.i(this.Q, hVar.Q) && io.sentry.util.c.i(this.R, hVar.R) && io.sentry.util.c.i(this.S, hVar.S) && io.sentry.util.c.i(this.T, hVar.T) && io.sentry.util.c.i(this.U, hVar.U) && io.sentry.util.c.i(this.V, hVar.V) && io.sentry.util.c.i(this.X, hVar.X) && io.sentry.util.c.i(this.Y, hVar.Y) && io.sentry.util.c.i(this.Z, hVar.Z) && io.sentry.util.c.i(this.a0, hVar.a0) && io.sentry.util.c.i(this.b0, hVar.b0) && io.sentry.util.c.i(this.c0, hVar.c0) && io.sentry.util.c.i(this.d0, hVar.d0) && io.sentry.util.c.i(this.e0, hVar.e0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Arrays.hashCode(new Object[]{this.x, this.y, this.z, this.A, this.B, this.C, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0}) * 31) + Arrays.hashCode(this.D);
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("name").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("manufacturer").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("brand").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("family").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("model").d(this.B);
        }
        if (this.C != null) {
            n3Var.y("model_id").d(this.C);
        }
        if (this.D != null) {
            n3Var.y("archs").v(iLogger, this.D);
        }
        if (this.E != null) {
            n3Var.y("battery_level").q(this.E);
        }
        if (this.F != null) {
            n3Var.y("charging").w(this.F);
        }
        if (this.G != null) {
            n3Var.y("online").w(this.G);
        }
        if (this.H != null) {
            n3Var.y("orientation").v(iLogger, this.H);
        }
        if (this.I != null) {
            n3Var.y("simulator").w(this.I);
        }
        if (this.J != null) {
            n3Var.y("memory_size").q(this.J);
        }
        if (this.K != null) {
            n3Var.y("free_memory").q(this.K);
        }
        if (this.L != null) {
            n3Var.y("usable_memory").q(this.L);
        }
        if (this.M != null) {
            n3Var.y("low_memory").w(this.M);
        }
        if (this.N != null) {
            n3Var.y("storage_size").q(this.N);
        }
        if (this.O != null) {
            n3Var.y("free_storage").q(this.O);
        }
        if (this.P != null) {
            n3Var.y("external_storage_size").q(this.P);
        }
        if (this.Q != null) {
            n3Var.y("external_free_storage").q(this.Q);
        }
        if (this.R != null) {
            n3Var.y("screen_width_pixels").q(this.R);
        }
        if (this.S != null) {
            n3Var.y("screen_height_pixels").q(this.S);
        }
        if (this.T != null) {
            n3Var.y("screen_density").q(this.T);
        }
        if (this.U != null) {
            n3Var.y("screen_dpi").q(this.U);
        }
        if (this.V != null) {
            n3Var.y("boot_time").v(iLogger, this.V);
        }
        if (this.W != null) {
            n3Var.y("timezone").v(iLogger, this.W);
        }
        if (this.X != null) {
            n3Var.y("id").d(this.X);
        }
        if (this.Z != null) {
            n3Var.y("connection_type").d(this.Z);
        }
        if (this.a0 != null) {
            n3Var.y("battery_temperature").q(this.a0);
        }
        if (this.Y != null) {
            n3Var.y("locale").d(this.Y);
        }
        if (this.b0 != null) {
            n3Var.y("processor_count").q(this.b0);
        }
        if (this.c0 != null) {
            n3Var.y("processor_frequency").q(this.c0);
        }
        if (this.d0 != null) {
            n3Var.y("cpu_description").d(this.d0);
        }
        if (this.e0 != null) {
            n3Var.y("chipset").d(this.e0);
        }
        ConcurrentHashMap concurrentHashMap = this.f0;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                n3Var.y(str).v(iLogger, this.f0.get(str));
            }
        }
        n3Var.j();
    }
}
