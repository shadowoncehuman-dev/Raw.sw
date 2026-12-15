package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class of4 extends g51 implements nf4 {
    public final iw3 A;
    public final gn3 B;
    public final Map C;
    public final xz4 D;
    public z98 E;
    public rz4 F;
    public final boolean G;
    public final dw3 H;
    public final z47 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of4(vi4 vi4Var, iw3 iw3Var, gn3 gn3Var, int i) {
        super(pr2.y, vi4Var);
        vi4Var.getClass();
        this.A = iw3Var;
        this.B = gn3Var;
        if (!vi4Var.y) {
            c82.k(vi4Var, "Module name must be special: ");
            throw null;
        }
        this.C = er1.x;
        xz4.a.getClass();
        xz4 xz4Var = (xz4) n0(o71.J);
        this.D = xz4Var == null ? wz4.b : xz4Var;
        this.G = true;
        this.H = iw3Var.b(new c1(27, this));
        this.I = new z47(new jf3(this, 1));
    }

    public final Object H(j51 j51Var, Object obj) {
        return j51Var.z(this, obj);
    }

    @Override // defpackage.nf4
    public final List c0() {
        if (this.E != null) {
            return dr1.x;
        }
        String str = getName().x;
        str.getClass();
        c82.p(str, " were not set", "Dependencies of module ");
        return null;
    }

    @Override // defpackage.nf4
    public final yp3 e0(nf2 nf2Var) {
        nf2Var.getClass();
        i1();
        return (yp3) this.H.invoke(nf2Var);
    }

    @Override // defpackage.nf4
    public final Collection f(nf2 nf2Var, Function1 function1) {
        nf2Var.getClass();
        i1();
        i1();
        return ((no0) this.I.getValue()).f(nf2Var, function1);
    }

    @Override // defpackage.nf4
    public final gn3 g() {
        return this.B;
    }

    public final f51 h() {
        return null;
    }

    public final void i1() {
        if (this.G) {
            return;
        }
        if (n0(vl8.a) != null) {
            q80.b();
        } else {
            throw new g83("Accessing invalid module descriptor " + this);
        }
    }

    @Override // defpackage.nf4
    public final Object n0(zr0 zr0Var) {
        zr0Var.getClass();
        Object obj = this.C.get(zr0Var);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(g51.h1(this));
        if (!this.G) {
            sb.append(" !isValid");
        }
        sb.append(" packageFragmentProvider: ");
        rz4 rz4Var = this.F;
        sb.append(rz4Var != null ? rz4Var.getClass().getSimpleName() : null);
        return sb.toString();
    }

    @Override // defpackage.nf4
    public final boolean x(nf4 nf4Var) {
        nf4Var.getClass();
        if (this == nf4Var) {
            return true;
        }
        this.E.getClass();
        if (gl0.w0(ir1.x, nf4Var)) {
            return true;
        }
        c0();
        return nf4Var.c0().contains(this);
    }
}
