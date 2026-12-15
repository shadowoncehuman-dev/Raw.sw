package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ss3 implements pj6 {
    public final pj6 a;

    public ss3(pj6 pj6Var) {
        this.a = pj6Var;
    }

    @Override // defpackage.pj6
    public final int c(String str) {
        str.getClass();
        Integer numY = t17.Y(str);
        if (numY != null) {
            return numY.intValue();
        }
        p70.s(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // defpackage.pj6
    public final int d() {
        return 1;
    }

    @Override // defpackage.pj6
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ss3)) {
            return false;
        }
        ss3 ss3Var = (ss3) obj;
        return t73.d(this.a, ss3Var.a) && t73.d(a(), ss3Var.a());
    }

    @Override // defpackage.pj6
    public final List f(int i) {
        if (i >= 0) {
            return dr1.x;
        }
        StringBuilder sbL = d37.l("Illegal index ", i, ", ");
        sbL.append(a());
        sbL.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbL.toString().toString());
    }

    @Override // defpackage.pj6
    public final pj6 g(int i) {
        if (i >= 0) {
            return this.a;
        }
        StringBuilder sbL = d37.l("Illegal index ", i, ", ");
        sbL.append(a());
        sbL.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbL.toString().toString());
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
        StringBuilder sbL = d37.l("Illegal index ", i, ", ");
        sbL.append(a());
        sbL.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbL.toString().toString());
    }

    public final int hashCode() {
        return a().hashCode() + (this.a.hashCode() * 31);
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
        return w17.s;
    }

    public final String toString() {
        return a() + '(' + this.a + ')';
    }
}
