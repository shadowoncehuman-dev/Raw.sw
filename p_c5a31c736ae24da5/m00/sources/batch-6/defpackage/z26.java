package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.a;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z26 implements ComponentCallbacks2, er3 {
    public static final c36 H;
    public final dk8 A;
    public final b36 B;
    public final i77 C;
    public final c7 D;
    public final fq0 E;
    public final CopyOnWriteArrayList F;
    public final c36 G;
    public final a x;
    public final Context y;
    public final wq3 z;

    static {
        c36 c36Var = (c36) new c36().c(Bitmap.class);
        ((qy) c36Var).I = true;
        H = c36Var;
        ((qy) ((c36) new c36().c(bn2.class))).I = true;
    }

    public z26(a aVar, wq3 wq3Var, b36 b36Var, Context context) {
        c36 c36Var;
        dk8 dk8Var = new dk8(6);
        lp1 lp1Var = aVar.D;
        this.C = new i77();
        c7 c7Var = new c7(25, this);
        this.D = c7Var;
        this.x = aVar;
        this.z = wq3Var;
        this.B = b36Var;
        this.A = dk8Var;
        this.y = context;
        Context applicationContext = context.getApplicationContext();
        y26 y26Var = new y26(this, dk8Var);
        lp1Var.getClass();
        boolean z = lq7.n(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        fq0 v71Var = z ? new v71(applicationContext, y26Var) : new qq4();
        this.E = v71Var;
        synchronized (aVar.E) {
            if (aVar.E.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            aVar.E.add(this);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            wq3Var.b(this);
        } else {
            hl0.N().post(c7Var);
        }
        wq3Var.b(v71Var);
        this.F = new CopyOnWriteArrayList(aVar.A.d);
        wn2 wn2Var = aVar.A;
        synchronized (wn2Var) {
            try {
                if (wn2Var.i == null) {
                    wn2Var.c.getClass();
                    c36 c36Var2 = new c36();
                    ((qy) c36Var2).I = true;
                    wn2Var.i = c36Var2;
                }
                c36Var = wn2Var.i;
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this) {
            c36 c36Var3 = (c36) c36Var.b();
            if (((qy) c36Var3).I && !((qy) c36Var3).J) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            ((qy) c36Var3).J = true;
            ((qy) c36Var3).I = true;
            this.G = c36Var3;
        }
    }

    public final synchronized void a() {
        this.C.a();
        n();
        dk8 dk8Var = this.A;
        Iterator it = hl0.M((Set) dk8Var.z).iterator();
        while (it.hasNext()) {
            dk8Var.a((h26) it.next());
        }
        ((HashSet) dk8Var.A).clear();
        this.z.a(this);
        this.z.a(this.E);
        hl0.N().removeCallbacks(this.D);
        a aVar = this.x;
        synchronized (aVar.E) {
            if (!aVar.E.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            aVar.E.remove(this);
        }
    }

    public final synchronized void b() {
        this.C.b();
        o();
    }

    public final n26 d(Class cls) {
        return new n26(this.x, this, cls, this.y);
    }

    public final n26 h() {
        n26 n26VarD = d(File.class);
        if (c36.N == null) {
            c36 c36Var = (c36) new c36().o(true);
            if (((qy) c36Var).I && !((qy) c36Var).J) {
                a66.m("You cannot auto lock an already locked options object, try clone() first");
                return null;
            }
            ((qy) c36Var).J = true;
            ((qy) c36Var).I = true;
            c36.N = c36Var;
        }
        return n26VarD.u(c36.N);
    }

    public final void k(h77 h77Var) {
        if (h77Var == null) {
            return;
        }
        boolean zQ = q(h77Var);
        h26 h26VarC = h77Var.c();
        if (zQ) {
            return;
        }
        a aVar = this.x;
        synchronized (aVar.E) {
            try {
                Iterator it = aVar.E.iterator();
                while (it.hasNext()) {
                    if (((z26) it.next()).q(h77Var)) {
                        return;
                    }
                }
                if (h26VarC != null) {
                    h77Var.g(null);
                    h26VarC.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void l() {
        p();
        this.C.l();
    }

    public final synchronized void n() {
        try {
            Iterator it = hl0.M(this.C.x).iterator();
            while (it.hasNext()) {
                k((h77) it.next());
            }
            this.C.x.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o() {
        dk8 dk8Var = this.A;
        dk8Var.y = true;
        for (h26 h26Var : hl0.M((Set) dk8Var.z)) {
            if (h26Var.isRunning()) {
                h26Var.pause();
                ((HashSet) dk8Var.A).add(h26Var);
            }
        }
    }

    public final synchronized void p() {
        dk8 dk8Var = this.A;
        dk8Var.y = false;
        for (h26 h26Var : hl0.M((Set) dk8Var.z)) {
            if (!h26Var.isComplete() && !h26Var.isRunning()) {
                h26Var.begin();
            }
        }
        ((HashSet) dk8Var.A).clear();
    }

    public final synchronized boolean q(h77 h77Var) {
        h26 h26VarC = h77Var.c();
        if (h26VarC == null) {
            return true;
        }
        if (!this.A.a(h26VarC)) {
            return false;
        }
        this.C.x.remove(h77Var);
        h77Var.g(null);
        return true;
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.A + ", treeNode=" + this.B + "}";
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }
}
