package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class sc3 {
    public static final rc3 d = new rc3(new bd3(false, false, true, "    ", "type", true, th0.y), f66.b);
    public final bd3 a;
    public final yk4 b;
    public final xe1 c = new xe1(0);

    public sc3(bd3 bd3Var, yk4 yk4Var) {
        this.a = bd3Var;
        this.b = yk4Var;
    }

    public final Object a(ek3 ek3Var, md3 md3Var) {
        w2 oe3Var;
        ek3Var.getClass();
        md3Var.getClass();
        String str = null;
        if (md3Var instanceof ge3) {
            oe3Var = new ue3(this, (ge3) md3Var, str, 12);
        } else if (md3Var instanceof vc3) {
            oe3Var = new ve3(this, (vc3) md3Var);
        } else {
            if (!(md3Var instanceof zd3) && !md3Var.equals(ce3.INSTANCE)) {
                c82.b();
                return null;
            }
            oe3Var = new oe3(this, (me3) md3Var, null);
        }
        return oe3Var.d(ek3Var);
    }

    public final Object b(ek3 ek3Var, String str) {
        ek3Var.getClass();
        str.getClass();
        wd7 wd7Var = new wd7(str);
        Object objD = new x07(this, r68.OBJ, wd7Var, ek3Var.d()).d(ek3Var);
        if (wd7Var.i() == 10) {
            return objD;
        }
        wd7.q(wd7Var, "Expected EOF after parsing, but had " + str.charAt(wd7Var.y - 1) + " instead", 0, 6);
        throw null;
    }

    public final md3 c(hk hkVar, ArrayList arrayList) {
        yx5 yx5Var = new yx5();
        new pe3(this, new gf6(3, yx5Var), 1).f(hkVar, arrayList);
        Object obj = yx5Var.x;
        if (obj != null) {
            return (md3) obj;
        }
        t73.J("result");
        throw null;
    }

    public final String d(ek3 ek3Var, Object obj) {
        char[] cArr;
        ek3Var.getClass();
        sw swVar = new sw((char) 0, 9);
        cf0 cf0Var = cf0.c;
        synchronized (cf0Var) {
            dk dkVar = cf0Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (dkVar.isEmpty() ? null : dkVar.removeLast());
            if (cArr2 != null) {
                cf0Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        swVar.z = cArr;
        try {
            new y07(this.a.b ? new eo0(swVar, this) : new b40(swVar), this, r68.OBJ, new sd3[r68.E.a()]).f(ek3Var, obj);
            return swVar.toString();
        } finally {
            swVar.E();
        }
    }
}
