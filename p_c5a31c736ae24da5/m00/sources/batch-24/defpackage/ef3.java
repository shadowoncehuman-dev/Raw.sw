package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ef3 {
    public final d26 a;
    public final d26 b;
    public final Map c = er1.x;
    public final boolean d;

    public ef3(d26 d26Var, d26 d26Var2) {
        this.a = d26Var;
        this.b = d26Var2;
        new z47(new o4(18, this));
        d26 d26Var3 = d26.IGNORE;
        this.d = d26Var == d26Var3 && d26Var2 == d26Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef3)) {
            return false;
        }
        ef3 ef3Var = (ef3) obj;
        return this.a == ef3Var.a && this.b == ef3Var.b && this.c.equals(ef3Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        d26 d26Var = this.b;
        return this.c.hashCode() + ((iHashCode + (d26Var == null ? 0 : d26Var.hashCode())) * 31);
    }

    public final String toString() {
        return "Jsr305Settings(globalLevel=" + this.a + ", migrationLevel=" + this.b + ", userDefinedLevelForSpecificAnnotation=" + this.c + ')';
    }
}
