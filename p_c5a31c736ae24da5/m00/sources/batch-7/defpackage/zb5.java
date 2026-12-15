package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zb5 {
    public final z47 A;
    public final z47 B;
    public final ContentResolver a;
    public final wb5 b;
    public final v05 c;
    public final boolean d;
    public final ca7 e;
    public final il1 f;
    public final boolean g;
    public final m23 h;
    public final Set i;
    public final LinkedHashMap j;
    public final z47 k;
    public final z47 l;
    public final z47 m;
    public final z47 n;
    public final z47 o;
    public final z47 p;
    public final z47 q;
    public final z47 r;
    public final z47 s;
    public final z47 t;
    public final z47 u;
    public final z47 v;
    public final z47 w;
    public final z47 x;
    public final z47 y;
    public final z47 z;

    public zb5(ContentResolver contentResolver, wb5 wb5Var, v05 v05Var, boolean z, ca7 ca7Var, il1 il1Var, boolean z2, kh4 kh4Var, ir1 ir1Var) {
        contentResolver.getClass();
        wb5Var.getClass();
        v05Var.getClass();
        ca7Var.getClass();
        il1Var.getClass();
        kh4Var.getClass();
        this.a = contentResolver;
        this.b = wb5Var;
        this.c = v05Var;
        this.d = z;
        this.e = ca7Var;
        this.f = il1Var;
        this.g = z2;
        this.h = kh4Var;
        this.i = ir1Var;
        this.j = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        this.k = new z47(new yb5(this, 0));
        this.l = new z47(new yb5(this, 17));
        this.m = new z47(new yb5(this, 1));
        this.n = new z47(new yb5(this, 2));
        this.o = new z47(new yb5(this, 3));
        this.p = new z47(new yb5(this, 4));
        this.q = new z47(new yb5(this, 5));
        this.r = new z47(new yb5(this, 6));
        this.s = new z47(new yb5(this, 7));
        this.t = new z47(new yb5(this, 8));
        this.u = new z47(new yb5(this, 9));
        this.v = new z47(new yb5(this, 10));
        this.w = new z47(new yb5(this, 11));
        this.x = new z47(new yb5(this, 12));
        this.y = new z47(new yb5(this, 13));
        this.z = new z47(new yb5(this, 14));
        this.A = new z47(new yb5(this, 15));
        this.B = new z47(new yb5(this, 16));
    }

    public final ub5 a(d23 d23Var) {
        ej2.z();
        Uri uri = d23Var.b;
        uri.getClass();
        int i = d23Var.c;
        if (i == 0) {
            return (ub5) this.n.getValue();
        }
        z47 z47Var = this.v;
        z47 z47Var2 = this.x;
        switch (i) {
            case 2:
                return d23Var.a() ? (ub5) z47Var2.getValue() : (ub5) z47Var.getValue();
            case 3:
                return d23Var.a() ? (ub5) z47Var2.getValue() : (ub5) this.u.getValue();
            case 4:
                if (d23Var.a()) {
                    return (ub5) z47Var2.getValue();
                }
                String type = this.a.getType(uri);
                Map map = x94.a;
                return type != null ? u17.h0(type, "video/", false) : false ? (ub5) z47Var.getValue() : (ub5) this.w.getValue();
            case 5:
                return (ub5) this.A.getValue();
            case 6:
                return (ub5) this.z.getValue();
            case 7:
                return (ub5) this.B.getValue();
            case 8:
                return (ub5) this.y.getValue();
            default:
                Set set = this.i;
                if (set != null) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        throw pa3.f(it);
                    }
                }
                throw new IllegalArgumentException("Unsupported uri scheme! Uri is: <" + ta4.h(uri) + "> " + (set != null ? Integer.valueOf(set.size()) : null) + " custom factories");
        }
    }

    public final ub5 b(d23 d23Var) {
        q58.s(Boolean.valueOf(d23Var.l.x <= 3));
        int i = d23Var.c;
        if (i == 0) {
            return (ub5) this.p.getValue();
        }
        if (i == 2 || i == 3) {
            return (ub5) this.r.getValue();
        }
        Uri uri = d23Var.b;
        uri.getClass();
        p70.s("Unsupported uri scheme for encoded image fetch! Uri is: ".concat(ta4.h(uri)));
        return null;
    }

    public final ub5 c(d23 d23Var) {
        ej2.z();
        q58.s(Boolean.valueOf(d23Var.l.x <= 3));
        Uri uri = d23Var.b;
        uri.getClass();
        int i = d23Var.c;
        if (i == 0) {
            return (ub5) this.k.getValue();
        }
        if (i == 2 || i == 3) {
            return (ub5) this.l.getValue();
        }
        if (i == 4) {
            return (ub5) this.m.getValue();
        }
        Set set = this.i;
        if (set != null) {
            Iterator it = set.iterator();
            if (it.hasNext()) {
                throw pa3.f(it);
            }
        }
        p70.s("Unsupported uri scheme for encoded image fetch! Uri is: ".concat(ta4.h(uri)));
        return null;
    }

    public final synchronized ub5 d(ub5 ub5Var) {
        ub5 ub5Var2;
        ub5Var2 = (ub5) this.j.get(ub5Var);
        if (ub5Var2 == null) {
            wb5 wb5Var = this.b;
            wb5Var.getClass();
            ub5Var.getClass();
            pi1 pi1Var = new pi1(ub5Var, wb5Var.o, (ExecutorService) ((r57) wb5Var.f).A);
            wb5 wb5Var2 = this.b;
            wb5Var2.getClass();
            pi1 pi1Var2 = new pi1(wb5Var2.m, wb5Var2.n, pi1Var, 3);
            this.j.put(ub5Var, pi1Var2);
            ub5Var2 = pi1Var2;
        }
        return ub5Var2;
    }

    public final ub5 e(ub5 ub5Var) {
        wb5 wb5Var = this.b;
        wb5Var.getClass();
        ma4 ma4Var = wb5Var.m;
        o71 o71Var = wb5Var.n;
        s10 s10Var = new s10(o71Var, new u10(ma4Var, o71Var, ub5Var, 0), wb5Var.r);
        ca7 ca7Var = this.e;
        ca7Var.getClass();
        ba7 ba7Var = new ba7(s10Var, ca7Var);
        ma4Var.getClass();
        o71Var.getClass();
        return new q10(ma4Var, o71Var, ba7Var, 0);
    }

    public final ub5 f(ov3 ov3Var, va7[] va7VarArr) {
        p8 p8Var = new p8(g(ov3Var), 0);
        wb5 wb5Var = this.b;
        m23 m23Var = this.h;
        ba7 ba7Var = new ba7(wb5Var.a(new p8((va7[]) Arrays.copyOf(va7VarArr, va7VarArr.length)), true, m23Var), 1, new ka7((ExecutorService) ((r57) wb5Var.f).B, wb5Var.a(p8Var, true, m23Var)));
        ej2.z();
        wb5Var.getClass();
        return e(new z51(wb5Var.a, (ExecutorService) ((r57) wb5Var.f).z, wb5Var.b, wb5Var.c, wb5Var.d, wb5Var.e, ba7Var, wb5Var.q, wb5Var.p));
    }

    public final s10 g(ub5 ub5Var) {
        boolean z = this.g;
        wb5 wb5Var = this.b;
        if (z) {
            ej2.z();
            ub5Var = new pi1(wb5Var.k, wb5Var.n, new pi1(wb5Var.k, wb5Var.n, ub5Var), 0);
        }
        wb5Var.getClass();
        ba5 ba5Var = wb5Var.l;
        o71 o71Var = wb5Var.n;
        return new s10(o71Var, new u10(ba5Var, o71Var, ub5Var, 1), wb5Var.r);
    }
}
