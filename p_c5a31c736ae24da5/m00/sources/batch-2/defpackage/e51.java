package defpackage;

import java.math.BigDecimal;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e51 implements cr4 {
    public static final BigDecimal z = new BigDecimal(1000);
    public final long x;
    public final t05 y;

    public e51(long j, t05 t05Var) {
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
        return t05Var.x.isEmpty() ? this : new e51(this.x, t05Var);
    }

    public final Object get() {
        return BigDecimal.valueOf(this.x, 3);
    }

    public final StringBuilder l(StringBuilder sb) {
        long j = this.x;
        String str = j < 0 ? "-" : "";
        long jAbs = Math.abs(j);
        long j2 = jAbs / 1000;
        long j3 = jAbs % 1000;
        if (j3 % 10 == 0) {
            j3 /= 10;
        }
        if (j3 % 10 == 0) {
            j3 /= 10;
        }
        sb.append(str);
        sb.append(Long.toString(j2));
        sb.append('.');
        sb.append(Long.toString(j3));
        this.y.a(sb);
        return sb;
    }
}
