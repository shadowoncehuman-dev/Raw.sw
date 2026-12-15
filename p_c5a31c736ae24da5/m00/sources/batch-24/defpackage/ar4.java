package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ar4 implements ek3 {
    public final ek3 a;
    public final qj6 b;

    public ar4(ek3 ek3Var) {
        ek3Var.getClass();
        this.a = ek3Var;
        this.b = new qj6(ek3Var.d());
    }

    @Override // defpackage.ek3
    public final void a(sr1 sr1Var, Object obj) {
        if (obj != null) {
            sr1Var.f(this.a, obj);
        } else {
            sr1Var.d();
        }
    }

    @Override // defpackage.ek3
    public final Object c(d61 d61Var) {
        if (d61Var.u()) {
            return d61Var.d(this.a);
        }
        return null;
    }

    @Override // defpackage.ek3
    public final pj6 d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ar4.class == obj.getClass() && t73.d(this.a, ((ar4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
