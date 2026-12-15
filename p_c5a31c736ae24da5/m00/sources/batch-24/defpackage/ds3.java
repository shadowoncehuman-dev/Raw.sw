package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ds3 implements pj6 {
    public final pj6 a;
    public final pj6 b;

    public ds3(pj6 pj6Var, pj6 pj6Var2) {
        pj6Var.getClass();
        pj6Var2.getClass();
        this.a = pj6Var;
        this.b = pj6Var2;
    }

    @Override // defpackage.pj6
    public final String a() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // defpackage.pj6
    public final int c(String str) {
        str.getClass();
        Integer numY = t17.Y(str);
        if (numY != null) {
            return numY.intValue();
        }
        p70.s(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // defpackage.pj6
    public final int d() {
        return 2;
    }

    @Override // defpackage.pj6
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ds3)) {
            return false;
        }
        ds3 ds3Var = (ds3) obj;
        return t73.d(this.a, ds3Var.a) && t73.d(this.b, ds3Var.b);
    }

    @Override // defpackage.pj6
    public final List f(int i) {
        if (i >= 0) {
            return dr1.x;
        }
        p70.q(bv0.g("Illegal index ", i, ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    @Override // defpackage.pj6
    public final pj6 g(int i) {
        if (i < 0) {
            p70.q(bv0.g("Illegal index ", i, ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        a66.m("Unreached");
        return null;
    }

    @Override // defpackage.pj6
    public final List getAnnotations() {
        return dr1.x;
    }

    @Override // defpackage.pj6
    public final boolean h(int i) {
        if (i >= 0) {
            return false;
        }
        p70.q(bv0.g("Illegal index ", i, ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // defpackage.pj6
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.pj6
    public final boolean isNullable() {
        return false;
    }

    @Override // defpackage.pj6
    public final a51 k() {
        return w17.t;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
