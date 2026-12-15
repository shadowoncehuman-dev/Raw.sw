package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sg4 implements fd4 {
    public final float a;
    public final rg4 b;
    public final rg4 c;

    public sg4(float f, rg4 rg4Var, rg4 rg4Var2) {
        this.a = f;
        this.b = rg4Var;
        this.c = rg4Var2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sg4)) {
            return false;
        }
        sg4 sg4Var = (sg4) obj;
        return Float.compare(this.a, sg4Var.a) == 0 && Objects.equals(this.b, sg4Var.b) && Objects.equals(this.c, sg4Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        rg4 rg4Var = this.b;
        int iHashCode2 = (iHashCode + (rg4Var != null ? rg4Var.hashCode() : 0)) * 31;
        rg4 rg4Var2 = this.c;
        return iHashCode2 + (rg4Var2 != null ? rg4Var2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.a + ", field 1=" + this.b + ", field 2=" + this.c;
    }
}
