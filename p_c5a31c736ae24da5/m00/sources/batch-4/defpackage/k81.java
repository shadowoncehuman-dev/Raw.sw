package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k81 implements an1 {
    public final UUID b;
    public final c82 c;
    public final cj2 d;
    public final HashMap e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final d74 i;
    public final wo4 j;
    public final no2 k;
    public final long l;
    public final ArrayList m;
    public final Set n;
    public final Set o;
    public int p;
    public ex1 q;
    public h81 r;
    public h81 s;
    public Looper t;
    public Handler u;
    public byte[] v;
    public g75 w;
    public volatile j9 x;

    public k81(UUID uuid, cj2 cj2Var, HashMap map, boolean z, int[] iArr, boolean z2, wo4 wo4Var) {
        uuid.getClass();
        t78.f("Use C.CLEARKEY_UUID instead", !a90.b.equals(uuid));
        this.b = uuid;
        this.c = qi2.B;
        this.d = cj2Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = wo4Var;
        this.i = new d74(11);
        this.k = new no2(this);
        this.m = new ArrayList();
        this.n = Collections.newSetFromMap(new IdentityHashMap());
        this.o = Collections.newSetFromMap(new IdentityHashMap());
        this.l = 300000L;
    }

    public static boolean h(h81 h81Var) {
        h81Var.n();
        if (h81Var.p != 1) {
            return false;
        }
        sm1 sm1VarF = h81Var.f();
        sm1VarF.getClass();
        Throwable cause = sm1VarF.getCause();
        return (cause instanceof ResourceBusyException) || zj4.y(cause);
    }

    public static ArrayList k(rm1 rm1Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(rm1Var.A);
        for (int i = 0; i < rm1Var.A; i++) {
            qm1 qm1Var = rm1Var.x[i];
            if ((qm1Var.a(uuid) || (a90.c.equals(uuid) && qm1Var.a(a90.b))) && (qm1Var.B != null || z)) {
                arrayList.add(qm1Var);
            }
        }
        return arrayList;
    }

    public final void a() {
        m(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((h81) arrayList.get(i2)).c(null);
            }
        }
        em7 em7VarH = s33.k(this.n).h();
        while (em7VarH.hasNext()) {
            ((j81) em7VarH.next()).a();
        }
        l();
    }

    public final void b() {
        ex1 s9Var;
        m(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            UUID uuid = this.b;
            this.c.getClass();
            try {
                try {
                    s9Var = new qi2(uuid);
                } catch (jn7 unused) {
                    q40.l("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    s9Var = new s9(23);
                }
                this.q = s9Var;
                s9Var.n(new r21(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new jn7(e);
            } catch (Exception e2) {
                throw new jn7(e2);
            }
        }
        if (this.l == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((h81) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    public final tm1 c(wm1 wm1Var, ue2 ue2Var) {
        m(false);
        t78.s(this.p > 0);
        this.t.getClass();
        return g(this.t, wm1Var, ue2Var, true);
    }

    public final zm1 d(wm1 wm1Var, ue2 ue2Var) {
        t78.s(this.p > 0);
        this.t.getClass();
        j81 j81Var = new j81(this, wm1Var);
        Handler handler = this.u;
        handler.getClass();
        handler.post(new e(j81Var, 17, ue2Var));
        return j81Var;
    }

    public final void e(Looper looper, g75 g75Var) {
        synchronized (this) {
            try {
                Looper looper2 = this.t;
                if (looper2 == null) {
                    this.t = looper;
                    this.u = new Handler(looper);
                } else {
                    t78.s(looper2 == looper);
                    this.u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.w = g75Var;
    }

    public final int f(ue2 ue2Var) {
        m(false);
        ex1 ex1Var = this.q;
        ex1Var.getClass();
        int iA = ex1Var.A();
        rm1 rm1Var = ue2Var.r;
        if (rm1Var == null) {
            int i = je4.i(ue2Var.n);
            int i2 = 0;
            while (true) {
                int[] iArr = this.g;
                if (i2 >= iArr.length) {
                    i2 = -1;
                    break;
                }
                if (iArr[i2] == i) {
                    break;
                }
                i2++;
            }
            if (i2 == -1) {
                return 0;
            }
        } else if (this.v == null) {
            UUID uuid = this.b;
            if (k(rm1Var, uuid, true).isEmpty()) {
                if (rm1Var.A == 1 && rm1Var.x[0].a(a90.b)) {
                    q40.I("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = rm1Var.z;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return iA;
    }

    public final tm1 g(Looper looper, wm1 wm1Var, ue2 ue2Var, boolean z) {
        ArrayList arrayListK;
        if (this.x == null) {
            this.x = new j9(this, looper, 3);
        }
        rm1 rm1Var = ue2Var.r;
        int i = 0;
        h81 h81Var = null;
        if (rm1Var == null) {
            int i2 = je4.i(ue2Var.n);
            ex1 ex1Var = this.q;
            ex1Var.getClass();
            if (ex1Var.A() != 2 || !oi2.c) {
                int[] iArr = this.g;
                while (true) {
                    if (i >= iArr.length) {
                        i = -1;
                        break;
                    }
                    if (iArr[i] == i2) {
                        break;
                    }
                    i++;
                }
                if (i != -1 && ex1Var.A() != 1) {
                    h81 h81Var2 = this.r;
                    if (h81Var2 == null) {
                        c33 c33Var = e33.y;
                        h81 h81VarJ = j(g06.B, true, null, z);
                        this.m.add(h81VarJ);
                        this.r = h81VarJ;
                    } else {
                        h81Var2.d(null);
                    }
                    return this.r;
                }
            }
            return null;
        }
        if (this.v == null) {
            arrayListK = k(rm1Var, this.b, false);
            if (arrayListK.isEmpty()) {
                i81 i81Var = new i81("Media does not support uuid: " + this.b);
                q40.m("DefaultDrmSessionMgr", "DRM error", i81Var);
                if (wm1Var != null) {
                    wm1Var.d(i81Var);
                }
                return new wt1(new sm1(i81Var, 6003));
            }
        } else {
            arrayListK = null;
        }
        if (this.f) {
            for (h81 h81Var3 : this.m) {
                if (Objects.equals(h81Var3.a, arrayListK)) {
                    h81Var = h81Var3;
                    break;
                }
            }
        } else {
            h81Var = this.s;
        }
        if (h81Var != null) {
            h81Var.d(wm1Var);
            return h81Var;
        }
        h81 h81VarJ2 = j(arrayListK, false, wm1Var, z);
        if (!this.f) {
            this.s = h81VarJ2;
        }
        this.m.add(h81VarJ2);
        return h81VarJ2;
    }

    public final h81 i(List list, boolean z, wm1 wm1Var) {
        this.q.getClass();
        boolean z2 = this.h | z;
        ex1 ex1Var = this.q;
        byte[] bArr = this.v;
        Looper looper = this.t;
        looper.getClass();
        g75 g75Var = this.w;
        g75Var.getClass();
        h81 h81Var = new h81(this.b, ex1Var, this.i, this.k, list, z2, z, bArr, this.e, this.d, looper, this.j, g75Var);
        h81Var.d(wm1Var);
        if (this.l != -9223372036854775807L) {
            h81Var.d(null);
        }
        return h81Var;
    }

    public final h81 j(List list, boolean z, wm1 wm1Var, boolean z2) {
        h81 h81VarI = i(list, z, wm1Var);
        boolean zH = h(h81VarI);
        long j = this.l;
        Set set = this.o;
        if (zH && !set.isEmpty()) {
            em7 em7VarH = s33.k(set).h();
            while (em7VarH.hasNext()) {
                ((tm1) em7VarH.next()).c(null);
            }
            h81VarI.c(wm1Var);
            if (j != -9223372036854775807L) {
                h81VarI.c(null);
            }
            h81VarI = i(list, z, wm1Var);
        }
        if (h(h81VarI) && z2) {
            Set set2 = this.n;
            if (!set2.isEmpty()) {
                em7 em7VarH2 = s33.k(set2).h();
                while (em7VarH2.hasNext()) {
                    ((j81) em7VarH2.next()).a();
                }
                if (!set.isEmpty()) {
                    em7 em7VarH3 = s33.k(set).h();
                    while (em7VarH3.hasNext()) {
                        ((tm1) em7VarH3.next()).c(null);
                    }
                }
                h81VarI.c(wm1Var);
                if (j != -9223372036854775807L) {
                    h81VarI.c(null);
                }
                return i(list, z, wm1Var);
            }
        }
        return h81VarI;
    }

    public final void l() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            ex1 ex1Var = this.q;
            ex1Var.getClass();
            ex1Var.a();
            this.q = null;
        }
    }

    public final void m(boolean z) {
        if (z && this.t == null) {
            q40.J("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            q40.J("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }
}
