package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.image.ImageOutput;
import io.sentry.a2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wx1 implements ExoPlayer, q55 {
    public final ip6 A;
    public final f21 B;
    public final long C;
    public final k8 D;
    public final aq1 E;
    public final n21 F;
    public final d74 G;
    public final d74 H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public s33 O;
    public qg6 P;
    public ai6 Q;
    public cp6 R;
    public m55 S;
    public d64 T;
    public d64 U;
    public Object V;
    public Surface W;
    public SurfaceHolder X;
    public ou6 Y;
    public boolean Z;
    public TextureView a0;
    public final jb7 b;
    public final int b0;
    public final wd7 c;
    public int c0;
    public final m55 d;
    public zq6 d0;
    public final fp0 e;
    public yn e0;
    public final Context f;
    public float f0;
    public final wx1 g;
    public float g0;
    public final py[] h;
    public boolean h0;
    public final py[] i;
    public my0 i0;
    public final cc1 j;
    public final boolean j0;
    public final p57 k;
    public boolean k0;
    public final ox1 l;
    public final int l0;
    public final ey1 m;
    public boolean m0;
    public final pt3 n;
    public final vg1 n0;
    public final CopyOnWriteArraySet o;
    public nv7 o0;
    public final hb7 p;
    public final long p0;
    public final ArrayList q;
    public final long q0;
    public final boolean r;
    public final long r0;
    public final y84 s;
    public d64 s0;
    public final y61 t;
    public v45 t0;
    public final Looper u;
    public int u0;
    public final h71 v;
    public long v0;
    public final j57 w;
    public final rx1 x;
    public final sx1 y;
    public final cj2 z;

    static {
        z54.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, wx1] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14, types: [wx1] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object, ux1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class oO00o0oOoo0.OOoOo000o000o$OOoooOoOo0OO
    	at oO00o0oOoo0.OOoOo000o000o.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:17)
    	at ooO0OOo0oo00Oo0.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:3)
    	at OoOOoOO00O0.o00O0Oo0o0O.o00oo0o0o000oOo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:14)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:102)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.ooO0Oo0O0OOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:74)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:21)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.OOoooOoOo0OO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:1)
    	at oOoOOOOO000O.O0ooOOOO00OOOOO.apply(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:44)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:32)
     */
    public wx1(hx1 hx1Var) throws Throwable {
        Throwable th;
        wx1 wx1Var;
        int i;
        wx1 wx1Var2;
        int i2;
        ?? obj = new Object();
        obj.b = new jb7();
        obj.e = new fp0();
        try {
            q40.u("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(obj)) + " [AndroidXMedia3/1.9.1] [" + sq7.a + "]");
            Context context = hx1Var.a;
            j57 j57Var = hx1Var.b;
            obj.f = context.getApplicationContext();
            hx1Var.h.getClass();
            obj.t = new y61(j57Var);
            obj.l0 = hx1Var.j;
            obj.e0 = hx1Var.k;
            obj.b0 = hx1Var.m;
            obj.c0 = 0;
            obj.h0 = false;
            obj.C = hx1Var.v;
            rx1 rx1Var = new rx1(obj);
            obj.x = rx1Var;
            obj.y = new sx1();
            py[] pyVarArrA = ((pa1) hx1Var.c.get()).a(new Handler(hx1Var.i), rx1Var, rx1Var, rx1Var, rx1Var);
            obj.h = pyVarArrA;
            t78.s(pyVarArrA.length > 0);
            obj.i = new py[pyVarArrA.length];
            int i3 = 0;
            while (true) {
                py[] pyVarArr = obj.i;
                if (i3 >= pyVarArr.length) {
                    break;
                }
                int i4 = obj.h[i3].y;
                pyVarArr[i3] = null;
                i3++;
                wx1Var.e.c();
                throw th;
            }
            cc1 cc1Var = (cc1) hx1Var.e.get();
            obj.j = cc1Var;
            obj.s = (y84) hx1Var.d.get();
            h71 h71Var = (h71) hx1Var.g.get();
            obj.v = h71Var;
            obj.r = hx1Var.n;
            obj.Q = hx1Var.o;
            obj.p0 = hx1Var.q;
            obj.q0 = hx1Var.r;
            obj.r0 = hx1Var.s;
            obj.P = hx1Var.p;
            Looper looper = hx1Var.i;
            obj.u = looper;
            obj.w = j57Var;
            obj.g = obj;
            obj.n = new pt3(new CopyOnWriteArraySet(), looper, looper.getThread(), j57Var, new x61((wx1) obj), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            obj.o = copyOnWriteArraySet;
            obj.q = new ArrayList();
            obj.R = new cp6();
            py[] pyVarArr2 = obj.h;
            wd7 wd7Var = new wd7(new q16[pyVarArr2.length], new jy1[pyVarArr2.length], zd7.b, (Object) null);
            obj.c = wd7Var;
            obj.p = new hb7();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i5 : new int[]{1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32}) {
                t78.s(!false);
                sparseBooleanArray.append(i5, true);
            }
            t78.s(!false);
            sparseBooleanArray.append(29, true);
            t78.s(!false);
            ua2 ua2Var = new ua2(sparseBooleanArray);
            obj.d = new m55(ua2Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i6 = 0; i6 < ua2Var.a.size(); i6++) {
                int iB = ua2Var.b(i6);
                t78.s(!false);
                sparseBooleanArray2.append(iB, true);
            }
            t78.s(!false);
            sparseBooleanArray2.append(4, true);
            t78.s(!false);
            sparseBooleanArray2.append(10, true);
            t78.s(!false);
            obj.S = new m55(new ua2(sparseBooleanArray2));
            obj.k = j57Var.a(looper, null);
            ox1 ox1Var = new ox1(obj, 0);
            obj.l = ox1Var;
            obj.t0 = v45.k(wd7Var);
            obj.t.X(obj, looper);
            g75 g75Var = new g75(hx1Var.C);
            n21 n21Var = null;
            ey1 ey1Var = new ey1(obj.f, obj.h, obj.i, cc1Var, wd7Var, (yt3) hx1Var.f.get(), h71Var, obj.I, obj.J, obj.t, obj.Q, hx1Var.t, hx1Var.u, looper, j57Var, ox1Var, g75Var, obj.y, hx1Var.D);
            p57 p57Var = ey1Var.E;
            obj.m = ey1Var;
            Looper looper2 = ey1Var.G;
            obj.f0 = 1.0f;
            obj.I = 0;
            d64 d64Var = d64.K;
            obj.T = d64Var;
            obj.U = d64Var;
            obj.s0 = d64Var;
            obj.u0 = -1;
            obj.i0 = my0.d;
            obj.j0 = true;
            obj.s(obj.t);
            Handler handler = new Handler(looper);
            y61 y61Var = obj.t;
            h71Var.getClass();
            y61Var.getClass();
            pm4 pm4Var = h71Var.c;
            pm4Var.getClass();
            CopyOnWriteArrayList<nw> copyOnWriteArrayList = (CopyOnWriteArrayList) pm4Var.y;
            for (nw nwVar : copyOnWriteArrayList) {
                if (nwVar.b == y61Var) {
                    nwVar.c = true;
                    copyOnWriteArrayList.remove(nwVar);
                }
            }
            copyOnWriteArrayList.add(new nw(handler, y61Var));
            copyOnWriteArraySet.add(obj.x);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 31) {
                Context context2 = obj.f;
                i = 0;
                try {
                    wx1Var2 = this;
                    j57Var.a(ey1Var.G, null).c(new qx1(0, context2, this, g75Var, hx1Var.A));
                } catch (Throwable th2) {
                    th = th2;
                    wx1Var = this;
                }
            } else {
                i = 0;
                wx1Var2 = obj;
            }
            wx1 wx1Var3 = wx1Var2;
            try {
                k8 k8Var = new k8(Integer.valueOf(i), looper2, looper, j57Var, new ox1(wx1Var2, 1));
                wx1Var3.D = k8Var;
                k8Var.t(new lt1(1, wx1Var3));
                cj2 cj2Var = new cj2(hx1Var.a, looper2, hx1Var.i, wx1Var3.x, j57Var);
                wx1Var3.z = cj2Var;
                cj2Var.z(hx1Var.l);
                boolean z = (hx1Var.w == Integer.MAX_VALUE || hx1Var.x == Integer.MAX_VALUE || hx1Var.y == Integer.MAX_VALUE || hx1Var.z == Integer.MAX_VALUE) ? i : 1;
                ip6 ip6Var = new ip6(context, looper2, j57Var);
                wx1Var3.A = ip6Var;
                if (ip6Var.a != z) {
                    ip6Var.a = z;
                    ip6Var.d(z, ip6Var.b);
                }
                wx1Var3.B = new f21(context, looper2, j57Var);
                wx1Var3.n0 = vg1.c;
                wx1Var3.o0 = nv7.d;
                wx1Var3.d0 = zq6.c;
                if (i7 >= 34) {
                    final n21 n21Var2 = new n21();
                    n21Var2.z = wx1Var3;
                    n21Var2.x = new WeakReference(context);
                    ?? r1 = new IntConsumer() { // from class: ux1
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i8) {
                            wx1 wx1Var4 = (wx1) n21Var2.z;
                            if (wx1Var4.m0) {
                                return;
                            }
                            wx1Var4.q1(1, 19, Integer.valueOf(i8));
                        }
                    };
                    n21Var2.y = r1;
                    i2 = i;
                    is.l(context, new vx1(i2, wx1Var3.w.a(wx1Var3.u, null)), r1);
                    n21Var = n21Var2;
                } else {
                    i2 = i;
                }
                wx1Var3.F = n21Var;
                wx1Var3.G = new d74(13);
                wx1Var3.H = new d74(13);
                obj = wx1Var3;
                obj.E = new aq1(obj, wx1Var3.x, wx1Var3.w, hx1Var.w, hx1Var.x, hx1Var.y, hx1Var.z);
                p57Var.a(38, obj.P).b();
                yn ynVar = obj.e0;
                p57Var.getClass();
                o57 o57VarB = p57.b();
                o57VarB.a = p57Var.a.obtainMessage(31, i2, i2, ynVar);
                o57VarB.b();
                obj.q1(1, 3, obj.e0);
                obj.q1(2, 4, Integer.valueOf(obj.b0));
                obj.q1(2, 5, Integer.valueOf(obj.c0));
                obj.q1(1, 9, Boolean.valueOf(obj.h0));
                obj.q1(6, 8, obj.y);
                obj.q1(-1, 16, Integer.valueOf(obj.l0));
                obj.e.c();
            } catch (Throwable th3) {
                th = th3;
                wx1Var = wx1Var3;
            }
        } catch (Throwable th4) {
            th = th4;
            wx1Var = obj;
        }
    }

    public static vd7 T0(vd7 vd7Var, s33 s33Var) {
        ud7 ud7VarA = vd7Var.a();
        em7 em7VarH = s33Var.h();
        while (em7VarH.hasNext()) {
            ud7VarA.m(((Integer) em7VarH.next()).intValue(), true);
        }
        return ud7VarA.b();
    }

    public static long d1(v45 v45Var) {
        jb7 jb7Var = new jb7();
        hb7 hb7Var = new hb7();
        v45Var.a.g(v45Var.b.a, hb7Var);
        long j = v45Var.c;
        return j == -9223372036854775807L ? v45Var.a.m(hb7Var.c, jb7Var, 0L).k : hb7Var.e + j;
    }

    public static v45 g1(v45 v45Var, int i) {
        v45 v45VarH = v45Var.h(i);
        return (i == 1 || i == 4) ? v45VarH.b(false) : v45VarH;
    }

    public final yn A() {
        z1();
        return this.e0;
    }

    public final void A0(int i, y54 y54Var) {
        I(i, i + 1, e33.o(y54Var));
    }

    public final void B(int i, boolean z) {
        z1();
    }

    public final Looper B0() {
        return this.u;
    }

    public final vg1 C() {
        z1();
        return this.n0;
    }

    public final void C0() {
        z1();
        if (this.f0 != 0.0f) {
            P(0.0f);
        }
    }

    public final void D() {
        z1();
    }

    public final void D0(y54 y54Var) {
        P0(e33.o(y54Var));
    }

    public final void E(int i, int i2) {
        z1();
    }

    public final void E0() {
        z1();
    }

    public final void F(int i) {
        z1();
    }

    public final boolean F0() {
        z1();
        return this.J;
    }

    public final int G() {
        z1();
        if (g()) {
            return this.t0.b.c;
        }
        return -1;
    }

    public final vd7 G0() {
        z1();
        wb1 wb1VarD = this.j.d();
        if (!this.N) {
            return wb1VarD;
        }
        wb1VarD.getClass();
        vb1 vb1Var = new vb1(wb1VarD);
        vb1Var.n(this.O);
        return new wb1(vb1Var);
    }

    public final void H(SurfaceView surfaceView) {
        z1();
        if (surfaceView instanceof wt7) {
            m1();
            t1(surfaceView);
            s1(surfaceView.getHolder());
            return;
        }
        if (!(surfaceView instanceof ou6)) {
            O(surfaceView == null ? null : surfaceView.getHolder());
            return;
        }
        m1();
        this.Y = (ou6) surfaceView;
        k75 k75VarY0 = Y0(this.y);
        t78.s(!k75VarY0.f);
        k75VarY0.c = 10000;
        ou6 ou6Var = this.Y;
        t78.s(!k75VarY0.f);
        k75VarY0.d = ou6Var;
        k75VarY0.b();
        this.Y.x.add(this.x);
        t1(this.Y.getVideoSurface());
        s1(surfaceView.getHolder());
    }

    public final long H0() {
        z1();
        if (this.t0.a.p()) {
            return this.v0;
        }
        v45 v45Var = this.t0;
        long j = 0;
        if (v45Var.k.d != v45Var.b.d) {
            return sq7.c0(v45Var.a.m(l0(), this.b, 0L).l);
        }
        long j2 = v45Var.q;
        if (this.t0.k.b()) {
            v45 v45Var2 = this.t0;
            v45Var2.a.g(v45Var2.k.a, this.p).d(this.t0.k.b);
        } else {
            j = j2;
        }
        v45 v45Var3 = this.t0;
        kb7 kb7Var = v45Var3.a;
        Object obj = v45Var3.k.a;
        hb7 hb7Var = this.p;
        kb7Var.g(obj, hb7Var);
        return sq7.c0(j + hb7Var.e);
    }

    public final void I(int i, int i2, List list) {
        z1();
        t78.g(i >= 0 && i2 >= i);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        if (i > size) {
            return;
        }
        int iMin = Math.min(i2, size);
        if (iMin - i == list.size()) {
            int i3 = i;
            while (true) {
                if (i3 >= iMin) {
                    this.K++;
                    p57 p57Var = this.m.E;
                    p57Var.getClass();
                    o57 o57VarB = p57.b();
                    o57VarB.a = p57Var.a.obtainMessage(27, i, iMin, list);
                    o57VarB.b();
                    for (int i4 = i; i4 < iMin; i4++) {
                        tx1 tx1Var = (tx1) arrayList.get(i4);
                        kb7 kb7Var = tx1Var.c;
                        y54 y54Var = (y54) list.get(i4 - i);
                        tx1Var.c = kb7Var instanceof lb7 ? new lb7(((kf2) ((lb7) kb7Var)).e, y54Var) : new lb7(kb7Var, y54Var);
                    }
                    x1(this.t0.j(new r75(arrayList, this.R)), 0, false, 4, -9223372036854775807L, -1, false);
                    return;
                }
                if (!((n68) ((tx1) arrayList.get(i3)).b).H.a((y54) list.get(i3 - i))) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        ArrayList arrayListX0 = X0(list);
        if (!this.t0.a.p()) {
            v45 v45VarL1 = l1(U0(this.t0, iMin, arrayListX0), i, iMin);
            x1(v45VarL1, 0, !v45VarL1.b.a.equals(this.t0.b.a), 4, a1(v45VarL1), -1, false);
        } else {
            boolean z = this.u0 == -1;
            z1();
            r1(arrayListX0, -1, -9223372036854775807L, z);
        }
    }

    public final void I0(int i, long j, List list) {
        z1();
        ArrayList arrayListX0 = X0(list);
        z1();
        r1(arrayListX0, i, j, false);
    }

    public final void J(vd7 vd7Var) {
        vd7 vd7VarT0;
        z1();
        cc1 cc1Var = this.j;
        cc1Var.getClass();
        vd7 vd7VarG0 = G0();
        if (this.N) {
            this.O = vd7Var.I;
            vd7VarT0 = T0(vd7Var, this.P.a);
        } else {
            vd7VarT0 = vd7Var;
        }
        if (!vd7VarT0.equals(cc1Var.d())) {
            cc1Var.j(vd7VarT0);
        }
        if (vd7VarG0.equals(vd7Var)) {
            return;
        }
        this.n.f(19, new js(12, vd7Var));
    }

    public final void J0(int i) {
        z1();
    }

    public final boolean K() {
        return true;
    }

    public final void K0() {
        int iE;
        if (y0().p() || g()) {
            z1();
            return;
        }
        if (!e1()) {
            if (S0() && u0()) {
                n1(l0(), -9223372036854775807L, false);
                return;
            } else {
                z1();
                return;
            }
        }
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            iE = -1;
        } else {
            int iL0 = l0();
            z1();
            int i = this.I;
            if (i == 1) {
                i = 0;
            }
            z1();
            iE = kb7VarY0.e(iL0, i, this.J);
        }
        if (iE == -1) {
            z1();
        } else if (iE == l0()) {
            n1(l0(), -9223372036854775807L, true);
        } else {
            n1(iE, -9223372036854775807L, false);
        }
    }

    public final void L(int i) {
        N(i, i + 1);
    }

    public final void L0() {
        z1();
        long jQ0 = Q0() + this.q0;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jQ0 = Math.min(jQ0, duration);
        }
        o1(Math.max(jQ0, 0L));
    }

    public final void M(long j) {
        o1(j);
    }

    public final void M0(TextureView textureView) {
        z1();
        if (textureView == null) {
            W0();
            return;
        }
        m1();
        this.a0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            q40.I("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            t1(null);
            j1(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            t1(surface);
            this.W = surface;
            j1(textureView.getWidth(), textureView.getHeight());
        }
    }

    public final void N(int i, int i2) {
        z1();
        t78.g(i >= 0 && i2 >= i);
        int size = this.q.size();
        int iMin = Math.min(i2, size);
        if (i >= size || i == iMin) {
            return;
        }
        v45 v45VarL1 = l1(this.t0, i, iMin);
        x1(v45VarL1, 0, !v45VarL1.b.a.equals(this.t0.b.a), 4, a1(v45VarL1), -1, false);
    }

    public final void N0() {
        z1();
        long jQ0 = Q0() + (-this.p0);
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jQ0 = Math.min(jQ0, duration);
        }
        o1(Math.max(jQ0, 0L));
    }

    public final void O(SurfaceHolder surfaceHolder) {
        z1();
        if (surfaceHolder == null) {
            W0();
            return;
        }
        m1();
        this.Z = true;
        this.X = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            t1(null);
            j1(0, 0);
        } else {
            t1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            j1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final d64 O0() {
        z1();
        return this.T;
    }

    public final void P(float f) {
        z1();
        float fI = sq7.i(f, 0.0f, 1.0f);
        float f2 = this.f0;
        if (f2 == fI) {
            return;
        }
        if (fI != 0.0f) {
            f2 = fI;
        }
        this.g0 = f2;
        this.f0 = fI;
        this.m.E.a(32, Float.valueOf(fI)).b();
        this.n.f(22, new lx1(fI, 0));
    }

    public final void P0(List list) {
        z1();
        ArrayList arrayListX0 = X0(list);
        z1();
        r1(arrayListX0, -1, -9223372036854775807L, true);
    }

    public final void Q() {
        if (y0().p() || g()) {
            z1();
            return;
        }
        boolean zF1 = f1();
        if (S0() && !Z()) {
            if (zF1) {
                p1();
                return;
            } else {
                z1();
                return;
            }
        }
        if (zF1) {
            long jQ0 = Q0();
            z1();
            if (jQ0 <= this.r0) {
                p1();
                return;
            }
        }
        o1(0L);
    }

    public final long Q0() {
        z1();
        return sq7.c0(a1(this.t0));
    }

    public final u45 R() {
        z1();
        return this.t0.f;
    }

    public final long R0() {
        z1();
        return this.p0;
    }

    public final void S(boolean z) {
        z1();
        w1(1, z);
    }

    public final boolean S0() {
        kb7 kb7VarY0 = y0();
        return !kb7VarY0.p() && kb7VarY0.m(l0(), this.b, 0L).a();
    }

    public final void T(int i) {
        n1(i, -9223372036854775807L, false);
    }

    public final long U() {
        z1();
        return this.q0;
    }

    public final v45 U0(v45 v45Var, int i, ArrayList arrayList) {
        kb7 kb7Var = v45Var.a;
        this.K++;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            ArrayList arrayList3 = this.q;
            if (i2 >= size) {
                this.R = this.R.a(i, arrayList2.size());
                r75 r75Var = new r75(arrayList3, this.R);
                v45 v45VarH1 = h1(v45Var, r75Var, c1(kb7Var, r75Var, b1(v45Var), Z0(v45Var)));
                cp6 cp6Var = this.R;
                p57 p57Var = this.m.E;
                zx1 zx1Var = new zx1(arrayList2, cp6Var, -1, -9223372036854775807L);
                p57Var.getClass();
                o57 o57VarB = p57.b();
                o57VarB.a = p57Var.a.obtainMessage(18, i, 0, zx1Var);
                o57VarB.b();
                return v45VarH1;
            }
            p94 p94Var = new p94((b94) arrayList.get(i2), this.r);
            arrayList2.add(p94Var);
            arrayList3.add(i2 + i, new tx1(p94Var.b, p94Var.a));
            i2++;
        }
    }

    public final long V() {
        z1();
        return Z0(this.t0);
    }

    public final d64 V0() {
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            return this.s0;
        }
        y54 y54Var = kb7VarY0.m(l0(), this.b, 0L).b;
        c64 c64VarA = this.s0.a();
        d64 d64Var = y54Var.d;
        if (d64Var != null) {
            e33 e33Var = d64Var.J;
            byte[] bArr = d64Var.k;
            CharSequence charSequence = d64Var.a;
            if (charSequence != null) {
                c64VarA.a = charSequence;
            }
            CharSequence charSequence2 = d64Var.b;
            if (charSequence2 != null) {
                c64VarA.b = charSequence2;
            }
            CharSequence charSequence3 = d64Var.c;
            if (charSequence3 != null) {
                c64VarA.c = charSequence3;
            }
            CharSequence charSequence4 = d64Var.d;
            if (charSequence4 != null) {
                c64VarA.d = charSequence4;
            }
            CharSequence charSequence5 = d64Var.e;
            if (charSequence5 != null) {
                c64VarA.e = charSequence5;
            }
            CharSequence charSequence6 = d64Var.f;
            if (charSequence6 != null) {
                c64VarA.f = charSequence6;
            }
            CharSequence charSequence7 = d64Var.g;
            if (charSequence7 != null) {
                c64VarA.g = charSequence7;
            }
            Long l = d64Var.h;
            if (l != null) {
                t78.g(l.longValue() >= 0);
                c64VarA.h = l;
            }
            sl5 sl5Var = d64Var.i;
            if (sl5Var != null) {
                c64VarA.i = sl5Var;
            }
            sl5 sl5Var2 = d64Var.j;
            if (sl5Var2 != null) {
                c64VarA.j = sl5Var2;
            }
            Uri uri = d64Var.m;
            if (uri != null || bArr != null) {
                c64VarA.m = uri;
                Integer num = d64Var.l;
                c64VarA.k = bArr == null ? null : (byte[]) bArr.clone();
                c64VarA.l = num;
            }
            Integer num2 = d64Var.n;
            if (num2 != null) {
                c64VarA.n = num2;
            }
            Integer num3 = d64Var.o;
            if (num3 != null) {
                c64VarA.o = num3;
            }
            Integer num4 = d64Var.p;
            if (num4 != null) {
                c64VarA.p = num4;
            }
            Boolean bool = d64Var.q;
            if (bool != null) {
                c64VarA.q = bool;
            }
            Boolean bool2 = d64Var.r;
            if (bool2 != null) {
                c64VarA.r = bool2;
            }
            Integer num5 = d64Var.s;
            if (num5 != null) {
                c64VarA.s = num5;
            }
            Integer num6 = d64Var.t;
            if (num6 != null) {
                c64VarA.s = num6;
            }
            Integer num7 = d64Var.u;
            if (num7 != null) {
                c64VarA.t = num7;
            }
            Integer num8 = d64Var.v;
            if (num8 != null) {
                c64VarA.u = num8;
            }
            Integer num9 = d64Var.w;
            if (num9 != null) {
                c64VarA.v = num9;
            }
            Integer num10 = d64Var.x;
            if (num10 != null) {
                c64VarA.w = num10;
            }
            Integer num11 = d64Var.y;
            if (num11 != null) {
                c64VarA.x = num11;
            }
            CharSequence charSequence8 = d64Var.z;
            if (charSequence8 != null) {
                c64VarA.y = charSequence8;
            }
            CharSequence charSequence9 = d64Var.A;
            if (charSequence9 != null) {
                c64VarA.z = charSequence9;
            }
            CharSequence charSequence10 = d64Var.B;
            if (charSequence10 != null) {
                c64VarA.A = charSequence10;
            }
            Integer num12 = d64Var.C;
            if (num12 != null) {
                c64VarA.B = num12;
            }
            Integer num13 = d64Var.D;
            if (num13 != null) {
                c64VarA.C = num13;
            }
            CharSequence charSequence11 = d64Var.E;
            if (charSequence11 != null) {
                c64VarA.D = charSequence11;
            }
            CharSequence charSequence12 = d64Var.F;
            if (charSequence12 != null) {
                c64VarA.E = charSequence12;
            }
            CharSequence charSequence13 = d64Var.G;
            if (charSequence13 != null) {
                c64VarA.F = charSequence13;
            }
            Integer num14 = d64Var.H;
            if (num14 != null) {
                c64VarA.G = num14;
            }
            Bundle bundle = d64Var.I;
            if (bundle != null) {
                c64VarA.H = bundle;
            }
            if (!e33Var.isEmpty()) {
                c64VarA.I = e33.k(e33Var);
            }
        }
        return new d64(c64VarA);
    }

    public final void W(int i, List list) {
        z1();
        ArrayList arrayListX0 = X0(list);
        z1();
        t78.g(i >= 0);
        int iMin = Math.min(i, this.q.size());
        if (!this.t0.a.p()) {
            x1(U0(this.t0, iMin, arrayListX0), 0, false, 5, -9223372036854775807L, -1, false);
            return;
        }
        boolean z = this.u0 == -1;
        z1();
        r1(arrayListX0, -1, -9223372036854775807L, z);
    }

    public final void W0() {
        z1();
        m1();
        t1(null);
        j1(0, 0);
    }

    public final void X() {
        z1();
        if (this.f0 == 0.0f) {
            float f = this.g0;
            if (f != 0.0f) {
                P(f);
            }
        }
    }

    public final ArrayList X0(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.s.d((y54) list.get(i)));
        }
        return arrayList;
    }

    public final long Y() {
        z1();
        if (!g()) {
            return H0();
        }
        v45 v45Var = this.t0;
        return v45Var.k.equals(v45Var.b) ? sq7.c0(this.t0.q) : getDuration();
    }

    public final k75 Y0(j75 j75Var) {
        int iB1 = b1(this.t0);
        kb7 kb7Var = this.t0.a;
        if (iB1 == -1) {
            iB1 = 0;
        }
        ey1 ey1Var = this.m;
        return new k75(ey1Var, j75Var, kb7Var, iB1, ey1Var.G);
    }

    public final boolean Z() {
        kb7 kb7VarY0 = y0();
        return !kb7VarY0.p() && kb7VarY0.m(l0(), this.b, 0L).g;
    }

    public final long Z0(v45 v45Var) {
        z84 z84Var = v45Var.b;
        long j = v45Var.c;
        kb7 kb7Var = v45Var.a;
        if (!z84Var.b()) {
            return sq7.c0(a1(v45Var));
        }
        Object obj = v45Var.b.a;
        hb7 hb7Var = this.p;
        kb7Var.g(obj, hb7Var);
        if (j == -9223372036854775807L) {
            return sq7.c0(kb7Var.m(b1(v45Var), this.b, 0L).k);
        }
        return sq7.c0(j) + sq7.c0(hb7Var.e);
    }

    public final void a(b55 b55Var) {
        z1();
        if (b55Var == null) {
            b55Var = b55.d;
        }
        if (this.t0.o.equals(b55Var)) {
            return;
        }
        v45 v45VarG = this.t0.g(b55Var);
        this.K++;
        this.m.E.a(4, b55Var).b();
        x1(v45VarG, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void a0() {
        int iE;
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            iE = -1;
        } else {
            int iL0 = l0();
            z1();
            int i = this.I;
            if (i == 1) {
                i = 0;
            }
            z1();
            iE = kb7VarY0.e(iL0, i, this.J);
        }
        if (iE == -1) {
            z1();
        } else if (iE == l0()) {
            n1(l0(), -9223372036854775807L, true);
        } else {
            n1(iE, -9223372036854775807L, false);
        }
    }

    public final long a1(v45 v45Var) {
        if (v45Var.a.p()) {
            return sq7.O(this.v0);
        }
        long jL = v45Var.p ? v45Var.l() : v45Var.s;
        if (v45Var.b.b()) {
            return jL;
        }
        kb7 kb7Var = v45Var.a;
        Object obj = v45Var.b.a;
        hb7 hb7Var = this.p;
        kb7Var.g(obj, hb7Var);
        return jL + hb7Var.e;
    }

    public final void b() {
        z1();
        v45 v45Var = this.t0;
        if (v45Var.e != 1) {
            return;
        }
        v45 v45VarF = v45Var.f(null);
        v45 v45VarG1 = g1(v45VarF, v45VarF.a.p() ? 4 : 2);
        this.K++;
        p57 p57Var = this.m.E;
        p57Var.getClass();
        o57 o57VarB = p57.b();
        o57VarB.a = p57Var.a.obtainMessage(29);
        o57VarB.b();
        x1(v45VarG1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public final int b0() {
        z1();
        return this.t0.e;
    }

    public final int b1(v45 v45Var) {
        return v45Var.a.p() ? this.u0 : v45Var.a.g(v45Var.b.a, this.p).c;
    }

    public final void c(float f) {
        a(new b55(f, e().b));
    }

    public final void c0(int i) {
        z1();
    }

    public final Pair c1(kb7 kb7Var, r75 r75Var, int i, long j) {
        if (kb7Var.p() || r75Var.p()) {
            boolean z = !kb7Var.p() && r75Var.p();
            return i1(r75Var, z ? -1 : i, z ? -9223372036854775807L : j);
        }
        Pair pairI = kb7Var.i(this.b, this.p, i, sq7.O(j));
        Object obj = pairI.first;
        if (r75Var.b(obj) != -1) {
            return pairI;
        }
        int iT = ey1.T(this.b, this.p, this.I, this.J, obj, kb7Var, r75Var);
        if (iT == -1) {
            return i1(r75Var, -1, -9223372036854775807L);
        }
        jb7 jb7Var = this.b;
        r75Var.m(iT, jb7Var, 0L);
        return i1(r75Var, iT, sq7.c0(jb7Var.k));
    }

    public final boolean d() {
        z1();
        return this.t0.g;
    }

    public final zd7 d0() {
        z1();
        return (zd7) this.t0.i.B;
    }

    public final b55 e() {
        z1();
        return this.t0.o;
    }

    public final d64 e0() {
        z1();
        return this.U;
    }

    public final boolean e1() {
        int iE;
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            iE = -1;
        } else {
            int iL0 = l0();
            z1();
            int i = this.I;
            if (i == 1) {
                i = 0;
            }
            z1();
            iE = kb7VarY0.e(iL0, i, this.J);
        }
        return iE != -1;
    }

    public final int f() {
        z1();
        return 0;
    }

    public final boolean f0() {
        return b0() == 3 && m() && v0() == 0;
    }

    public final boolean f1() {
        int iK;
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            iK = -1;
        } else {
            int iL0 = l0();
            z1();
            int i = this.I;
            if (i == 1) {
                i = 0;
            }
            z1();
            iK = kb7VarY0.k(iL0, i, this.J);
        }
        return iK != -1;
    }

    public final boolean g() {
        z1();
        return this.t0.b.b();
    }

    public final my0 g0() {
        z1();
        return this.i0;
    }

    public final long getDuration() {
        z1();
        if (!g()) {
            return t();
        }
        v45 v45Var = this.t0;
        z84 z84Var = v45Var.b;
        kb7 kb7Var = v45Var.a;
        Object obj = z84Var.a;
        hb7 hb7Var = this.p;
        kb7Var.g(obj, hb7Var);
        return sq7.c0(hb7Var.a(z84Var.b, z84Var.c));
    }

    public final long h() {
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            return -9223372036854775807L;
        }
        int iL0 = l0();
        jb7 jb7Var = this.b;
        if (kb7VarY0.m(iL0, jb7Var, 0L).e == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (sq7.A(jb7Var.f) - jb7Var.e) - V();
    }

    public final void h0(yn ynVar, boolean z) {
        z1();
        if (this.m0) {
            return;
        }
        boolean zEquals = Objects.equals(this.e0, ynVar);
        pt3 pt3Var = this.n;
        if (!zEquals) {
            this.e0 = ynVar;
            q1(1, 3, ynVar);
            pt3Var.c(20, new js(13, ynVar));
        }
        yn ynVar2 = this.e0;
        p57 p57Var = this.m.E;
        p57Var.getClass();
        o57 o57VarB = p57.b();
        o57VarB.a = p57Var.a.obtainMessage(31, z ? 1 : 0, 0, ynVar2);
        o57VarB.b();
        pt3Var.b();
    }

    public final v45 h1(v45 v45Var, kb7 kb7Var, Pair pair) {
        List list;
        t78.g(kb7Var.p() || pair != null);
        kb7 kb7Var2 = v45Var.a;
        long jZ0 = Z0(v45Var);
        v45 v45VarJ = v45Var.j(kb7Var);
        if (kb7Var.p()) {
            z84 z84Var = v45.u;
            long jO = sq7.O(this.v0);
            v45 v45VarC = v45VarJ.d(z84Var, jO, jO, jO, 0L, nd7.d, this.c, g06.B).c(z84Var);
            v45VarC.q = v45VarC.s;
            return v45VarC;
        }
        Object obj = v45VarJ.b.a;
        String str = sq7.a;
        boolean zEquals = obj.equals(pair.first);
        z84 z84Var2 = !zEquals ? new z84(pair.first) : v45VarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jO2 = sq7.O(jZ0);
        if (!kb7Var2.p()) {
            jO2 -= kb7Var2.g(obj, this.p).e;
            if (zEquals && jO2 - jLongValue == 1 && jO2 == kb7Var2.g(obj, this.p).d) {
                jO2--;
            }
        }
        if (!zEquals || jLongValue < jO2) {
            z84 z84Var3 = z84Var2;
            t78.s(!z84Var3.b());
            nd7 nd7Var = !zEquals ? nd7.d : v45VarJ.h;
            wd7 wd7Var = !zEquals ? this.c : v45VarJ.i;
            if (zEquals) {
                list = v45VarJ.j;
            } else {
                c33 c33Var = e33.y;
                list = g06.B;
            }
            v45 v45VarC2 = v45VarJ.d(z84Var3, jLongValue, jLongValue, jLongValue, 0L, nd7Var, wd7Var, list).c(z84Var3);
            v45VarC2.q = jLongValue;
            return v45VarC2;
        }
        if (jLongValue != jO2) {
            z84 z84Var4 = z84Var2;
            t78.s(!z84Var4.b());
            long jMax = Math.max(0L, v45VarJ.r - (jLongValue - jO2));
            long j = v45VarJ.q;
            if (v45VarJ.k.equals(v45VarJ.b)) {
                j = jLongValue + jMax;
            }
            v45 v45VarD = v45VarJ.d(z84Var4, jLongValue, jLongValue, jLongValue, jMax, v45VarJ.h, v45VarJ.i, v45VarJ.j);
            v45VarD.q = j;
            return v45VarD;
        }
        int iB = kb7Var.b(v45VarJ.k.a);
        if (iB != -1 && kb7Var.f(iB, this.p, false).c == kb7Var.g(z84Var2.a, this.p).c) {
            return v45VarJ;
        }
        kb7Var.g(z84Var2.a, this.p);
        boolean zB = z84Var2.b();
        hb7 hb7Var = this.p;
        long jA = zB ? hb7Var.a(z84Var2.b, z84Var2.c) : hb7Var.d;
        z84 z84Var5 = z84Var2;
        v45 v45VarC3 = v45VarJ.d(z84Var5, v45VarJ.s, v45VarJ.s, v45VarJ.d, jA - v45VarJ.s, v45VarJ.h, v45VarJ.i, v45VarJ.j).c(z84Var5);
        v45VarC3.q = jA;
        return v45VarC3;
    }

    public final long i() {
        z1();
        return sq7.c0(this.t0.r);
    }

    public final void i0(d64 d64Var) {
        z1();
        d64Var.getClass();
        if (d64Var.equals(this.U)) {
            return;
        }
        this.U = d64Var;
        this.n.f(15, new ox1(this, 3));
    }

    public final Pair i1(kb7 kb7Var, int i, long j) {
        if (kb7Var.p()) {
            this.u0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.v0 = j;
            return null;
        }
        if (i == -1 || i >= kb7Var.o()) {
            i = kb7Var.a(this.J);
            j = sq7.c0(kb7Var.m(i, this.b, 0L).k);
        }
        return kb7Var.i(this.b, this.p, i, sq7.O(j));
    }

    public final boolean isScrubbingModeEnabled() {
        z1();
        return this.N;
    }

    public final void j(int i, long j) {
        n1(i, j, false);
    }

    public final void j0() {
        S(true);
    }

    public final void j1(int i, int i2) {
        zq6 zq6Var = this.d0;
        if (i == zq6Var.a && i2 == zq6Var.b) {
            return;
        }
        this.d0 = new zq6(i, i2);
        this.n.f(24, new mx1(i, i2, 0));
        q1(2, 14, new zq6(i, i2));
    }

    public final m55 k() {
        z1();
        return this.S;
    }

    public final int k0() {
        z1();
        if (g()) {
            return this.t0.b.b;
        }
        return -1;
    }

    public final void k1() {
        String str;
        boolean zB;
        Context context;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.9.1] [");
        sb.append(sq7.a);
        sb.append("] [");
        HashSet hashSet = z54.a;
        synchronized (z54.class) {
            str = z54.b;
        }
        sb.append(str);
        sb.append("]");
        q40.u("ExoPlayerImpl", sb.toString());
        z1();
        this.z.z(false);
        this.A.h(false);
        this.B.p(false);
        n21 n21Var = this.F;
        if (n21Var != null && Build.VERSION.SDK_INT >= 34 && (context = (Context) ((WeakReference) n21Var.x).get()) != null) {
            is.k(context, (ux1) n21Var.y);
        }
        aq1 aq1Var = this.E;
        ((p57) aq1Var.f).a.removeCallbacksAndMessages(null);
        ((wx1) aq1Var.a).p0((x17) aq1Var.b);
        ey1 ey1Var = this.m;
        if (ey1Var.h0 || !ey1Var.G.getThread().isAlive()) {
            zB = true;
        } else {
            ey1Var.h0 = true;
            fp0 fp0Var = new fp0(ey1Var.N);
            ey1Var.E.a(7, fp0Var).b();
            zB = fp0Var.b(ey1Var.S);
        }
        if (!zB) {
            this.n.f(10, new x61(23));
        }
        this.n.d();
        this.k.a.removeCallbacksAndMessages(null);
        h71 h71Var = this.v;
        y61 y61Var = this.t;
        CopyOnWriteArrayList<nw> copyOnWriteArrayList = (CopyOnWriteArrayList) h71Var.c.y;
        for (nw nwVar : copyOnWriteArrayList) {
            if (nwVar.b == y61Var) {
                nwVar.c = true;
                copyOnWriteArrayList.remove(nwVar);
            }
        }
        v45 v45Var = this.t0;
        if (v45Var.p) {
            this.t0 = v45Var.a();
        }
        v45 v45VarG1 = g1(this.t0, 1);
        this.t0 = v45VarG1;
        v45 v45VarC = v45VarG1.c(v45VarG1.b);
        this.t0 = v45VarC;
        v45VarC.q = v45VarC.s;
        this.t0.r = 0L;
        y61 y61Var2 = this.t;
        p57 p57Var = y61Var2.E;
        p57Var.getClass();
        p57Var.c(new ta(14, y61Var2));
        m1();
        Surface surface = this.W;
        if (surface != null) {
            surface.release();
            this.W = null;
        }
        this.i0 = my0.d;
        this.m0 = true;
    }

    public final void l(y54 y54Var, long j) {
        I0(0, j, e33.o(y54Var));
    }

    public final int l0() {
        z1();
        int iB1 = b1(this.t0);
        if (iB1 == -1) {
            return 0;
        }
        return iB1;
    }

    public final v45 l1(v45 v45Var, int i, int i2) {
        ArrayList arrayList;
        int iB1 = b1(v45Var);
        long jZ0 = Z0(v45Var);
        kb7 kb7Var = v45Var.a;
        this.K++;
        int i3 = i2 - 1;
        while (true) {
            arrayList = this.q;
            if (i3 < i) {
                break;
            }
            arrayList.remove(i3);
            i3--;
        }
        cp6 cp6Var = this.R;
        int i4 = i2 - i;
        int[] iArr = cp6Var.b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 < i || i7 >= i2) {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            } else {
                i5++;
            }
        }
        this.R = new cp6(iArr2, new Random(cp6Var.a.nextLong()));
        r75 r75Var = new r75(arrayList, this.R);
        v45 v45VarH1 = h1(v45Var, r75Var, c1(kb7Var, r75Var, iB1, jZ0));
        int i9 = v45VarH1.e;
        if (i9 != 1 && i9 != 4 && iB1 >= i && iB1 < i2) {
            if (ey1.T(this.b, this.p, this.I, this.J, v45Var.b.a, kb7Var, r75Var) == -1) {
                v45VarH1 = g1(v45VarH1, 4);
            }
        }
        cp6 cp6Var2 = this.R;
        p57 p57Var = this.m.E;
        p57Var.getClass();
        o57 o57VarB = p57.b();
        o57VarB.a = p57Var.a.obtainMessage(20, i, i2, cp6Var2);
        o57VarB.b();
        return v45VarH1;
    }

    public final boolean m() {
        z1();
        return this.t0.l;
    }

    public final boolean m0(int i) {
        z1();
        return this.S.a(i);
    }

    public final void m1() {
        ou6 ou6Var = this.Y;
        rx1 rx1Var = this.x;
        if (ou6Var != null) {
            k75 k75VarY0 = Y0(this.y);
            t78.s(!k75VarY0.f);
            k75VarY0.c = 10000;
            t78.s(!k75VarY0.f);
            k75VarY0.d = null;
            k75VarY0.b();
            this.Y.x.remove(rx1Var);
            this.Y = null;
        }
        TextureView textureView = this.a0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != rx1Var) {
                q40.I("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.a0.setSurfaceTextureListener(null);
            }
            this.a0 = null;
        }
        SurfaceHolder surfaceHolder = this.X;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(rx1Var);
            this.X = null;
        }
    }

    public final void n() {
        N(0, Integer.MAX_VALUE);
    }

    public final void n0(int i) {
        z1();
        if (this.I != i) {
            this.I = i;
            p57 p57Var = this.m.E;
            p57Var.getClass();
            o57 o57VarB = p57.b();
            o57VarB.a = p57Var.a.obtainMessage(11, i, 0);
            o57VarB.b();
            t61 t61Var = new t61(i, 1);
            pt3 pt3Var = this.n;
            pt3Var.c(8, t61Var);
            v1();
            pt3Var.b();
        }
    }

    public final void n1(int i, long j, boolean z) {
        z1();
        if (i == -1) {
            return;
        }
        t78.g(i >= 0);
        kb7 kb7Var = this.t0.a;
        if (kb7Var.p() || i < kb7Var.o()) {
            y61 y61Var = this.t;
            if (!y61Var.F) {
                y9 y9VarR = y61Var.R();
                y61Var.F = true;
                y61Var.W(y9VarR, -1, new q80(29));
            }
            this.K++;
            if (g()) {
                q40.I("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                by1 by1Var = new by1(this.t0);
                by1Var.e(1);
                wx1 wx1Var = this.l.y;
                wx1Var.k.c(new e(wx1Var, 25, by1Var));
                return;
            }
            v45 v45VarH = this.t0;
            int i2 = v45VarH.e;
            if (i2 == 3 || (i2 == 4 && !kb7Var.p())) {
                v45VarH = this.t0.h(2);
            }
            int iL0 = l0();
            v45 v45VarH1 = h1(v45VarH, kb7Var, i1(kb7Var, i, j));
            this.m.E.a(3, new dy1(kb7Var, i, sq7.O(j))).b();
            x1(v45VarH1, 0, true, 1, a1(v45VarH1), iL0, z);
        }
    }

    public final y54 o() {
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            return null;
        }
        return kb7VarY0.m(l0(), this.b, 0L).b;
    }

    public final void o0(boolean z) {
        z1();
    }

    public final void o1(long j) {
        n1(l0(), j, false);
    }

    public final void p(boolean z) {
        z1();
        if (this.J != z) {
            this.J = z;
            p57 p57Var = this.m.E;
            p57Var.getClass();
            o57 o57VarB = p57.b();
            o57VarB.a = p57Var.a.obtainMessage(12, z ? 1 : 0, 0);
            o57VarB.b();
            px1 px1Var = new px1(0, z);
            pt3 pt3Var = this.n;
            pt3Var.c(9, px1Var);
            v1();
            pt3Var.b();
        }
    }

    public final void p0(o55 o55Var) {
        z1();
        o55Var.getClass();
        this.n.e(o55Var);
    }

    public final void p1() {
        int iK;
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            iK = -1;
        } else {
            int iL0 = l0();
            z1();
            int i = this.I;
            if (i == 1) {
                i = 0;
            }
            z1();
            iK = kb7VarY0.k(iL0, i, this.J);
        }
        if (iK == -1) {
            z1();
        } else if (iK == l0()) {
            n1(l0(), -9223372036854775807L, true);
        } else {
            n1(iK, -9223372036854775807L, false);
        }
    }

    public final void pause() {
        S(false);
    }

    public final int q() {
        if (!m0(16)) {
            return 0;
        }
        long jY = Y();
        long duration = getDuration();
        if (jY == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        String str = sq7.a;
        long jP = pb6.P(jY, 100L);
        return sq7.j(ml6.K((jP == Long.MAX_VALUE || jP == Long.MIN_VALUE) ? jY / (duration / 100) : jP / duration), 0, 100);
    }

    public final void q0(y54 y54Var) {
        P0(e33.o(y54Var));
    }

    public final void q1(int i, int i2, Object obj) {
        for (py pyVar : this.h) {
            if (i == -1 || pyVar.y == i) {
                k75 k75VarY0 = Y0(pyVar);
                t78.s(!k75VarY0.f);
                k75VarY0.c = i2;
                t78.s(!k75VarY0.f);
                k75VarY0.d = obj;
                k75VarY0.b();
            }
        }
        for (py pyVar2 : this.i) {
            if (pyVar2 != null && (i == -1 || pyVar2.y == i)) {
                k75 k75VarY1 = Y0(pyVar2);
                t78.s(!k75VarY1.f);
                k75VarY1.c = i2;
                t78.s(!k75VarY1.f);
                k75VarY1.d = obj;
                k75VarY1.b();
            }
        }
    }

    public final long r() {
        z1();
        return this.r0;
    }

    public final void r0(SurfaceView surfaceView) {
        z1();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        z1();
        if (holder == null || holder != this.X) {
            return;
        }
        W0();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:22:0x00a6 */
    /* JADX WARN: Code duplicated, block: B:24:0x00ad */
    /* JADX WARN: Code duplicated, block: B:25:0x00af */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:35:0x00ee */
    public final void r1(List list, int i, long j, boolean z) {
        long j2;
        int i2;
        int i3;
        v45 v45VarG1;
        boolean z2;
        int iA = i;
        int iB1 = b1(this.t0);
        long jQ0 = Q0();
        this.K++;
        ArrayList arrayList = this.q;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            p94 p94Var = new p94((b94) list.get(i4), this.r);
            arrayList2.add(p94Var);
            arrayList.add(i4, new tx1(p94Var.b, p94Var.a));
        }
        cp6 cp6Var = this.R;
        int size = arrayList2.size();
        cp6Var.getClass();
        this.R = new cp6(new Random(cp6Var.a.nextLong())).a(0, size);
        r75 r75Var = new r75(arrayList, this.R);
        boolean zP = r75Var.p();
        int i5 = r75Var.g;
        if (!zP && iA >= i5) {
            throw new az2();
        }
        if (!z) {
            if (iA == -1) {
                i2 = iB1;
                j2 = jQ0;
            } else {
                j2 = j;
            }
            v45 v45VarH1 = h1(this.t0, r75Var, i1(r75Var, i2, j2));
            i3 = v45VarH1.e;
            if (i3 == 1) {
                i3 = 1;
            } else if (!r75Var.p()) {
                i3 = 4;
            } else if (i2 != -1) {
                if (i2 >= i5) {
                    i3 = 4;
                } else {
                    i3 = 2;
                }
            }
            v45VarG1 = g1(v45VarH1, i3);
            this.m.E.a(17, new zx1(arrayList2, this.R, i2, sq7.O(j2))).b();
            if (!this.t0.b.a.equals(v45VarG1.b.a) || this.t0.a.p()) {
                z2 = false;
            } else {
                z2 = true;
            }
            x1(v45VarG1, 0, z2, 4, a1(v45VarG1), -1, false);
        }
        iA = r75Var.a(this.J);
        j2 = -9223372036854775807L;
        i2 = iA;
        v45 v45VarH2 = h1(this.t0, r75Var, i1(r75Var, i2, j2));
        i3 = v45VarH2.e;
        if (i3 == 1) {
            i3 = 1;
        } else if (!r75Var.p()) {
            i3 = 4;
        } else if (i2 != -1) {
            if (i2 >= i5) {
                i3 = 4;
            } else {
                i3 = 2;
            }
        }
        v45VarG1 = g1(v45VarH2, i3);
        this.m.E.a(17, new zx1(arrayList2, this.R, i2, sq7.O(j2))).b();
        if (this.t0.b.a.equals(v45VarG1.b.a)) {
            z2 = false;
        } else {
            z2 = false;
        }
        x1(v45VarG1, 0, z2, 4, a1(v45VarG1), -1, false);
    }

    public final void s(o55 o55Var) {
        o55Var.getClass();
        this.n.a(o55Var);
    }

    public final void s0(int i, int i2) {
        if (i != i2) {
            t0(i, i + 1, i2);
        }
    }

    public final void s1(SurfaceHolder surfaceHolder) {
        this.Z = false;
        this.X = surfaceHolder;
        surfaceHolder.addCallback(this.x);
        Surface surface = this.X.getSurface();
        if (surface == null || !surface.isValid()) {
            j1(0, 0);
        } else {
            Rect surfaceFrame = this.X.getSurfaceFrame();
            j1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void setImageOutput(ImageOutput imageOutput) {
        z1();
        q1(4, 15, imageOutput);
    }

    public final void setScrubbingModeEnabled(boolean z) {
        vd7 vd7VarT0;
        z1();
        if (z == this.N) {
            return;
        }
        this.N = z;
        if (!this.P.a.isEmpty()) {
            cc1 cc1Var = this.j;
            cc1Var.getClass();
            wb1 wb1VarD = cc1Var.d();
            if (z) {
                this.O = wb1VarD.I;
                vd7VarT0 = T0(wb1VarD, this.P.a);
            } else {
                wb1VarD.getClass();
                vb1 vb1Var = new vb1(wb1VarD);
                vb1Var.n(this.O);
                wb1 wb1Var = new wb1(vb1Var);
                this.O = null;
                vd7VarT0 = wb1Var;
            }
            if (!vd7VarT0.equals(wb1VarD)) {
                cc1Var.j(vd7VarT0);
            }
        }
        this.m.E.a(36, Boolean.valueOf(z)).b();
        v45 v45Var = this.t0;
        w1(v45Var.m, v45Var.l);
    }

    public final void stop() {
        z1();
        u1(null);
        this.i0 = new my0(this.t0.s, g06.B);
    }

    public final long t() {
        kb7 kb7VarY0 = y0();
        if (kb7VarY0.p()) {
            return -9223372036854775807L;
        }
        return sq7.c0(kb7VarY0.m(l0(), this.b, 0L).l);
    }

    public final void t0(int i, int i2, int i3) {
        z1();
        t78.g(i >= 0 && i <= i2 && i3 >= 0);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        int iMin = Math.min(i2, size);
        int iMin2 = Math.min(i3, size - (iMin - i));
        if (i >= size || i == iMin || i == iMin2) {
            return;
        }
        kb7 kb7VarY0 = y0();
        this.K++;
        sq7.N(arrayList, i, iMin, iMin2);
        cp6 cp6Var = this.R;
        cp6Var.getClass();
        this.R = cp6Var;
        r75 r75Var = new r75(arrayList, this.R);
        v45 v45Var = this.t0;
        v45 v45VarH1 = h1(v45Var, r75Var, c1(kb7VarY0, r75Var, b1(v45Var), Z0(this.t0)));
        cp6 cp6Var2 = this.R;
        ey1 ey1Var = this.m;
        ey1Var.getClass();
        ey1Var.E.a(19, new ay1(i, iMin, iMin2, cp6Var2)).b();
        x1(v45VarH1, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void t1(Object obj) {
        Object obj2 = this.V;
        boolean zB = true;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        long j = z ? this.C : -9223372036854775807L;
        ey1 ey1Var = this.m;
        if (!ey1Var.h0 && ey1Var.G.getThread().isAlive()) {
            fp0 fp0Var = new fp0(ey1Var.N);
            ey1Var.E.a(30, new Pair(obj, fp0Var)).b();
            if (j != -9223372036854775807L) {
                zB = fp0Var.b(j);
            }
        }
        if (z) {
            Object obj3 = this.V;
            Surface surface = this.W;
            if (obj3 == surface) {
                surface.release();
                this.W = null;
            }
        }
        this.V = obj;
        if (zB) {
            return;
        }
        u1(new fx1(2, new hy1("Detaching surface timed out."), 1003));
    }

    public final int u() {
        z1();
        if (!this.t0.a.p()) {
            v45 v45Var = this.t0;
            return v45Var.a.b(v45Var.b.a);
        }
        int i = this.u0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public final boolean u0() {
        kb7 kb7VarY0 = y0();
        return !kb7VarY0.p() && kb7VarY0.m(l0(), this.b, 0L).h;
    }

    public final void u1(fx1 fx1Var) {
        v45 v45Var = this.t0;
        v45 v45VarC = v45Var.c(v45Var.b);
        v45VarC.q = v45VarC.s;
        v45VarC.r = 0L;
        v45 v45VarG1 = g1(v45VarC, 1);
        if (fx1Var != null) {
            v45VarG1 = v45VarG1.f(fx1Var);
        }
        v45 v45Var2 = v45VarG1;
        this.K++;
        p57 p57Var = this.m.E;
        p57Var.getClass();
        o57 o57VarB = p57.b();
        o57VarB.a = p57Var.a.obtainMessage(6);
        o57VarB.b();
        x1(v45Var2, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void v(TextureView textureView) {
        z1();
        if (textureView == null || textureView != this.a0) {
            return;
        }
        W0();
    }

    public final int v0() {
        z1();
        return this.t0.n;
    }

    public final void v1() {
        m55 m55Var = this.S;
        String str = sq7.a;
        wx1 wx1Var = this.g;
        boolean zG = wx1Var.g();
        boolean Z = wx1Var.Z();
        boolean zF1 = wx1Var.f1();
        boolean zE1 = wx1Var.e1();
        boolean zS0 = wx1Var.S0();
        boolean zU0 = wx1Var.u0();
        boolean zP = wx1Var.y0().p();
        pm4 pm4Var = new pm4(1);
        b40 b40Var = (b40) pm4Var.y;
        b40Var.c(this.d.a);
        boolean z = !zG;
        pm4Var.k(4, z);
        pm4Var.k(5, Z && !zG);
        pm4Var.k(6, zF1 && !zG);
        pm4Var.k(7, !zP && (zF1 || !zS0 || Z) && !zG);
        pm4Var.k(8, zE1 && !zG);
        pm4Var.k(9, !zP && (zE1 || (zS0 && zU0)) && !zG);
        pm4Var.k(10, z);
        pm4Var.k(11, Z && !zG);
        pm4Var.k(12, Z && !zG);
        m55 m55Var2 = new m55(b40Var.g());
        this.S = m55Var2;
        if (m55Var2.equals(m55Var)) {
            return;
        }
        this.n.c(13, new ox1(this, 2));
    }

    public final nv7 w() {
        z1();
        return this.o0;
    }

    public final void w0(List list) {
        W(Integer.MAX_VALUE, list);
    }

    public final void w1(int i, boolean z) {
        int i2;
        if (this.N) {
            i2 = 4;
        } else {
            i2 = (this.t0.n != 1 || z) ? 0 : 1;
        }
        v45 v45VarA = this.t0;
        if (v45VarA.l == z && v45VarA.n == i2 && v45VarA.m == i) {
            return;
        }
        this.K++;
        if (v45VarA.p) {
            v45VarA = v45VarA.a();
        }
        v45 v45VarE = v45VarA.e(i, i2, z);
        int i3 = i | (i2 << 4);
        p57 p57Var = this.m.E;
        p57Var.getClass();
        o57 o57VarB = p57.b();
        o57VarB.a = p57Var.a.obtainMessage(1, z ? 1 : 0, i3);
        o57VarB.b();
        x1(v45VarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void x() {
        p1();
    }

    public final int x0() {
        z1();
        return this.I;
    }

    public final void x1(v45 v45Var, int i, boolean z, int i2, long j, int i3, boolean z2) {
        Pair pair;
        int i4;
        y54 y54Var;
        int i5;
        int i6;
        Object obj;
        y54 y54Var2;
        Object obj2;
        long j2;
        long j3;
        long jD1;
        long jD2;
        Object obj3;
        y54 y54Var3;
        Object obj4;
        v45 v45Var2 = this.t0;
        this.t0 = v45Var;
        boolean zEquals = v45Var2.a.equals(v45Var.a);
        jb7 jb7Var = this.b;
        hb7 hb7Var = this.p;
        kb7 kb7Var = v45Var2.a;
        z84 z84Var = v45Var2.b;
        kb7 kb7Var2 = v45Var.a;
        z84 z84Var2 = v45Var.b;
        if (kb7Var2.p() && kb7Var.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (kb7Var2.p() != kb7Var.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (!kb7Var.m(kb7Var.g(z84Var.a, hb7Var).c, jb7Var, 0L).a.equals(kb7Var2.m(kb7Var2.g(z84Var2.a, hb7Var).c, jb7Var, 0L).a)) {
            if (z && i2 == 0) {
                i4 = 1;
            } else if (z && i2 == 1) {
                i4 = 2;
            } else {
                if (zEquals) {
                    a2.f();
                    return;
                }
                i4 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i4));
        } else if (z && i2 == 0 && z84Var.d < z84Var2.d) {
            pair = new Pair(Boolean.TRUE, 0);
        } else {
            pair = (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            y54Var = v45Var.a.p() ? null : v45Var.a.m(v45Var.a.g(v45Var.b.a, this.p).c, this.b, 0L).b;
            this.s0 = d64.K;
        } else {
            y54Var = null;
        }
        if (zBooleanValue || !v45Var2.j.equals(v45Var.j)) {
            c64 c64VarA = this.s0.a();
            List list = v45Var.j;
            for (int i7 = 0; i7 < list.size(); i7++) {
                jd4 jd4Var = (jd4) list.get(i7);
                int i8 = 0;
                while (true) {
                    fd4[] fd4VarArr = jd4Var.a;
                    if (i8 < fd4VarArr.length) {
                        fd4VarArr[i8].b(c64VarA);
                        i8++;
                    }
                }
            }
            this.s0 = new d64(c64VarA);
        }
        d64 d64VarV0 = V0();
        boolean zEquals2 = d64VarV0.equals(this.T);
        this.T = d64VarV0;
        boolean z3 = v45Var2.l != v45Var.l;
        boolean z4 = v45Var2.e != v45Var.e;
        if (z4 || z3) {
            y1();
        }
        boolean z5 = v45Var2.g != v45Var.g;
        if (!zEquals) {
            this.n.c(0, new nx1(i, 0, v45Var));
        }
        if (z) {
            hb7 hb7Var2 = new hb7();
            if (v45Var2.a.p()) {
                i5 = i3;
                i6 = i5;
                obj = null;
                y54Var2 = null;
                obj2 = null;
            } else {
                Object obj5 = v45Var2.b.a;
                v45Var2.a.g(obj5, hb7Var2);
                int i9 = hb7Var2.c;
                int iB = v45Var2.a.b(obj5);
                obj = v45Var2.a.m(i9, this.b, 0L).a;
                y54Var2 = this.b.b;
                obj2 = obj5;
                i5 = i9;
                i6 = iB;
            }
            z84 z84Var3 = v45Var2.b;
            if (i2 == 0) {
                boolean zB = z84Var3.b();
                z84 z84Var4 = v45Var2.b;
                if (zB) {
                    jD1 = hb7Var2.a(z84Var4.b, z84Var4.c);
                    jD2 = d1(v45Var2);
                } else {
                    if (z84Var4.e != -1) {
                        jD1 = d1(this.t0);
                    } else {
                        j2 = hb7Var2.e;
                        j3 = hb7Var2.d;
                        jD1 = j2 + j3;
                    }
                    jD2 = jD1;
                }
            } else if (z84Var3.b()) {
                jD1 = v45Var2.s;
                jD2 = d1(v45Var2);
            } else {
                j2 = hb7Var2.e;
                j3 = v45Var2.s;
                jD1 = j2 + j3;
                jD2 = jD1;
            }
            long jC0 = sq7.c0(jD1);
            long jC1 = sq7.c0(jD2);
            z84 z84Var5 = v45Var2.b;
            p55 p55Var = new p55(obj, i5, y54Var2, obj2, i6, jC0, jC1, z84Var5.b, z84Var5.c);
            jb7 jb7Var2 = this.b;
            int iL0 = l0();
            int iU = u();
            if (this.t0.a.p()) {
                obj3 = null;
                y54Var3 = null;
                obj4 = null;
            } else {
                v45 v45Var3 = this.t0;
                Object obj6 = v45Var3.b.a;
                v45Var3.a.g(obj6, this.p);
                iU = this.t0.a.b(obj6);
                Object obj7 = this.t0.a.m(iL0, jb7Var2, 0L).a;
                y54Var3 = jb7Var2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i10 = iU;
            long jC2 = sq7.c0(j);
            long jC3 = this.t0.b.b() ? sq7.c0(d1(this.t0)) : jC2;
            z84 z84Var6 = this.t0.b;
            this.n.c(11, new w51(i2, p55Var, new p55(obj3, iL0, y54Var3, obj4, i10, jC2, jC3, z84Var6.b, z84Var6.c)));
        } else {
            zBooleanValue = zBooleanValue;
            zEquals2 = zEquals2;
            z4 = z4;
        }
        if (zBooleanValue) {
            this.n.c(1, new nx1(iIntValue, 1, y54Var));
        }
        if (v45Var2.f != v45Var.f) {
            this.n.c(10, new jx1(v45Var, 8));
            if (v45Var.f != null) {
                this.n.c(10, new jx1(v45Var, 9));
            }
        }
        wd7 wd7Var = v45Var2.i;
        wd7 wd7Var2 = v45Var.i;
        if (wd7Var != wd7Var2) {
            cc1 cc1Var = this.j;
            Object obj8 = wd7Var2.C;
            cc1Var.getClass();
            this.n.c(2, new jx1(v45Var, 0));
        }
        if (!zEquals2) {
            this.n.c(14, new kx1(this.T));
        }
        if (z5) {
            this.n.c(3, new jx1(v45Var, 1));
        }
        if (z4 || z3) {
            this.n.c(-1, new jx1(v45Var, 2));
        }
        if (z4) {
            this.n.c(4, new jx1(v45Var, 3));
        }
        if (z3 || v45Var2.m != v45Var.m) {
            this.n.c(5, new jx1(v45Var, 4));
        }
        if (v45Var2.n != v45Var.n) {
            this.n.c(6, new jx1(v45Var, 5));
        }
        if (v45Var2.m() != v45Var.m()) {
            this.n.c(7, new jx1(v45Var, 6));
        }
        if (!v45Var2.o.equals(v45Var.o)) {
            this.n.c(12, new jx1(v45Var, 7));
        }
        v1();
        this.n.b();
        if (v45Var2.p != v45Var.p) {
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((rx1) it.next()).x.y1();
            }
        }
    }

    public final float y() {
        z1();
        return this.f0;
    }

    public final kb7 y0() {
        z1();
        return this.t0.a;
    }

    public final void y1() {
        int iB0 = b0();
        f21 f21Var = this.B;
        ip6 ip6Var = this.A;
        boolean z = false;
        if (iB0 != 1) {
            if (iB0 == 2 || iB0 == 3) {
                z1();
                boolean z2 = this.t0.p;
                if (m() && !z2) {
                    z = true;
                }
                ip6Var.h(z);
                f21Var.p(m());
                return;
            }
            if (iB0 != 4) {
                a2.f();
                return;
            }
        }
        ip6Var.h(false);
        f21Var.p(false);
    }

    public final void z() {
        n1(l0(), -9223372036854775807L, false);
    }

    public final boolean z0() {
        z1();
        return false;
    }

    public final void z1() {
        this.e.a();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.u;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = sq7.a;
            Locale locale = Locale.US;
            String strK = dr0.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.j0) {
                a66.m(strK);
            } else {
                q40.J("ExoPlayerImpl", strK, this.k0 ? null : new IllegalStateException());
                this.k0 = true;
            }
        }
    }
}
