package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bm5 implements em5 {
    public final Class a;
    public final boolean b;
    public final zy4 c;
    public final ArrayList d;

    public bm5(Class cls, boolean z, zy4 zy4Var, ArrayList arrayList) {
        cls.getClass();
        this.a = cls;
        this.b = z;
        this.c = zy4Var;
        this.d = arrayList;
    }

    @Override // defpackage.em5
    public final Class a() {
        return this.a;
    }

    @Override // defpackage.em5
    public final zy4 b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm5)) {
            return false;
        }
        bm5 bm5Var = (bm5) obj;
        return t73.d(this.a, bm5Var.a) && this.b == bm5Var.b && t73.d(this.c, bm5Var.c) && this.d.equals(bm5Var.d);
    }

    public final int hashCode() {
        int iC = bv0.c(this.a.hashCode() * 31, 31, this.b);
        zy4 zy4Var = this.c;
        return this.d.hashCode() + ((iC + (zy4Var == null ? 0 : zy4Var.hashCode())) * 31);
    }

    @Override // defpackage.em5
    public final boolean isNullable() {
        return this.b;
    }

    public final String toString() {
        return "Parameterized(jClass=" + this.a + ", isNullable=" + this.b + ", introspection=" + this.c + ", params=" + this.d + ")";
    }
}
