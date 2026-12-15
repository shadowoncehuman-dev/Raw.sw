package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nq6 implements h26 {
    public static final boolean C = Log.isLoggable("GlideRequest", 2);
    public final RuntimeException A;
    public int B;
    public final String a;
    public final yz6 b;
    public final Object c;
    public final x26 d;
    public final p26 e;
    public final wn2 f;
    public final Object g;
    public final Class h;
    public final qy i;
    public final int j;
    public final int k;
    public final ib5 l;
    public final h77 m;
    public final List n;
    public final ph4 o;
    public final Executor p;
    public p36 q;
    public n21 r;
    public long s;
    public volatile hs1 t;
    public Drawable u;
    public Drawable v;
    public Drawable w;
    public int x;
    public int y;
    public boolean z;

    public nq6(Context context, wn2 wn2Var, Object obj, Object obj2, Class cls, qy qyVar, int i, int i2, ib5 ib5Var, h77 h77Var, x26 x26Var, ArrayList arrayList, p26 p26Var, hs1 hs1Var, ph4 ph4Var, Executor executor) {
        this.a = C ? String.valueOf(hashCode()) : null;
        this.b = new yz6();
        this.c = obj;
        this.f = wn2Var;
        this.g = obj2;
        this.h = cls;
        this.i = qyVar;
        this.j = i;
        this.k = i2;
        this.l = ib5Var;
        this.m = h77Var;
        this.d = x26Var;
        this.n = arrayList;
        this.e = p26Var;
        this.t = hs1Var;
        this.o = ph4Var;
        this.p = executor;
        this.B = 1;
        if (this.A == null && ((Map) wn2Var.g.y).containsKey(sn2.class)) {
            this.A = new RuntimeException("Glide request origin trace");
        }
    }

    public final void a() {
        if (this.z) {
            a66.m("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            return;
        }
        this.b.a();
        this.m.e(this);
        n21 n21Var = this.r;
        if (n21Var != null) {
            synchronized (((hs1) n21Var.z)) {
                ((ls1) n21Var.x).g((nq6) n21Var.y);
            }
            this.r = null;
        }
    }

    public final Drawable b() {
        if (this.v == null) {
            this.i.getClass();
            this.v = null;
        }
        return this.v;
    }

    public final void begin() {
        synchronized (this.c) {
            try {
                if (this.z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                int i = hx3.b;
                this.s = SystemClock.elapsedRealtimeNanos();
                if (this.g == null) {
                    if (hl0.R(this.j, this.k)) {
                        this.x = this.j;
                        this.y = this.k;
                    }
                    if (this.w == null) {
                        this.i.getClass();
                        this.w = null;
                    }
                    d(new yn2("Received null model"), this.w == null ? 5 : 3);
                    return;
                }
                int i2 = this.B;
                if (i2 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i2 == 4) {
                    e(this.q, u21.B);
                    return;
                }
                List<x26> list = this.n;
                if (list != null) {
                    for (x26 x26Var : list) {
                    }
                }
                this.B = 3;
                if (hl0.R(this.j, this.k)) {
                    g(this.j, this.k);
                } else {
                    this.m.f(this);
                }
                int i3 = this.B;
                if (i3 == 2 || i3 == 3) {
                    p26 p26Var = this.e;
                    if (p26Var == null || p26Var.canNotifyStatusChanged(this)) {
                        h77 h77Var = this.m;
                        b();
                        h77Var.getClass();
                    }
                }
                if (C) {
                    c("finished run method in " + hx3.a(this.s));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str) {
        StringBuilder sbO = pa3.o(str, " this: ");
        sbO.append(this.a);
        Log.v("GlideRequest", sbO.toString());
    }

    public final void clear() {
        synchronized (this.c) {
            try {
                if (this.z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                if (this.B == 6) {
                    return;
                }
                a();
                p36 p36Var = this.q;
                if (p36Var != null) {
                    this.q = null;
                } else {
                    p36Var = null;
                }
                p26 p26Var = this.e;
                if (p26Var == null || p26Var.canNotifyCleared(this)) {
                    h77 h77Var = this.m;
                    b();
                    h77Var.m();
                }
                this.B = 6;
                if (p36Var != null) {
                    this.t.getClass();
                    hs1.f(p36Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a7 */
    public final void d(yn2 yn2Var, int i) {
        boolean zK;
        boolean z;
        Drawable drawable;
        this.b.a();
        synchronized (this.c) {
            try {
                yn2Var.getClass();
                int i2 = this.f.h;
                if (i2 <= i) {
                    Log.w("Glide", "Load failed for [" + this.g + "] with dimensions [" + this.x + "x" + this.y + "]", yn2Var);
                    if (i2 <= 4) {
                        yn2Var.d("Glide");
                    }
                }
                this.r = null;
                this.B = 5;
                p26 p26Var = this.e;
                if (p26Var != null) {
                    p26Var.onRequestFailed(this);
                }
                boolean z2 = true;
                this.z = true;
                try {
                    List<x26> list = this.n;
                    if (list != null) {
                        zK = false;
                        for (x26 x26Var : list) {
                            Object obj = this.g;
                            h77 h77Var = this.m;
                            p26 p26Var2 = this.e;
                            if (p26Var2 != null) {
                                p26Var2.getRoot().isAnyResourceSet();
                            }
                            zK |= x26Var.k(yn2Var, obj, h77Var);
                        }
                    } else {
                        zK = false;
                    }
                    x26 x26Var2 = this.d;
                    if (x26Var2 != null) {
                        Object obj2 = this.g;
                        h77 h77Var2 = this.m;
                        p26 p26Var3 = this.e;
                        if (p26Var3 != null) {
                            p26Var3.getRoot().isAnyResourceSet();
                        }
                        if (x26Var2.k(yn2Var, obj2, h77Var2)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (!(z | zK)) {
                        p26 p26Var4 = this.e;
                        if (p26Var4 != null && !p26Var4.canNotifyStatusChanged(this)) {
                            z2 = false;
                        }
                        if (z2) {
                            if (this.g == null) {
                                if (this.w == null) {
                                    this.i.getClass();
                                    this.w = null;
                                }
                                drawable = this.w;
                            } else {
                                drawable = null;
                            }
                            if (drawable == null) {
                                if (this.u == null) {
                                    this.i.getClass();
                                    this.u = null;
                                }
                                drawable = this.u;
                            }
                            if (drawable == null) {
                                b();
                            }
                            this.m.j();
                        }
                    }
                    this.z = false;
                } catch (Throwable th) {
                    this.z = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(p36 p36Var, u21 u21Var) {
        Throwable th;
        this.b.a();
        p36 p36Var2 = null;
        try {
            synchronized (this.c) {
                try {
                    this.r = null;
                    if (p36Var == null) {
                        d(new yn2("Expected to receive a Resource<R> with an object of " + this.h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = p36Var.get();
                    try {
                        if (obj == null || !this.h.isAssignableFrom(obj.getClass())) {
                            this.q = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.h);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(p36Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            d(new yn2(sb.toString()), 5);
                        } else {
                            p26 p26Var = this.e;
                            if (p26Var == null || p26Var.canSetImage(this)) {
                                f(p36Var, obj, u21Var);
                                return;
                            } else {
                                this.q = null;
                                this.B = 4;
                            }
                        }
                        this.t.getClass();
                        hs1.f(p36Var);
                    } catch (Throwable th2) {
                        p36Var2 = p36Var;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (p36Var2 != null) {
                this.t.getClass();
                hs1.f(p36Var2);
            }
            throw th4;
        }
    }

    public final void f(p36 p36Var, Object obj, u21 u21Var) {
        boolean zD;
        p26 p26Var = this.e;
        if (p26Var != null) {
            p26Var.getRoot().isAnyResourceSet();
        }
        this.B = 4;
        this.q = p36Var;
        int i = this.f.h;
        Object obj2 = this.g;
        if (i <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + u21Var + " for " + obj2 + " with size [" + this.x + "x" + this.y + "] in " + hx3.a(this.s) + " ms");
        }
        if (p26Var != null) {
            p26Var.onRequestSuccess(this);
        }
        boolean z = true;
        this.z = true;
        try {
            List list = this.n;
            h77 h77Var = this.m;
            if (list != null) {
                Iterator it = list.iterator();
                zD = false;
                while (it.hasNext()) {
                    zD |= ((x26) it.next()).d(obj, obj2, h77Var, u21Var);
                }
            } else {
                zD = false;
            }
            x26 x26Var = this.d;
            if (x26Var == null || !x26Var.d(obj, obj2, h77Var, u21Var)) {
                z = false;
            }
            if (!(z | zD)) {
                this.o.getClass();
                h77Var.i(obj);
            }
        } finally {
            this.z = false;
        }
    }

    public final void g(int i, int i2) throws Throwable {
        Throwable th;
        int iRound = i;
        this.b.a();
        synchronized (this.c) {
            try {
                try {
                    boolean z = C;
                    if (z) {
                        c("Got onSizeReady in " + hx3.a(this.s));
                    }
                    if (this.B != 3) {
                        return;
                    }
                    this.B = 2;
                    this.i.getClass();
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * 1.0f);
                    }
                    this.x = iRound;
                    this.y = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                    if (z) {
                        c("finished setup for calling load in " + hx3.a(this.s));
                    }
                    hs1 hs1Var = this.t;
                    wn2 wn2Var = this.f;
                    Object obj = this.g;
                    qy qyVar = this.i;
                    try {
                        try {
                            try {
                                try {
                                    this.r = hs1Var.a(wn2Var, obj, qyVar.D, this.x, this.y, qyVar.H, this.h, this.l, qyVar.y, qyVar.G, qyVar.E, qyVar.L, qyVar.F, qyVar.A, qyVar.M, qyVar.K, this, this.p);
                                    if (this.B != 2) {
                                        this.r = null;
                                    }
                                    if (z) {
                                        c("finished onSizeReady in " + hx3.a(this.s));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }

    public final boolean isAnyResourceSet() {
        boolean z;
        synchronized (this.c) {
            z = this.B == 4;
        }
        return z;
    }

    public final boolean isCleared() {
        boolean z;
        synchronized (this.c) {
            z = this.B == 6;
        }
        return z;
    }

    public final boolean isComplete() {
        boolean z;
        synchronized (this.c) {
            z = this.B == 4;
        }
        return z;
    }

    public final boolean isEquivalentTo(h26 h26Var) {
        int i;
        int i2;
        Object obj;
        Class cls;
        qy qyVar;
        ib5 ib5Var;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        qy qyVar2;
        ib5 ib5Var2;
        int size2;
        boolean zEquals;
        boolean zF;
        if (!(h26Var instanceof nq6)) {
            return false;
        }
        synchronized (this.c) {
            try {
                i = this.j;
                i2 = this.k;
                obj = this.g;
                cls = this.h;
                qyVar = this.i;
                ib5Var = this.l;
                List list = this.n;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        nq6 nq6Var = (nq6) h26Var;
        synchronized (nq6Var.c) {
            try {
                i3 = nq6Var.j;
                i4 = nq6Var.k;
                obj2 = nq6Var.g;
                cls2 = nq6Var.h;
                qyVar2 = nq6Var.i;
                ib5Var2 = nq6Var.l;
                List list2 = nq6Var.n;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i == i3 && i2 == i4) {
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2)) {
                if (qyVar == null) {
                    zF = qyVar2 == null;
                } else {
                    zF = qyVar.f(qyVar2);
                }
                if (zF && ib5Var == ib5Var2 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isRunning() {
        boolean z;
        synchronized (this.c) {
            int i = this.B;
            z = i == 2 || i == 3;
        }
        return z;
    }

    public final void pause() {
        synchronized (this.c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.c) {
            obj = this.g;
            cls = this.h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
