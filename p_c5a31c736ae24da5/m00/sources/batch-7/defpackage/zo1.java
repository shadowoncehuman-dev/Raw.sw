package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zo1 {
    public final zi a;
    public final long b;
    public final Long c;

    public zo1(zi ziVar, long j, Long l) {
        this.a = ziVar;
        this.b = j;
        this.c = l;
    }

    public static zo1 a(zo1 zo1Var, Long l, int i) {
        zi ziVar = (i & 1) != 0 ? zo1Var.a : zi.y;
        long j = zo1Var.b;
        if ((i & 4) != 0) {
            l = zo1Var.c;
        }
        zo1Var.getClass();
        return new zo1(ziVar, j, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo1)) {
            return false;
        }
        zo1 zo1Var = (zo1) obj;
        return this.a == zo1Var.a && this.b == zo1Var.b && t73.d(this.c, zo1Var.c);
    }

    public final int hashCode() {
        int iF = d37.f(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        return iF + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "EASObserveAppStartupInfo(startType=" + this.a + ", appCreateTimestamp=" + this.b + ", activityCreateTimestamp=" + this.c + ")";
    }
}
