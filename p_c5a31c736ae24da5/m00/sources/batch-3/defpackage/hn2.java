package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hn2 {
    public final sy6 a;
    public final Handler b;
    public final ArrayList c;
    public final z26 d;
    public final x10 e;
    public boolean f;
    public boolean g;
    public n26 h;
    public fn2 i;
    public boolean j;
    public fn2 k;
    public Bitmap l;
    public fn2 m;
    public int n;
    public int o;
    public int p;

    public hn2(a aVar, sy6 sy6Var, int i, int i2, Bitmap bitmap) {
        x10 x10Var = aVar.y;
        wn2 wn2Var = aVar.A;
        z26 z26VarC = a.c(wn2Var.getBaseContext());
        n26 n26VarU = a.c(wn2Var.getBaseContext()).d(Bitmap.class).u(z26.H).u(((c36) ((c36) ((c36) new c36().d(qi1.b)).s()).o(true)).j(i, i2));
        this.c = new ArrayList();
        this.d = z26VarC;
        Handler handler = new Handler(Looper.getMainLooper(), new gn2(0, this));
        this.e = x10Var;
        this.b = handler;
        this.h = n26VarU;
        this.a = sy6Var;
        c(vl7.b, bitmap);
    }

    public final void a() {
        int i;
        int i2;
        if (!this.f || this.g) {
            return;
        }
        fn2 fn2Var = this.m;
        if (fn2Var != null) {
            this.m = null;
            b(fn2Var);
            return;
        }
        this.g = true;
        sy6 sy6Var = this.a;
        in2 in2Var = sy6Var.l;
        int i3 = in2Var.c;
        if (i3 <= 0 || (i2 = sy6Var.k) < 0) {
            i = 0;
        } else {
            i = (i2 < 0 || i2 >= i3) ? -1 : ((en2) in2Var.e.get(i2)).i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) i);
        int i4 = (sy6Var.k + 1) % sy6Var.l.c;
        sy6Var.k = i4;
        this.k = new fn2(this.b, i4, jUptimeMillis);
        this.h.u((c36) new c36().n(new vu4(Double.valueOf(Math.random())))).z(sy6Var).x(this.k, null, q58.a);
    }

    public final void b(fn2 fn2Var) {
        this.g = false;
        boolean z = this.j;
        Handler handler = this.b;
        if (z) {
            handler.obtainMessage(2, fn2Var).sendToTarget();
            return;
        }
        if (!this.f) {
            this.m = fn2Var;
            return;
        }
        if (fn2Var.D != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.g(bitmap);
                this.l = null;
            }
            fn2 fn2Var2 = this.i;
            this.i = fn2Var;
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                bn2 bn2Var = (bn2) arrayList.get(size);
                Object callback = bn2Var.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    bn2Var.stop();
                    bn2Var.invalidateSelf();
                } else {
                    bn2Var.invalidateSelf();
                    hn2 hn2Var = (hn2) bn2Var.x.b;
                    fn2 fn2Var3 = hn2Var.i;
                    if ((fn2Var3 != null ? fn2Var3.B : -1) == hn2Var.a.l.c - 1) {
                        bn2Var.C++;
                    }
                    int i = bn2Var.D;
                    if (i != -1 && bn2Var.C >= i) {
                        bn2Var.stop();
                    }
                }
            }
            if (fn2Var2 != null) {
                handler.obtainMessage(2, fn2Var2).sendToTarget();
            }
        }
        a();
    }

    public final void c(oe7 oe7Var, Bitmap bitmap) {
        xq7.j(oe7Var, "Argument must not be null");
        xq7.j(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.u(new c36().q(oe7Var, true));
        this.n = hl0.H(bitmap);
        this.o = bitmap.getWidth();
        this.p = bitmap.getHeight();
    }
}
