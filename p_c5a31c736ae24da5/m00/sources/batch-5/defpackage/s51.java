package defpackage;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.function.Supplier;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s51 implements j21, Runnable, Comparable, p12 {
    public static final dy4 f0 = dy4.b("glide_thread_priority_override");
    public final ep2 A;
    public final c95 B;
    public wn2 E;
    public rk3 F;
    public ib5 G;
    public ms1 H;
    public int I;
    public int J;
    public qi1 K;
    public hy4 L;
    public ls1 M;
    public int N;
    public long O;
    public boolean P;
    public Object Q;
    public jm4 R;
    public Supplier S;
    public Thread T;
    public rk3 U;
    public rk3 V;
    public Object W;
    public u21 X;
    public i21 Y;
    public volatile k21 Z;
    public volatile boolean a0;
    public volatile boolean b0;
    public boolean c0;
    public int d0;
    public int e0;
    public final r51 x = new r51();
    public final ArrayList y = new ArrayList();
    public final yz6 z = new yz6();
    public final n21 C = new n21();
    public final cq D = new cq();

    public s51(ep2 ep2Var, t58 t58Var) {
        this.A = ep2Var;
        this.B = t58Var;
    }

    public final void a(rk3 rk3Var, Exception exc, i21 i21Var, u21 u21Var) {
        i21Var.c();
        yn2 yn2Var = new yn2("Fetching data failed", Collections.singletonList(exc));
        Class clsB = i21Var.b();
        yn2Var.y = rk3Var;
        yn2Var.z = u21Var;
        yn2Var.A = clsB;
        this.y.add(yn2Var);
        if (Thread.currentThread() == this.T) {
            m();
            return;
        }
        this.e0 = 2;
        ls1 ls1Var = this.M;
        (ls1Var.J ? ls1Var.F : ls1Var.E).execute(this);
    }

    public final yz6 b() {
        return this.z;
    }

    public final void c(rk3 rk3Var, Object obj, i21 i21Var, u21 u21Var, rk3 rk3Var2) {
        this.U = rk3Var;
        this.W = obj;
        this.Y = i21Var;
        this.X = u21Var;
        this.V = rk3Var2;
        this.c0 = rk3Var != this.x.a().get(0);
        if (Thread.currentThread() == this.T) {
            f();
            return;
        }
        this.e0 = 3;
        ls1 ls1Var = this.M;
        (ls1Var.J ? ls1Var.F : ls1Var.E).execute(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        s51 s51Var = (s51) obj;
        int iOrdinal = this.G.ordinal() - s51Var.G.ordinal();
        return iOrdinal == 0 ? this.N - s51Var.N : iOrdinal;
    }

    public final p36 d(i21 i21Var, Object obj, u21 u21Var) {
        if (obj == null) {
            i21Var.c();
            return null;
        }
        try {
            int i = hx3.b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            p36 p36VarE = e(obj, u21Var);
            if (Log.isLoggable("DecodeJob", 2)) {
                i(jElapsedRealtimeNanos, "Decoded result " + p36VarE, null);
            }
            return p36VarE;
        } finally {
            i21Var.c();
        }
    }

    public final p36 e(Object obj, u21 u21Var) throws Throwable {
        Throwable th;
        q21 q21Var;
        Class<?> cls = obj.getClass();
        r51 r51Var = this.x;
        bu3 bu3VarC = r51Var.c(cls);
        hy4 hy4Var = this.L;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = u21Var == u21.A || r51Var.r;
            dy4 dy4Var = ml1.i;
            Boolean bool = (Boolean) hy4Var.c(dy4Var);
            if (bool == null || (bool.booleanValue() && !z)) {
                hy4Var = new hy4();
                sa0 sa0Var = this.L.b;
                sa0 sa0Var2 = hy4Var.b;
                sa0Var2.g(sa0Var);
                sa0Var2.put(dy4Var, Boolean.valueOf(z));
            }
        }
        hy4 hy4Var2 = hy4Var;
        q21 q21VarG = this.E.a().g(obj);
        try {
            q21Var = q21VarG;
            try {
                p36 p36VarA = bu3VarC.a(this.I, this.J, q21Var, hy4Var2, new d68(this, u21Var, 9, false));
                q21Var.c();
                return p36VarA;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                q21Var.c();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            q21Var = q21VarG;
        }
    }

    public final void f() {
        p36 p36VarD;
        boolean zB;
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            i(this.O, "Retrieved data", "data: " + this.W + ", cache key: " + this.U + ", fetcher: " + this.Y);
        }
        pw3 pw3Var = null;
        if (((Map) this.R.y).containsKey(tn2.class) && (supplier = this.S) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), ((Integer) this.S.get()).intValue());
            } catch (IllegalArgumentException | SecurityException e) {
                this.S = null;
                if (Log.isLoggable("DecodeJob", 2)) {
                    Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
                }
            }
        }
        try {
            p36VarD = d(this.Y, this.W, this.X);
        } catch (yn2 e2) {
            rk3 rk3Var = this.V;
            u21 u21Var = this.X;
            e2.y = rk3Var;
            e2.z = u21Var;
            e2.A = null;
            this.y.add(e2);
            p36VarD = null;
        }
        if (p36VarD == null) {
            m();
            return;
        }
        u21 u21Var2 = this.X;
        if (p36VarD instanceof u43) {
            ((u43) p36VarD).initialize();
        }
        if (((pw3) this.C.z) != null) {
            pw3Var = (pw3) pw3.B.f();
            pw3Var.A = false;
            pw3Var.z = true;
            pw3Var.y = p36VarD;
            p36VarD = pw3Var;
        }
        if (((Map) this.R.y).containsKey(tn2.class)) {
            l();
        }
        o();
        ls1 ls1Var = this.M;
        synchronized (ls1Var) {
            ls1Var.L = p36VarD;
            ls1Var.M = u21Var2;
        }
        synchronized (ls1Var) {
            try {
                ls1Var.y.a();
                if (ls1Var.S) {
                    ls1Var.L.recycle();
                    ls1Var.f();
                } else {
                    if (ls1Var.x.x.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (ls1Var.N) {
                        throw new IllegalStateException("Already have resource");
                    }
                    uo4 uo4Var = ls1Var.B;
                    p36 p36Var = ls1Var.L;
                    boolean z = ls1Var.I;
                    ms1 ms1Var = ls1Var.H;
                    hs1 hs1Var = ls1Var.z;
                    uo4Var.getClass();
                    ls1Var.Q = new ns1(p36Var, z, true, ms1Var, hs1Var);
                    ls1Var.N = true;
                    ks1 ks1Var = ls1Var.x;
                    ks1Var.getClass();
                    ArrayList<js1> arrayList = new ArrayList(ks1Var.x);
                    ls1Var.d(arrayList.size() + 1);
                    ls1Var.C.d(ls1Var, ls1Var.H, ls1Var.Q);
                    for (js1 js1Var : arrayList) {
                        js1Var.b.execute(new is1(ls1Var, js1Var.a, 1));
                    }
                    ls1Var.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.d0 = 5;
        try {
            n21 n21Var = this.C;
            if (((pw3) n21Var.z) != null) {
                try {
                    this.A.a().h0((rk3) n21Var.x, new t58(9, (x36) n21Var.y, (pw3) n21Var.z, this.L, false));
                    ((pw3) n21Var.z).c();
                } catch (Throwable th2) {
                    ((pw3) n21Var.z).c();
                    throw th2;
                }
            }
            if (pw3Var != null) {
                pw3Var.c();
            }
            cq cqVar = this.D;
            synchronized (cqVar) {
                cqVar.b = true;
                zB = cqVar.b();
            }
            if (zB) {
                k();
            }
        } catch (Throwable th3) {
            if (pw3Var == null) {
                throw th3;
            }
            pw3Var.c();
            throw th3;
        }
    }

    public final k21 g() {
        int iY = bv0.y(this.d0);
        r51 r51Var = this.x;
        if (iY == 1) {
            return new r36(r51Var, this);
        }
        if (iY == 2) {
            return new c21(r51Var.a(), r51Var, this);
        }
        if (iY == 3) {
            return new et6(r51Var, this);
        }
        if (iY == 5) {
            return null;
        }
        a66.m("Unrecognized stage: ".concat(dr0.v(this.d0)));
        return null;
    }

    public final int h(int i) {
        int iY = bv0.y(i);
        boolean z = false;
        if (iY == 0) {
            switch (this.K.a) {
                case 0:
                case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                return 2;
            }
            return h(2);
        }
        if (iY != 1) {
            if (iY == 2) {
                return this.P ? 6 : 4;
            }
            if (iY == 3 || iY == 5) {
                return 6;
            }
            p70.s("Unrecognized stage: ".concat(dr0.v(i)));
            return 0;
        }
        switch (this.K.a) {
            case 0:
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
            default:
                z = true;
                break;
        }
        if (z) {
            return 3;
        }
        return h(3);
    }

    public final void i(long j, String str, String str2) {
        StringBuilder sbO = pa3.o(str, " in ");
        sbO.append(hx3.a(j));
        sbO.append(", load key: ");
        sbO.append(this.H);
        sbO.append(str2 != null ? ", ".concat(str2) : "");
        sbO.append(", thread: ");
        sbO.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbO.toString());
    }

    public final void j() {
        boolean zB;
        if (((Map) this.R.y).containsKey(tn2.class)) {
            l();
        }
        o();
        yn2 yn2Var = new yn2("Failed to load resource", new ArrayList(this.y));
        ls1 ls1Var = this.M;
        synchronized (ls1Var) {
            ls1Var.O = yn2Var;
        }
        synchronized (ls1Var) {
            try {
                ls1Var.y.a();
                if (ls1Var.S) {
                    ls1Var.f();
                } else {
                    if (ls1Var.x.x.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (ls1Var.P) {
                        throw new IllegalStateException("Already failed once");
                    }
                    ls1Var.P = true;
                    ms1 ms1Var = ls1Var.H;
                    ks1 ks1Var = ls1Var.x;
                    ks1Var.getClass();
                    ArrayList<js1> arrayList = new ArrayList(ks1Var.x);
                    ls1Var.d(arrayList.size() + 1);
                    ls1Var.C.d(ls1Var, ms1Var, null);
                    for (js1 js1Var : arrayList) {
                        js1Var.b.execute(new is1(ls1Var, js1Var.a, 0));
                    }
                    ls1Var.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        cq cqVar = this.D;
        synchronized (cqVar) {
            cqVar.c = true;
            zB = cqVar.b();
        }
        if (zB) {
            k();
        }
    }

    public final void k() {
        cq cqVar = this.D;
        synchronized (cqVar) {
            cqVar.b = false;
            cqVar.a = false;
            cqVar.c = false;
        }
        n21 n21Var = this.C;
        n21Var.x = null;
        n21Var.y = null;
        n21Var.z = null;
        r51 r51Var = this.x;
        r51Var.c = null;
        r51Var.d = null;
        r51Var.n = null;
        r51Var.g = null;
        r51Var.k = null;
        r51Var.i = null;
        r51Var.o = null;
        r51Var.j = null;
        r51Var.p = null;
        r51Var.a.clear();
        r51Var.l = false;
        r51Var.b.clear();
        r51Var.m = false;
        this.a0 = false;
        this.E = null;
        this.F = null;
        this.L = null;
        this.G = null;
        this.H = null;
        this.M = null;
        this.d0 = 0;
        this.Z = null;
        this.T = null;
        this.U = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.O = 0L;
        this.b0 = false;
        this.Q = null;
        this.y.clear();
        this.B.c(this);
    }

    public final void l() {
        if (!((Map) this.R.y).containsKey(tn2.class)) {
            a66.m("OverrideGlideThreadPriority experiment is not enabled.");
            return;
        }
        Supplier supplier = this.S;
        if (supplier == null || supplier.get() == null) {
            return;
        }
        try {
            Process.setThreadPriority(Process.myTid(), 9);
        } catch (IllegalArgumentException | SecurityException e) {
            this.S = null;
            if (Log.isLoggable("DecodeJob", 2)) {
                Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
            }
        }
    }

    public final void m() {
        this.T = Thread.currentThread();
        int i = hx3.b;
        this.O = SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.b0 && this.Z != null && !(zB = this.Z.b())) {
            this.d0 = h(this.d0);
            this.Z = g();
            if (this.d0 == 4) {
                this.e0 = 2;
                ls1 ls1Var = this.M;
                (ls1Var.J ? ls1Var.F : ls1Var.E).execute(this);
                return;
            }
        }
        if ((this.d0 == 6 || this.b0) && !zB) {
            j();
        }
    }

    public final void n() {
        String str;
        int iY = bv0.y(this.e0);
        if (iY == 0) {
            this.d0 = h(1);
            this.Z = g();
            m();
        } else {
            if (iY == 1) {
                m();
                return;
            }
            if (iY == 2) {
                f();
                return;
            }
            int i = this.e0;
            if (i == 1) {
                str = "INITIALIZE";
            } else if (i != 2) {
                str = i != 3 ? "null" : "DECODE_DATA";
            } else {
                str = "SWITCH_TO_SOURCE_SERVICE";
            }
            a66.m("Unrecognized run reason: ".concat(str));
        }
    }

    public final void o() {
        this.z.a();
        if (this.a0) {
            c82.m("Already notified", this.y.isEmpty() ? null : (Throwable) bv0.d(1, this.y));
        } else {
            this.a0 = true;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        i21 i21Var = this.Y;
        try {
            try {
                if (this.b0) {
                    j();
                    if (i21Var != null) {
                        i21Var.c();
                        return;
                    }
                    return;
                }
                n();
                if (i21Var != null) {
                    i21Var.c();
                }
            } catch (Throwable th) {
                if (i21Var != null) {
                    i21Var.c();
                }
                throw th;
            }
        } catch (kb0 e) {
            throw e;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.b0 + ", stage: " + dr0.v(this.d0), th2);
            }
            if (this.d0 != 5) {
                this.y.add(th2);
                j();
            }
            if (!this.b0) {
                throw th2;
            }
            throw th2;
        }
    }
}
