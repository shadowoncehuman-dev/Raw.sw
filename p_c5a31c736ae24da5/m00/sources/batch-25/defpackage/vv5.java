package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vv5 {
    public final qv5 a;
    public final ArrayList b;
    public final int c;
    public final ew1 d;
    public final sa6 e;
    public final int f;
    public final int g;
    public final int h;
    public int i;

    public vv5(qv5 qv5Var, ArrayList arrayList, int i, ew1 ew1Var, sa6 sa6Var, int i2, int i3, int i4) {
        sa6Var.getClass();
        this.a = qv5Var;
        this.b = arrayList;
        this.c = i;
        this.d = ew1Var;
        this.e = sa6Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    public static vv5 a(vv5 vv5Var, int i, ew1 ew1Var, sa6 sa6Var, int i2) {
        if ((i2 & 1) != 0) {
            i = vv5Var.c;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            ew1Var = vv5Var.d;
        }
        ew1 ew1Var2 = ew1Var;
        if ((i2 & 4) != 0) {
            sa6Var = vv5Var.e;
        }
        sa6 sa6Var2 = sa6Var;
        int i4 = vv5Var.f;
        int i5 = vv5Var.g;
        int i6 = vv5Var.h;
        sa6Var2.getClass();
        return new vv5(vv5Var.a, vv5Var.b, i3, ew1Var2, sa6Var2, i4, i5, i6);
    }

    public final m46 b(sa6 sa6Var) {
        sa6Var.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            a66.m("Check failed.");
            return null;
        }
        this.i++;
        ew1 ew1Var = this.d;
        if (ew1Var != null) {
            gw1 gw1Var = (gw1) ew1Var.e;
            jv2 jv2Var = (jv2) sa6Var.y;
            gw1Var.getClass();
            jv2Var.getClass();
            jv2 jv2Var2 = gw1Var.b.i;
            if (jv2Var.e != jv2Var2.e || !t73.d(jv2Var.d, jv2Var2.d)) {
                a66.l(arrayList.get(i - 1), " must retain the same host and port", "network interceptor ");
                return null;
            }
            if (this.i != 1) {
                a66.l(arrayList.get(i - 1), " must call proceed() exactly once", "network interceptor ");
                return null;
            }
        }
        int i2 = i + 1;
        vv5 vv5VarA = a(this, i2, null, sa6Var, 58);
        w63 w63Var = (w63) arrayList.get(i);
        m46 m46VarA = w63Var.a(vv5VarA);
        if (m46VarA == null) {
            throw new NullPointerException("interceptor " + w63Var + " returned null");
        }
        if (ew1Var != null && i2 < arrayList.size() && vv5VarA.i != 1) {
            a66.l(w63Var, " must call proceed() exactly once", "network interceptor ");
            return null;
        }
        if (m46VarA.D != null) {
            return m46VarA;
        }
        a66.l(w63Var, " returned a response with no body", "interceptor ");
        return null;
    }
}
