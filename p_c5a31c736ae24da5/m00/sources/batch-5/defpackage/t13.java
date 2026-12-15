package defpackage;

import android.net.Uri;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t13 {
    public static final CancellationException k = new CancellationException("Prefetching is not enabled");
    public final zb5 a;
    public final i37 b;
    public final i37 c;
    public final gf2 d;
    public final ff2 e;
    public final ma4 f;
    public final ma4 g;
    public final o71 h;
    public final AtomicLong i;
    public final v13 j;

    static {
        new CancellationException("ImageRequest is null");
        new CancellationException("Modified URL is null");
    }

    public t13(zb5 zb5Var, Set set, ir1 ir1Var, d31 d31Var, ma4 ma4Var, ba5 ba5Var, wi1 wi1Var, o71 o71Var, ca7 ca7Var, l71 l71Var, v13 v13Var) {
        zb5Var.getClass();
        set.getClass();
        ir1Var.getClass();
        d31Var.getClass();
        ma4Var.getClass();
        ba5Var.getClass();
        wi1Var.getClass();
        o71Var.getClass();
        ca7Var.getClass();
        l71Var.getClass();
        v13Var.getClass();
        this.a = zb5Var;
        this.b = d31Var;
        this.c = wi1Var;
        this.d = new gf2(set);
        this.e = new ff2(ir1Var);
        this.i = new AtomicLong();
        this.f = ma4Var;
        this.g = ba5Var;
        this.h = o71Var;
        this.j = v13Var;
    }

    public final n1 a(d23 d23Var, Object obj, c23 c23Var, v26 v26Var, String str) {
        if (d23Var == null) {
            return t78.G(new NullPointerException());
        }
        try {
            zb5 zb5Var = this.a;
            zb5Var.getClass();
            ej2.z();
            ub5 ub5VarA = zb5Var.a(d23Var);
            if (d23Var.p != null) {
                ub5VarA = zb5Var.d(ub5VarA);
            }
            if (c23Var == null) {
                c23Var = c23.y;
            }
            return e(ub5VarA, d23Var, c23Var, obj, v26Var, str);
        } catch (Exception e) {
            return t78.G(e);
        }
    }

    public final n1 b(d23 d23Var, Object obj) {
        if (d23Var.b == null) {
            a66.m("Required value was null.");
            return null;
        }
        try {
            ub5 ub5VarC = this.a.c(d23Var);
            if (d23Var.h != null) {
                f23 f23VarB = f23.b(d23Var);
                f23VarB.d = null;
                d23Var = f23VarB.a();
            }
            return e(ub5VarC, d23Var, c23.y, obj, null, null);
        } catch (Exception e) {
            return t78.G(e);
        }
    }

    public final boolean c(Uri uri, b23 b23Var) {
        boolean zB;
        f23 f23VarD = f23.d(uri);
        f23VarD.g = b23Var;
        d23 d23VarA = f23VarD.a();
        Object obj = this.c.get();
        obj.getClass();
        vi1 vi1Var = (vi1) obj;
        this.h.getClass();
        qp6 qp6VarO = o71.o(d23VarA, d23VarA.b);
        b23 b23Var2 = d23VarA.a;
        b23Var2.getClass();
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int iOrdinal = b23Var2.ordinal();
            if (iOrdinal == 0) {
                zB = vi1Var.c().b(qp6VarO);
            } else if (iOrdinal == 1) {
                zB = vi1Var.b().b(qp6VarO);
            } else {
                if (iOrdinal != 2) {
                    throw new dp4();
                }
                zB = d(d23VarA);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zB;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public final boolean d(d23 d23Var) {
        Object obj = this.c.get();
        obj.getClass();
        this.h.getClass();
        qp6 qp6VarO = o71.o(d23Var, d23Var.b);
        Iterator it = ((vi1) obj).a().entrySet().iterator();
        while (it.hasNext()) {
            if (((n60) ((Map.Entry) it.next()).getValue()).b(qp6VarO)) {
                return true;
            }
        }
        return false;
    }

    public final n1 e(ub5 ub5Var, d23 d23Var, c23 c23Var, Object obj, v26 v26Var, String str) {
        gf2 gf2Var;
        ej2.z();
        if (d23Var != null) {
            gf2Var = this.d;
            if (v26Var != null) {
                gf2Var = new gf2(new v26[]{gf2Var, v26Var});
            }
        } else {
            a66.m("Required value was null.");
            gf2Var = null;
        }
        d73 d73Var = new d73(gf2Var, this.e);
        try {
            c23 c23Var2 = d23Var.l;
            pl6 pl6Var = new pl6(d23Var, String.valueOf(this.i.getAndIncrement()), str, null, d73Var, obj, c23Var2.x > c23Var.x ? c23Var2 : c23Var, false, d23Var.e || !dq7.c(d23Var.b), d23Var.k, this.j);
            ej2.z();
            ck0 ck0Var = new ck0(ub5Var, pl6Var, d73Var, 0);
            ej2.z();
            return ck0Var;
        } catch (Exception e) {
            return t78.G(e);
        }
    }

    public final n1 f(ub5 ub5Var, d23 d23Var, Object obj) {
        gb5 gb5Var = gb5.z;
        d73 d73Var = new d73(this.d, this.e);
        Uri uri = d23Var.b;
        uri.getClass();
        if (!uri.equals(uri)) {
            f23 f23VarB = f23.b(d23Var);
            f23VarB.a = uri;
            d23Var = f23VarB.a();
        }
        d23 d23Var2 = d23Var;
        try {
            c23 c23Var = d23Var2.l;
            if (c23Var.x <= 1) {
                c23Var = c23.y;
            }
            c23 c23Var2 = c23Var;
            String strValueOf = String.valueOf(this.i.getAndIncrement());
            this.j.t.getClass();
            pl6 pl6Var = new pl6(d23Var2, strValueOf, d73Var, obj, c23Var2, true, false, gb5Var, this.j);
            ub5Var.getClass();
            return new ck0(ub5Var, pl6Var, d73Var, 1);
        } catch (Exception e) {
            return t78.G(e);
        }
    }
}
