package defpackage;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class or6 {
    public final long a;
    public final long b;
    public final int c;

    public or6(long j, long j2, int i) {
        t78.g(j < j2);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && or6.class == obj.getClass()) {
            or6 or6Var = (or6) obj;
            if (this.a == or6Var.a && this.b == or6Var.b && this.c == or6Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = sq7.a;
        Locale locale = Locale.US;
        StringBuilder sbL = bv0.l(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        sbL.append(this.b);
        sbL.append(", speedDivisor=");
        sbL.append(this.c);
        return sbL.toString();
    }
}
