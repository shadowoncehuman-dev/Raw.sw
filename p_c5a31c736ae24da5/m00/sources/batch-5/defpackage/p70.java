package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import java.io.EOFException;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class p70 implements d12, ph, mt3, kk2 {
    public final /* synthetic */ int x;
    public static final p70 y = new p70(0);
    public static final p70 z = new p70(3);
    public static final p70 A = new p70(4);

    public /* synthetic */ p70(int i) {
        this.x = i;
    }

    public static /* synthetic */ void b() {
        throw new UnsupportedOperationException();
    }

    public static /* synthetic */ void c(int i, int i2) throws EOFException {
        throw new EOFException("DEF length " + i + ((Object) " object truncated by ") + i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(int i, int i2, String str) {
        throw new IllegalArgumentException((str + i + ((char) i2)).toString());
    }

    public static /* synthetic */ void f(uf2 uf2Var, String str) {
        throw new IllegalStateException(str + ((Object) uf2Var.toString()) + ((Object) " is already attached to a FragmentManager."));
    }

    public static /* synthetic */ void g(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void h(Object obj, Object obj2) {
        throw new g37("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void k(Object obj, Object obj2, String str) {
        throw new hd3(str + obj + ((Object) " at path ") + obj2);
    }

    public static /* synthetic */ void l(Object obj, String str) throws b0 {
        throw new b0(str + obj);
    }

    public static /* synthetic */ void m(String str) {
        throw new n50(str);
    }

    public static /* synthetic */ void n(String str, Object obj, Exception exc) {
        throw new k0(str + obj, exc);
    }

    public static /* synthetic */ void o(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void p() throws EOFException {
        throw new EOFException();
    }

    public static /* synthetic */ void q(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void r(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void s(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void t(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    public List a(String str, boolean z2, boolean z3) {
        return s44.e(str, z2, z3);
    }

    public Object apply(Object obj) {
        a12 a12Var = (a12) obj;
        a12Var.getClass();
        return a12Var.getClass().getSimpleName();
    }

    public a12[] e() {
        switch (this.x) {
            case 10:
                return new a12[]{new w4()};
            case 11:
                return new a12[]{new y4()};
            case 12:
                return new a12[]{new w8(0)};
            default:
                return new a12[]{new v9()};
        }
    }

    public void invoke(Object obj) {
        long jU;
        pm4 pm4Var;
        yx1 yx1Var;
        cc1 cc1Var;
        switch (this.x) {
            case 17:
                b71 b71Var = (b71) obj;
                f71 f71Var = b71Var.b;
                if (b71Var == f71Var.j && f71Var.n != null) {
                    c71 c71Var = f71Var.p;
                    int i = c71Var.b;
                    if (i != -1) {
                        long j = ((lq) c71Var.e).f / i;
                        hs hsVar = f71Var.t;
                        hsVar.getClass();
                        jU = sq7.U(hsVar.a.getSampleRate(), j);
                    } else {
                        jU = -9223372036854775807L;
                    }
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - f71Var.W;
                    pm4 pm4Var2 = f71Var.n;
                    int i2 = ((lq) f71Var.p.e).f;
                    long jC0 = sq7.c0(jU);
                    d74 d74Var = ((i44) pm4Var2.y).g1;
                    Handler handler = (Handler) d74Var.y;
                    if (handler != null) {
                        handler.post(new hr(d74Var, i2, jC0, jElapsedRealtime));
                        return;
                    }
                    return;
                }
                return;
            case 18:
                b71 b71Var2 = (b71) obj;
                b71Var2.getClass();
                f71.c0.getAndDecrement();
                pm4 pm4Var3 = b71Var2.b.n;
                if (pm4Var3 != null) {
                    int i3 = b71Var2.a.a;
                    to4 to4Var = new to4(14);
                    d74 d74Var2 = ((i44) pm4Var3.y).g1;
                    Handler handler2 = (Handler) d74Var2.y;
                    if (handler2 != null) {
                        handler2.post(new hr(d74Var2, to4Var, 3));
                        return;
                    }
                    return;
                }
                return;
            case 19:
                b71 b71Var3 = (b71) obj;
                f71 f71Var2 = b71Var3.b;
                if (b71Var3 == f71Var2.j && (pm4Var = f71Var2.n) != null && f71Var2.O && (yx1Var = ((o44) ((i44) pm4Var.y)).g0) != null) {
                    yx1Var.a();
                    return;
                }
                return;
            case 20:
                b71 b71Var4 = (b71) obj;
                f71 f71Var3 = b71Var4.b;
                if (b71Var4 != f71Var3.j) {
                    return;
                }
                f71Var3.N = true;
                return;
            default:
                pm4 pm4Var4 = ((a71) obj).a.n;
                if (pm4Var4 != null) {
                    i44 i44Var = (i44) pm4Var4.y;
                    synchronized (((py) i44Var).x) {
                        cc1Var = ((py) i44Var).O;
                        break;
                    }
                    if (cc1Var != null) {
                        synchronized (cc1Var.c) {
                            cc1Var.f.getClass();
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public void i(Serializable serializable, Object obj) {
    }
}
