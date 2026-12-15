package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m06 extends p33 {
    public static final m06 E;
    public final transient qu4 B;
    public final transient int C;
    public transient o33 D;

    static {
        qu4 qu4Var = new qu4();
        qu4Var.d(3);
        E = new m06(qu4Var);
    }

    public m06(qu4 qu4Var) {
        this.B = qu4Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = qu4Var.c;
            if (i >= i2) {
                this.C = ml6.K(j);
                return;
            } else {
                t78.l(i, i2);
                j += (long) qu4Var.b[i];
                i++;
            }
        }
    }

    public final boolean g() {
        throw null;
    }

    @Override // defpackage.p33
    public final s33 i() {
        o33 o33Var = this.D;
        if (o33Var != null) {
            return o33Var;
        }
        o33 o33Var2 = new o33(this, 1);
        this.D = o33Var2;
        return o33Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.C;
    }
}
