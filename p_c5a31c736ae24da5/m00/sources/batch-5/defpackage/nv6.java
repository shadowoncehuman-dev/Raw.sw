package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nv6 {
    public static final ko1 p = new ko1(1);
    public static final ko1 q = new ko1(2);
    public static final ko1 r = new ko1(3);
    public static final ko1 s = new ko1(4);
    public static final ko1 t = new ko1(5);
    public static final ko1 u = new ko1(0);
    public float a;
    public float b;
    public boolean c;
    public final ym6 d;
    public final pb6 e;
    public boolean f;
    public float g;
    public float h;
    public long i;
    public float j;
    public final ArrayList k;
    public final ArrayList l;
    public ov6 m;
    public float n;
    public boolean o;

    public nv6(ym6 ym6Var, pb6 pb6Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = ym6Var;
        this.e = pb6Var;
        if (pb6Var == r || pb6Var == s || pb6Var == t) {
            this.j = 0.1f;
        } else if (pb6Var == u) {
            this.j = 0.00390625f;
        } else if (pb6Var == p || pb6Var == q) {
            this.j = 0.002f;
        } else {
            this.j = 1.0f;
        }
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.o = false;
    }

    public static fc b() {
        ThreadLocal threadLocal = fc.i;
        if (threadLocal.get() == null) {
            threadLocal.set(new fc(new be1(3)));
        }
        return (fc) threadLocal.get();
    }

    public final void a(float f) {
        if (this.f) {
            this.n = f;
            return;
        }
        if (this.m == null) {
            this.m = new ov6(f);
        }
        ov6 ov6Var = this.m;
        double d = f;
        ov6Var.i = d;
        double d2 = (float) d;
        if (d2 > this.g) {
            c82.r("Final position of the spring cannot be greater than the max value.");
            return;
        }
        if (d2 < this.h) {
            c82.r("Final position of the spring cannot be less than the min value.");
            return;
        }
        double dAbs = Math.abs(this.j * 0.75f);
        ov6Var.d = dAbs;
        ov6Var.e = dAbs * 62.5d;
        be1 be1Var = b().e;
        be1Var.getClass();
        if (Thread.currentThread() != ((Looper) be1Var.z).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        boolean z = this.f;
        if (z || z) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = this.e.B(this.d);
        }
        float f2 = this.b;
        if (f2 > this.g || f2 < this.h) {
            p70.s("Starting value need to be in between min value and max value");
            return;
        }
        fc fcVarB = b();
        ArrayList arrayList = fcVarB.b;
        if (arrayList.size() == 0) {
            ((Choreographer) fcVarB.e.y).postFrameCallback(new ec(0, fcVarB.d));
            if (Build.VERSION.SDK_INT >= 33) {
                fcVarB.g = ValueAnimator.getDurationScale();
                if (fcVarB.h == null) {
                    fcVarB.h = new d68(fcVarB);
                }
                d68 d68Var = fcVarB.h;
                if (((dc) d68Var.y) == null) {
                    dc dcVar = new dc(d68Var);
                    d68Var.y = dcVar;
                    ValueAnimator.registerDurationScaleChangeListener(dcVar);
                }
            }
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public final void c(float f) {
        ArrayList arrayList;
        this.e.R(this.d, f);
        int i = 0;
        while (true) {
            arrayList = this.l;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                xe7 xe7Var = (xe7) arrayList.get(i);
                float f2 = this.b;
                ff7 ff7Var = xe7Var.h;
                long jMax = Math.max(-1L, Math.min(((ze7) ff7Var).V + 1, Math.round(f2)));
                ff7Var.H(jMax, xe7Var.a);
                xe7Var.a = jMax;
            }
            i++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void d() {
        if (this.m.b <= 0.0d) {
            c82.r("Spring animations can only come to an end when there is damping");
            return;
        }
        be1 be1Var = b().e;
        be1Var.getClass();
        if (Thread.currentThread() != ((Looper) be1Var.z).getThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f) {
            this.o = true;
        }
    }

    public nv6(qb2 qb2Var) {
        this.a = 0.0f;
        this.b = Float.MAX_VALUE;
        this.c = false;
        this.f = false;
        this.g = Float.MAX_VALUE;
        this.h = -3.4028235E38f;
        this.i = 0L;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = null;
        this.e = new lo1(qb2Var);
        this.j = 1.0f;
        this.m = null;
        this.n = Float.MAX_VALUE;
        this.o = false;
    }
}
