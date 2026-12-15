package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class pk2 extends g1 {
    public static final uh0 I = new uh0(vy6.l, vi4.e("Function"));
    public static final uh0 J = new uh0(vy6.i, vi4.e("KFunction"));
    public final iw3 B;
    public final oz4 C;
    public final dl2 D;
    public final int E;
    public final ok2 F;
    public final rk2 G;
    public final List H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk2(iw3 iw3Var, f70 f70Var, dl2 dl2Var, int i) {
        super(iw3Var, dl2Var.a(i));
        f70Var.getClass();
        this.B = iw3Var;
        this.C = f70Var;
        this.D = dl2Var;
        this.E = i;
        this.F = new ok2(this);
        this.G = new rk2(iw3Var, this);
        ArrayList arrayList = new ArrayList();
        l63 l63Var = new l63(1, i, 1);
        ArrayList arrayList2 = new ArrayList(il0.j0(l63Var, 10));
        Iterator it = l63Var.iterator();
        while (true) {
            k63 k63Var = (k63) it;
            if (!k63Var.z) {
                break;
            }
            arrayList.add(bi7.m1(this, fs7.A, vi4.e("P" + k63Var.nextInt()), arrayList.size(), this.B));
            arrayList2.add(Unit.INSTANCE);
        }
        arrayList.add(bi7.m1(this, fs7.B, vi4.e("R"), arrayList.size(), this.B));
        this.H = gl0.b1(arrayList);
        dl2 dl2Var2 = this.D;
        qk2.x.getClass();
        dl2Var2.getClass();
        if (dl2Var2.equals(zk2.c) || dl2Var2.equals(cl2.c) || dl2Var2.equals(al2.c)) {
            return;
        }
        dl2Var2.equals(bl2.c);
    }

    public final boolean A() {
        return false;
    }

    public final boolean B() {
        return false;
    }

    public final /* bridge */ /* synthetic */ ja4 L() {
        return ia4.b;
    }

    public final dt6 e() {
        return dt6.l;
    }

    public final cd getAnnotations() {
        return pr2.y;
    }

    public final bf1 getVisibility() {
        bf1 bf1Var = cf1.e;
        bf1Var.getClass();
        return bf1Var;
    }

    public final f51 h() {
        return this.C;
    }

    public final ja4 h0(bo3 bo3Var) {
        return this.G;
    }

    public final /* bridge */ /* synthetic */ jh0 i0() {
        return null;
    }

    public final boolean isExternal() {
        return false;
    }

    public final boolean isInline() {
        return false;
    }

    public final /* bridge */ /* synthetic */ Collection j() {
        return dr1.x;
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
        return ze4.B;
    }

    public final List p0() {
        return this.H;
    }

    public final wh0 q() {
        return wh0.y;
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
        String strB = getName().b();
        strB.getClass();
        return strB;
    }
}
