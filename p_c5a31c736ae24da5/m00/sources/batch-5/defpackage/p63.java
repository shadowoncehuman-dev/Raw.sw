package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p63 implements cr4 {
    public final long x;
    public final t05 y;

    public p63(long j, t05 t05Var) {
        if (j < -999999999999999L || j > 999999999999999L) {
            p70.s("value must be in the range from -999999999999999 to 999999999999999");
            throw null;
        }
        this.x = j;
        Objects.requireNonNull(t05Var, "params must not be null");
        this.y = t05Var;
    }

    public final t05 a() {
        return this.y;
    }

    public final y83 c(t05 t05Var) {
        return t05Var.x.isEmpty() ? this : new p63(this.x, t05Var);
    }

    public final Object get() {
        return Long.valueOf(this.x);
    }

    public final StringBuilder l(StringBuilder sb) {
        sb.append(Long.toString(this.x));
        this.y.a(sb);
        return sb;
    }
}
