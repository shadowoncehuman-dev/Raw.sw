package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y9 {
    public final long a;
    public final kb7 b;
    public final int c;
    public final z84 d;
    public final long e;
    public final kb7 f;
    public final int g;
    public final z84 h;
    public final long i;
    public final long j;

    public y9(long j, kb7 kb7Var, int i, z84 z84Var, long j2, kb7 kb7Var2, int i2, z84 z84Var2, long j3, long j4) {
        this.a = j;
        this.b = kb7Var;
        this.c = i;
        this.d = z84Var;
        this.e = j2;
        this.f = kb7Var2;
        this.g = i2;
        this.h = z84Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y9.class != obj.getClass()) {
            return false;
        }
        y9 y9Var = (y9) obj;
        return this.a == y9Var.a && this.c == y9Var.c && this.e == y9Var.e && this.g == y9Var.g && this.i == y9Var.i && this.j == y9Var.j && this.b.equals(y9Var.b) && Objects.equals(this.d, y9Var.d) && Objects.equals(this.f, y9Var.f) && Objects.equals(this.h, y9Var.h);
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j));
    }
}
