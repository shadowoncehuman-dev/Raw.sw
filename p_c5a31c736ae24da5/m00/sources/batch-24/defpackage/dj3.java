package defpackage;

import java.util.Collection;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dj3 extends hi3 {
    public static final /* synthetic */ int A = 0;
    public final Class y;
    public final Lazy z;

    public dj3(Class cls) {
        cls.getClass();
        this.y = cls;
        this.z = ej2.A(fq3.y, new zi3(this, 0));
    }

    @Override // defpackage.fh0
    public final Class a() {
        return this.y;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dj3) {
            return t73.d(this.y, ((dj3) obj).y);
        }
        return false;
    }

    public final int hashCode() {
        return this.y.hashCode();
    }

    @Override // defpackage.hi3
    public final Collection p() {
        return dr1.x;
    }

    @Override // defpackage.hi3
    public final Collection q(vi4 vi4Var) {
        gz5 gz5Var = ((cj3) this.z.getValue()).d;
        wj3 wj3Var = cj3.g[1];
        Object objInvoke = gz5Var.invoke();
        objInvoke.getClass();
        return ((ja4) objInvoke).a(vi4Var, qo4.y);
    }

    @Override // defpackage.hi3
    public final rd5 r(int i) {
        ag7 ag7Var = (ag7) ((cj3) this.z.getValue()).f.getValue();
        if (ag7Var == null) {
            return null;
        }
        gg3 gg3Var = (gg3) ag7Var.x;
        ef5 ef5Var = (ef5) ag7Var.y;
        td4 td4Var = (td4) ag7Var.z;
        wl2 wl2Var = ah3.n;
        wl2Var.getClass();
        if5 if5Var = (if5) x78.p(ef5Var, wl2Var, i);
        if (if5Var == null) {
            return null;
        }
        yf5 yf5Var = ef5Var.D;
        yf5Var.getClass();
        return (rd5) uq7.f(this.y, if5Var, gg3Var, new ki7(yf5Var), td4Var, zy1.G);
    }

    @Override // defpackage.hi3
    public final Class t() {
        Class cls = (Class) ((cj3) this.z.getValue()).e.getValue();
        return cls == null ? this.y : cls;
    }

    public final String toString() {
        return "file class " + by5.a(this.y).a();
    }

    @Override // defpackage.hi3
    public final Collection u(vi4 vi4Var) {
        gz5 gz5Var = ((cj3) this.z.getValue()).d;
        wj3 wj3Var = cj3.g[1];
        Object objInvoke = gz5Var.invoke();
        objInvoke.getClass();
        return ((ja4) objInvoke).f(vi4Var, qo4.y);
    }
}
