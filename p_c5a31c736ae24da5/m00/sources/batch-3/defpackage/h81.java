package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h81 implements tm1 {
    public final List a;
    public final ex1 b;
    public final d74 c;
    public final no2 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final pu0 h;
    public final wo4 i;
    public final g75 j;
    public final cj2 k;
    public final UUID l;
    public final Looper m;
    public final j9 n;
    public final Object o;
    public int p;
    public int q;
    public HandlerThread r;
    public e81 s;
    public oi2 t;
    public sm1 u;
    public byte[] v;
    public byte[] w;
    public cx1 x;
    public k66 y;
    public dx1 z;

    public h81(UUID uuid, ex1 ex1Var, d74 d74Var, no2 no2Var, List list, boolean z, boolean z2, byte[] bArr, HashMap map, cj2 cj2Var, Looper looper, wo4 wo4Var, g75 g75Var) {
        this.l = uuid;
        this.c = d74Var;
        this.d = no2Var;
        this.b = ex1Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = Collections.unmodifiableList(list);
        }
        this.g = map;
        this.k = cj2Var;
        this.h = new pu0();
        this.i = wo4Var;
        this.j = g75Var;
        this.p = 2;
        this.m = looper;
        this.n = new j9(this, looper, 2);
        this.o = new Object();
    }

    @Override // defpackage.tm1
    public final UUID a() {
        n();
        return this.l;
    }

    @Override // defpackage.tm1
    public final boolean b() {
        n();
        return this.e;
    }

    @Override // defpackage.tm1
    public final void c(wm1 wm1Var) {
        n();
        int i = this.q;
        if (i <= 0) {
            q40.l("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = 0;
            j9 j9Var = this.n;
            String str = sq7.a;
            j9Var.removeCallbacksAndMessages(null);
            e81 e81Var = this.s;
            synchronized (e81Var) {
                e81Var.removeCallbacksAndMessages(null);
                e81Var.a = true;
            }
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            synchronized (this.o) {
                this.y = null;
            }
            this.z = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.t(bArr);
                this.v = null;
            }
        }
        if (wm1Var != null) {
            pu0 pu0Var = this.h;
            synchronized (pu0Var.x) {
                try {
                    Integer num = (Integer) pu0Var.y.get(wm1Var);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(pu0Var.A);
                        arrayList.remove(wm1Var);
                        pu0Var.A = Collections.unmodifiableList(arrayList);
                        int iIntValue = num.intValue();
                        HashMap map = pu0Var.y;
                        if (iIntValue == 1) {
                            map.remove(wm1Var);
                            HashSet hashSet = new HashSet(pu0Var.z);
                            hashSet.remove(wm1Var);
                            pu0Var.z = Collections.unmodifiableSet(hashSet);
                        } else {
                            map.put(wm1Var, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.h.a(wm1Var) == 0) {
                wm1Var.e();
            }
        }
        no2 no2Var = this.d;
        int i3 = this.q;
        k81 k81Var = (k81) no2Var.x;
        if (i3 == 1 && k81Var.p > 0 && k81Var.l != -9223372036854775807L) {
            k81Var.o.add(this);
            Handler handler = k81Var.u;
            handler.getClass();
            handler.postAtTime(new ta(17, this), this, SystemClock.uptimeMillis() + k81Var.l);
        } else if (i3 == 0) {
            k81Var.m.remove(this);
            if (k81Var.r == this) {
                k81Var.r = null;
            }
            if (k81Var.s == this) {
                k81Var.s = null;
            }
            d74 d74Var = k81Var.i;
            HashSet hashSet2 = (HashSet) d74Var.y;
            hashSet2.remove(this);
            if (((h81) d74Var.z) == this) {
                d74Var.z = null;
                if (!hashSet2.isEmpty()) {
                    h81 h81Var = (h81) hashSet2.iterator().next();
                    d74Var.z = h81Var;
                    dx1 dx1VarF = h81Var.b.f();
                    h81Var.z = dx1VarF;
                    e81 e81Var2 = h81Var.s;
                    String str2 = sq7.a;
                    dx1VarF.getClass();
                    e81Var2.getClass();
                    e81Var2.obtainMessage(1, new f81(au3.g.getAndIncrement(), true, SystemClock.elapsedRealtime(), dx1VarF)).sendToTarget();
                }
            }
            if (k81Var.l != -9223372036854775807L) {
                Handler handler2 = k81Var.u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                k81Var.o.remove(this);
            }
        }
        k81Var.l();
    }

    @Override // defpackage.tm1
    public final void d(wm1 wm1Var) {
        n();
        if (this.q < 0) {
            q40.l("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (wm1Var != null) {
            pu0 pu0Var = this.h;
            synchronized (pu0Var.x) {
                try {
                    ArrayList arrayList = new ArrayList(pu0Var.A);
                    arrayList.add(wm1Var);
                    pu0Var.A = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) pu0Var.y.get(wm1Var);
                    if (num == null) {
                        HashSet hashSet = new HashSet(pu0Var.z);
                        hashSet.add(wm1Var);
                        pu0Var.z = Collections.unmodifiableSet(hashSet);
                    }
                    pu0Var.y.put(wm1Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            t78.s(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new e81(this, this.r.getLooper());
            if (l()) {
                h(true);
            }
        } else if (wm1Var != null && i() && this.h.a(wm1Var) == 1) {
            wm1Var.c(this.p);
        }
        k81 k81Var = (k81) this.d.x;
        if (k81Var.l != -9223372036854775807L) {
            k81Var.o.remove(this);
            Handler handler = k81Var.u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // defpackage.tm1
    public final boolean e(String str) {
        n();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.D(str, bArr);
    }

    @Override // defpackage.tm1
    public final sm1 f() {
        n();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // defpackage.tm1
    public final oi2 g() {
        n();
        return this.t;
    }

    @Override // defpackage.tm1
    public final int getState() {
        n();
        return this.p;
    }

    public final void h(boolean z) {
        long jMin;
        long j;
        Set set;
        if (this.f) {
            return;
        }
        byte[] bArr = this.v;
        String str = sq7.a;
        boolean z2 = true;
        if (this.w == null) {
            m(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.r(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                j(e, 1);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (a90.d.equals(this.l)) {
            n();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map mapD = bArr2 == null ? null : this.b.d(bArr2);
            if (mapD != null) {
                long j2 = -9223372036854775807L;
                try {
                    String str2 = (String) mapD.get("LicenseDurationRemaining");
                    if (str2 != null) {
                        j = Long.parseLong(str2);
                    } else {
                        j = -9223372036854775807L;
                    }
                } catch (NumberFormatException unused) {
                }
                Long lValueOf = Long.valueOf(j);
                try {
                    String str3 = (String) mapD.get("PlaybackDurationRemaining");
                    if (str3 != null) {
                        j2 = Long.parseLong(str3);
                    }
                } catch (NumberFormatException unused2) {
                }
                pair = new Pair(lValueOf, Long.valueOf(j2));
            }
            pair.getClass();
            jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            jMin = Long.MAX_VALUE;
        }
        if (jMin <= 60) {
            q40.j("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jMin);
            m(2, z, bArr);
            return;
        }
        if (jMin <= 0) {
            j(new ml3(), 2);
            return;
        }
        this.p = 4;
        pu0 pu0Var = this.h;
        synchronized (pu0Var.x) {
            set = pu0Var.z;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((wm1) it.next()).b();
        }
    }

    public final boolean i() {
        int i = this.p;
        return i == 3 || i == 4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d */
    public final void j(Throwable th, int i) {
        int iX;
        Set set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            iX = sq7.x(sq7.y(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else if (th instanceof MediaDrmResetException) {
            iX = 6006;
        } else if ((th instanceof NotProvisionedException) || zj4.x(th)) {
            iX = 6002;
        } else if (th instanceof DeniedByServerException) {
            iX = 6007;
        } else if (th instanceof jn7) {
            iX = 6001;
        } else if (th instanceof i81) {
            iX = 6003;
        } else if (th instanceof ml3) {
            iX = 6008;
        } else if (i == 1) {
            iX = 6006;
        } else if (i == 2) {
            iX = 6004;
        } else {
            if (i != 3) {
                a66.i();
                return;
            }
            iX = 6002;
        }
        this.u = new sm1(th, iX);
        q40.m("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            pu0 pu0Var = this.h;
            synchronized (pu0Var.x) {
                set = pu0Var.z;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((wm1) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            c82.m("Unexpected Throwable subclass", th);
            return;
        } else if (!zj4.y(th) && !zj4.x(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = 1;
        }
    }

    public final void k(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || zj4.x(th)) {
            this.c.Y(this);
        } else {
            j(th, z ? 1 : 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053 */
    /* JADX WARN: Code duplicated, block: B:25:0x0059 */
    public final boolean l() {
        Throwable e;
        Set set;
        if (i()) {
            return true;
        }
        try {
            byte[] bArrP = this.b.p();
            this.v = bArrP;
            this.b.C(bArrP, this.j);
            this.t = this.b.o(this.v);
            this.p = 3;
            pu0 pu0Var = this.h;
            synchronized (pu0Var.x) {
                set = pu0Var.z;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((wm1) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.Y(this);
            return false;
        } catch (Exception e2) {
            e = e2;
            if (zj4.x(e)) {
                this.c.Y(this);
                return false;
            }
            j(e, 1);
            return false;
        } catch (NoSuchMethodError e3) {
            e = e3;
            if (zj4.x(e)) {
                this.c.Y(this);
                return false;
            }
            j(e, 1);
            return false;
        }
    }

    public final void m(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                try {
                    this.y = new k66(21);
                    List list = this.a;
                    if (list != null) {
                        e33.k(list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            cx1 cx1VarY = this.b.y(bArr, this.a, i, this.g);
            this.x = cx1VarY;
            e81 e81Var = this.s;
            String str = sq7.a;
            cx1VarY.getClass();
            e81Var.getClass();
            e81Var.obtainMessage(2, new f81(au3.g.getAndIncrement(), z, SystemClock.elapsedRealtime(), cx1VarY)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            k(e, true);
        }
    }

    public final void n() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.m;
        if (threadCurrentThread != looper.getThread()) {
            q40.J("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
