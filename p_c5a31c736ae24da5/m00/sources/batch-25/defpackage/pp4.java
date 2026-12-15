package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pp4 extends oh0 {
    public final boolean D;
    public final ArrayList E;
    public final di0 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp4(iw3 iw3Var, zh0 zh0Var, vi4 vi4Var, boolean z, int i) {
        super(iw3Var, zh0Var, vi4Var, dt6.l);
        zh0Var.getClass();
        this.D = z;
        l63 l63VarY = j93.Y(0, i);
        ArrayList arrayList = new ArrayList(il0.j0(l63VarY, 10));
        Iterator it = l63VarY.iterator();
        while (true) {
            k63 k63Var = (k63) it;
            if (!k63Var.z) {
                this.E = arrayList;
                List listG = ua1.g(this);
                int i2 = af1.a;
                nf4 nf4VarD = ye1.d(this);
                nf4VarD.getClass();
                this.F = new di0(this, listG, ml6.O(nf4VarD.g().e()), iw3Var);
                return;
            }
            int iNextInt = k63Var.nextInt();
            arrayList.add(bi7.m1(this, fs7.z, vi4.e("T" + iNextInt), iNextInt, iw3Var));
        }
    }

    public final boolean A() {
        return false;
    }

    public final boolean B() {
        return this.D;
    }

    public final /* bridge */ /* synthetic */ ja4 L() {
        return ia4.b;
    }

    public final cd getAnnotations() {
        return pr2.y;
    }

    public final bf1 getVisibility() {
        bf1 bf1Var = cf1.e;
        bf1Var.getClass();
        return bf1Var;
    }

    public final ja4 h0(bo3 bo3Var) {
        return ia4.b;
    }

    public final jh0 i0() {
        return null;
    }

    public final boolean isExternal() {
        return false;
    }

    public final boolean isInline() {
        return false;
    }

    public final Collection j() {
        return ir1.x;
    }

    public final qr7 k0() {
        return null;
    }

    public final boolean m0() {
        return false;
    }

    public final eh7 o() {
        return this.F;
    }

    public final boolean o0() {
        return false;
    }

    public final ze4 p() {
        return ze4.y;
    }

    public final List p0() {
        return this.E;
    }

    public final wh0 q() {
        return wh0.x;
    }

    public final boolean q0() {
        return false;
    }

    public final boolean r0() {
        return false;
    }

    public final boolean t0() {
        return false;
    }

    public final String toString() {
        return "class " + getName() + " (not found)";
    }
}
