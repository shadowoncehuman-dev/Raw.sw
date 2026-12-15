package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tu3 extends gi4 {
    public final q98 l;
    public gr3 m;
    public b40 n;

    public tu3(q98 q98Var) {
        this.l = q98Var;
        if (q98Var.a == null) {
            q98Var.a = this;
        } else {
            a66.m("There is already a listener registered");
            throw null;
        }
    }

    public final void e() {
        q98 q98Var = this.l;
        q98Var.b = true;
        q98Var.d = false;
        q98Var.c = false;
        q98Var.i.drainPermits();
        q98Var.c();
    }

    public final void f() {
        this.l.b = false;
    }

    public final void h(jv4 jv4Var) {
        super.h(jv4Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        gr3 gr3Var = this.m;
        b40 b40Var = this.n;
        if (gr3Var == null || b40Var == null) {
            return;
        }
        super.h(b40Var);
        d(gr3Var, b40Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
