package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cm5 implements em5 {
    public final Class a;
    public final boolean b;
    public final zy4 c;

    public cm5(Class cls, boolean z, zy4 zy4Var) {
        cls.getClass();
        this.a = cls;
        this.b = z;
        this.c = zy4Var;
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
        if (!(obj instanceof cm5)) {
            return false;
        }
        cm5 cm5Var = (cm5) obj;
        return t73.d(this.a, cm5Var.a) && this.b == cm5Var.b && t73.d(this.c, cm5Var.c);
    }

    public final int hashCode() {
        int iC = bv0.c(this.a.hashCode() * 31, 31, this.b);
        zy4 zy4Var = this.c;
        return iC + (zy4Var == null ? 0 : zy4Var.hashCode());
    }

    @Override // defpackage.em5
    public final boolean isNullable() {
        return this.b;
    }

    public final String toString() {
        return "Simple(jClass=" + this.a + ", isNullable=" + this.b + ", introspection=" + this.c + ")";
    }
}
