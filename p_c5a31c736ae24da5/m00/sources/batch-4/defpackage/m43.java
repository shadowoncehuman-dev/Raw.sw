package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m43 extends e33 {
    public final /* synthetic */ o33 z;

    public m43(o33 o33Var) {
        this.z = o33Var;
    }

    public final boolean g() {
        return this.z.g();
    }

    @Override // java.util.List
    public final Object get(int i) {
        o33 o33Var = this.z;
        switch (o33Var.A) {
            case 0:
                qu4 qu4Var = ((m06) o33Var.B).B;
                t78.l(i, qu4Var.c);
                return new pu4(qu4Var, i);
            default:
                qu4 qu4Var2 = ((m06) o33Var.B).B;
                t78.l(i, qu4Var2.c);
                return qu4Var2.a[i];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.z.size();
    }
}
