package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qg6 {
    public static final qg6 g = new qg6(new pg6());
    public final s33 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public qg6(pg6 pg6Var) {
        this.a = pg6Var.a;
        this.b = pg6Var.b;
        this.c = pg6Var.c;
        this.f = pg6Var.d;
        this.d = pg6Var.e;
        this.e = pg6Var.f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qg6)) {
            return false;
        }
        qg6 qg6Var = (qg6) obj;
        return this.a.equals(qg6Var.a) && this.c == qg6Var.c && this.f == qg6Var.f && this.b == qg6Var.b && this.d == qg6Var.d && this.e == qg6Var.e;
    }

    public final int hashCode() {
        return Objects.hash(this.a, null, null, Boolean.valueOf(this.b), Boolean.valueOf(this.c), Boolean.valueOf(this.f), Boolean.valueOf(this.d), Boolean.valueOf(this.e));
    }
}
