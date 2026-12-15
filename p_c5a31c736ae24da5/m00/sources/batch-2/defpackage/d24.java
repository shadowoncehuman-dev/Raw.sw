package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d24 extends kf2 {
    public static final Object h = new Object();
    public final Object f;
    public final Object g;

    public d24(kb7 kb7Var, Object obj, Object obj2) {
        super(kb7Var);
        this.f = obj;
        this.g = obj2;
    }

    @Override // defpackage.kf2, defpackage.kb7
    public final int b(Object obj) {
        Object obj2;
        if (h == obj && (obj2 = this.g) != null) {
            obj = obj2;
        }
        return this.e.b(obj);
    }

    @Override // defpackage.kf2, defpackage.kb7
    public final hb7 f(int i, hb7 hb7Var, boolean z) {
        this.e.f(i, hb7Var, z);
        if (Objects.equals(hb7Var.b, this.g) && z) {
            hb7Var.b = h;
        }
        return hb7Var;
    }

    @Override // defpackage.kf2, defpackage.kb7
    public final Object l(int i) {
        Object objL = this.e.l(i);
        return Objects.equals(objL, this.g) ? h : objL;
    }

    @Override // defpackage.kf2, defpackage.kb7
    public final jb7 m(int i, jb7 jb7Var, long j) {
        this.e.m(i, jb7Var, j);
        if (Objects.equals(jb7Var.a, this.f)) {
            jb7Var.a = jb7.p;
        }
        return jb7Var;
    }
}
