package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ul2 extends xl2 {
    public final o32 x;

    public ul2(tl2 tl2Var) {
        tl2Var.y.f();
        tl2Var.z = false;
        this.x = tl2Var.y;
    }

    public final boolean i() {
        qr6 qr6Var = this.x.a;
        for (int i = 0; i < qr6Var.y.size(); i++) {
            if (!o32.e((Map.Entry) qr6Var.y.get(i))) {
                return false;
            }
        }
        Iterator it = qr6Var.c().iterator();
        while (it.hasNext()) {
            if (!o32.e((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int j() {
        qr6 qr6Var = this.x.a;
        int iD = 0;
        for (int i = 0; i < qr6Var.y.size(); i++) {
            Map.Entry entry = (Map.Entry) qr6Var.y.get(i);
            iD += o32.d((vl2) entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : qr6Var.c()) {
            iD += o32.d((vl2) entry2.getKey(), entry2.getValue());
        }
        return iD;
    }

    public final Object k(wl2 wl2Var) {
        o(wl2Var);
        vl2 vl2Var = wl2Var.d;
        Object obj = this.x.a.get(vl2Var);
        if (obj == null) {
            return wl2Var.b;
        }
        if (!vl2Var.z) {
            return wl2Var.a(obj);
        }
        if (vl2Var.y.x != c58.F) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(wl2Var.a(it.next()));
        }
        return arrayList;
    }

    public final boolean l(wl2 wl2Var) {
        o(wl2Var);
        vl2 vl2Var = wl2Var.d;
        o32 o32Var = this.x;
        o32Var.getClass();
        if (!vl2Var.z) {
            return o32Var.a.get(vl2Var) != null;
        }
        p70.s("hasField() can only be called on non-repeated fields.");
        return false;
    }

    public final void m() {
        this.x.f();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0019 */
    public final boolean n(rk0 rk0Var, z40 z40Var, q02 q02Var, int i) throws l83 {
        boolean z;
        boolean z2;
        Object objA;
        s3 s3Var;
        int i2 = i & 7;
        wl2 wl2Var = (wl2) q02Var.a.get(new p02(i >>> 3, c()));
        if (wl2Var == null) {
            z2 = true;
            z = false;
        } else {
            vl2 vl2Var = wl2Var.d;
            a58 a58Var = vl2Var.y;
            o32 o32Var = o32.c;
            if (i2 == a58Var.y) {
                z2 = false;
                z = false;
            } else if (vl2Var.z && a58Var.a() && i2 == 2) {
                z = true;
                z2 = false;
            } else {
                z2 = true;
                z = false;
            }
        }
        if (z2) {
            return rk0Var.q(i, z40Var);
        }
        ql2 ql2VarD = null;
        o32 o32Var2 = this.x;
        if (z) {
            int iD = rk0Var.d(rk0Var.k());
            vl2 vl2Var2 = wl2Var.d;
            if (vl2Var2.y != a58.D) {
                while (rk0Var.b() > 0) {
                    o32Var2.a(vl2Var2, o32.h(rk0Var, vl2Var2.y));
                }
            } else if (rk0Var.b() > 0) {
                rk0Var.k();
                throw null;
            }
            rk0Var.c(iD);
            return true;
        }
        vl2 vl2Var3 = wl2Var.d;
        a58 a58Var2 = vl2Var3.y;
        boolean z3 = vl2Var3.z;
        int iOrdinal = a58Var2.x.ordinal();
        if (iOrdinal == 7) {
            rk0Var.k();
            throw null;
        }
        if (iOrdinal != 8) {
            objA = o32.h(rk0Var, a58Var2);
        } else {
            if (!z3 && (s3Var = (s3) o32Var2.a.get(vl2Var3)) != null) {
                ql2VarD = s3Var.e();
            }
            if (ql2VarD == null) {
                ql2VarD = wl2Var.c.d();
            }
            if (a58Var2 == a58.B) {
                int i3 = vl2Var3.x;
                int i4 = rk0Var.i;
                if (i4 >= 64) {
                    throw new l83("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                }
                rk0Var.i = i4 + 1;
                ql2VarD.d(rk0Var, q02Var);
                rk0Var.a((i3 << 3) | 4);
                rk0Var.i--;
            } else {
                int iK = rk0Var.k();
                if (rk0Var.i >= 64) {
                    throw new l83("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                }
                int iD2 = rk0Var.d(iK);
                rk0Var.i++;
                ql2VarD.d(rk0Var, q02Var);
                rk0Var.a(0);
                rk0Var.i--;
                rk0Var.c(iD2);
            }
            objA = ql2VarD.a();
        }
        if (z3) {
            o32Var2.a(vl2Var3, wl2Var.b(objA));
            return true;
        }
        o32Var2.i(vl2Var3, wl2Var.b(objA));
        return true;
    }

    public final void o(wl2 wl2Var) {
        if (wl2Var.a == c()) {
            return;
        }
        p70.s("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }

    public ul2() {
        this.x = new o32();
    }
}
