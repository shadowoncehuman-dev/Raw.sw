package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ac3 extends kw3 implements ck1, c43 {
    public hc3 D;

    @Override // defpackage.c43
    public final ep4 b() {
        return null;
    }

    @Override // defpackage.ck1
    public final void c() {
        q().W(this);
    }

    @Override // defpackage.c43
    public final boolean e() {
        return true;
    }

    public wb3 getParent() {
        return q();
    }

    public final hc3 q() {
        hc3 hc3Var = this.D;
        if (hc3Var != null) {
            return hc3Var;
        }
        t73.J("job");
        throw null;
    }

    public abstract boolean r();

    public abstract void s(Throwable th);

    @Override // defpackage.kw3
    public final String toString() {
        return getClass().getSimpleName() + '@' + a51.i(this) + "[job@" + a51.i(q()) + ']';
    }
}
