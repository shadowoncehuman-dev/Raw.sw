package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import io.sentry.s5;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class a0 implements l2 {
    public String A;
    public String B;
    public String C;
    public Integer D;
    public Integer E;
    public String F;
    public String G;
    public Boolean H;
    public String I;
    public Boolean J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public String P;
    public ConcurrentHashMap Q;
    public String R;
    public s5 S;
    public List x;
    public List y;
    public Map z;

    public final boolean equals(Object obj) {
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Objects.equals(this.x, a0Var.x) && Objects.equals(this.y, a0Var.y) && Objects.equals(this.z, a0Var.z) && Objects.equals(this.A, a0Var.A) && Objects.equals(this.B, a0Var.B) && Objects.equals(this.C, a0Var.C) && Objects.equals(this.D, a0Var.D) && Objects.equals(this.E, a0Var.E) && Objects.equals(this.F, a0Var.F) && Objects.equals(this.G, a0Var.G) && Objects.equals(this.H, a0Var.H) && Objects.equals(this.I, a0Var.I) && Objects.equals(this.J, a0Var.J) && Objects.equals(this.K, a0Var.K) && Objects.equals(this.L, a0Var.L) && Objects.equals(this.M, a0Var.M) && Objects.equals(this.N, a0Var.N) && Objects.equals(this.O, a0Var.O) && Objects.equals(this.P, a0Var.P) && Objects.equals(this.Q, a0Var.Q) && Objects.equals(this.R, a0Var.R) && Objects.equals(this.S, a0Var.S);
    }

    public final int hashCode() {
        return Objects.hash(this.x, this.y, this.z, null, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S);
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.A != null) {
            n3Var.y("filename").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("function").d(this.B);
        }
        if (this.C != null) {
            n3Var.y("module").d(this.C);
        }
        if (this.D != null) {
            n3Var.y("lineno").q(this.D);
        }
        if (this.E != null) {
            n3Var.y("colno").q(this.E);
        }
        if (this.F != null) {
            n3Var.y("abs_path").d(this.F);
        }
        if (this.G != null) {
            n3Var.y("context_line").d(this.G);
        }
        if (this.H != null) {
            n3Var.y("in_app").w(this.H);
        }
        if (this.I != null) {
            n3Var.y("package").d(this.I);
        }
        if (this.J != null) {
            n3Var.y("native").w(this.J);
        }
        if (this.K != null) {
            n3Var.y("platform").d(this.K);
        }
        if (this.L != null) {
            n3Var.y("image_addr").d(this.L);
        }
        if (this.M != null) {
            n3Var.y("symbol_addr").d(this.M);
        }
        if (this.N != null) {
            n3Var.y("instruction_addr").d(this.N);
        }
        if (this.O != null) {
            n3Var.y("addr_mode").d(this.O);
        }
        if (this.R != null) {
            n3Var.y("raw_function").d(this.R);
        }
        if (this.P != null) {
            n3Var.y("symbol").d(this.P);
        }
        if (this.S != null) {
            n3Var.y("lock").v(iLogger, this.S);
        }
        List list = this.x;
        if (list != null && !list.isEmpty()) {
            n3Var.y("pre_context").v(iLogger, this.x);
        }
        List list2 = this.y;
        if (list2 != null && !list2.isEmpty()) {
            n3Var.y("post_context").v(iLogger, this.y);
        }
        Map map = this.z;
        if (map != null && !map.isEmpty()) {
            n3Var.y("vars").v(iLogger, this.z);
        }
        ConcurrentHashMap concurrentHashMap = this.Q;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                io.sentry.e.a(this.Q, str, n3Var, str, iLogger);
            }
        }
        n3Var.j();
    }
}
