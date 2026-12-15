package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class vs4 {
    public static final us4 Companion = new us4();
    public final String a;
    public final String b;
    public final gs4 c;

    public /* synthetic */ vs4(int i, String str, String str2, gs4 gs4Var) {
        if (7 != (i & 7)) {
            f66.C(i, 7, ts4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = gs4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs4)) {
            return false;
        }
        vs4 vs4Var = (vs4) obj;
        return t73.d(this.a, vs4Var.a) && t73.d(this.b, vs4Var.b) && t73.d(this.c, vs4Var.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + dr0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("OTMetric(unit=", this.a, ", name=", this.b, ", gauge=");
        sbO.append(this.c);
        sbO.append(")");
        return sbO.toString();
    }

    public vs4(String str, gs4 gs4Var) {
        this.a = "s";
        this.b = str;
        this.c = gs4Var;
    }
}
