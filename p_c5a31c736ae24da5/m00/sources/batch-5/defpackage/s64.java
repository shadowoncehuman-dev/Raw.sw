package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s64 {
    public final e33 a;
    public final int b;
    public final long c;

    public s64(int i, long j, List list) {
        this.a = e33.k(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s64)) {
            return false;
        }
        s64 s64Var = (s64) obj;
        return this.a.equals(s64Var.a) && this.b == s64Var.b && this.c == s64Var.c;
    }

    public final int hashCode() {
        return g07.r(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
